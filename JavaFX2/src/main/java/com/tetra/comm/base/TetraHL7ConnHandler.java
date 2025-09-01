package com.tetra.base;

import java.io.Closeable;
import java.io.IOException;
import java.net.StandardSocketOptions;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousSocketChannel;
import java.nio.channels.ReadPendingException;
import java.nio.channels.WritePendingException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tetra.base.mappers.InstrumentStatusMapper;
import com.tetra.base.util.MyBatisUtil2;
import com.tetra.base.util.MyBatisUtils;

public class TetraHL7ConnHandler implements Runnable, Closeable {

    private final AsynchronousSocketChannel channel;
    private TetraHL7Parser parser;
    private static final Logger logger = LoggerFactory.getLogger(TetraHL7ConnHandler.class);
    private final LinkedBlockingQueue<String> sendPacketQueue = new LinkedBlockingQueue<>();
    private final String device;

    public TetraHL7ConnHandler(AsynchronousSocketChannel channel, String device) {
        this.channel = channel;
        this.device = device;
        configureChannel();
    }

    private void configureChannel() {
        try {
            this.channel.setOption(StandardSocketOptions.SO_KEEPALIVE, true);
        } catch (IOException e) {
            logger.error("Failed to configure channel", e);
        }
    }

    private TetraHL7Parser getParser() {
        if (parser == null) {
            parser = new TetraHL7Parser(this.device);
        }
        return parser;
    }

    @Override
    public void run() {
        try (channel) { // Automatically close channel
            ByteBuffer readBuffer = ByteBuffer.allocate(30000);
            ByteBuffer writeBuffer = ByteBuffer.allocate(30000);

            while (true) {
                try {
					handleOutgoingPackets(writeBuffer);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                handleIncomingPackets(readBuffer);
            }
        } catch (IOException e) {
            logger.error("I/O Error on channel", e);
        } catch (InterruptedException | ExecutionException e) {
            logger.error("Error in connection handler", e);
            handleErrorAndClose();
        } finally {
            Thread.currentThread().interrupt(); // Ensures the current thread is interrupted properly
            logger.info("Connection handler closed");
        }
    }

    private void handleOutgoingPackets(ByteBuffer writeBuffer) throws Exception {
        String sendString;
        if ((sendString = sendPacketQueue.poll()) != null) { // Non-blocking check for packets
            writeBuffer.clear();
            logger.info("SEND: {}", sendString);
            writeBuffer.put(sendString.getBytes(StandardCharsets.UTF_8));
            writeBuffer.flip();

            try {
                channel.write(writeBuffer).get(); // Wait indefinitely until the write is done
            } catch (WritePendingException e) {
                logger.error("Write operation already in progress", e);
            } catch (ExecutionException | InterruptedException e) {
                logger.error("Error writing to channel", e);
                Thread.currentThread().interrupt();
                throw e;
            }
        }
    }

    private void handleIncomingPackets(ByteBuffer readBuffer) throws ExecutionException, InterruptedException {
        readBuffer.clear();
        try {
            int bytesRead = channel.read(readBuffer).get(); // Wait indefinitely for read operation
            if (bytesRead == -1) {
                logger.info("Channel closed by client");
                return;
            }
            processPacket(readBuffer);
        } catch (ReadPendingException e) {
            logger.error("Read operation already in progress", e);
            throw new ExecutionException(e);
        }
    }

    private void processPacket(final ByteBuffer readBuffer) {
        readBuffer.flip();
        byte[] dst = new byte[readBuffer.remaining()];
        readBuffer.get(dst);
        String str = new String(dst, StandardCharsets.UTF_8).trim();

        if (str.isEmpty()) {
            logger.error("Received empty packet");
            handleErrorAndClose();
            return;
        }

        logger.info("RECV: {}", str);
        String callbackPacket = getParser().parse(str);

        if (callbackPacket != null) {
            logger.info("Parsed callback: {}", callbackPacket);
            sendPacketQueue.offer(callbackPacket); // Non-blocking offer to queue
        }
    }

    private void handleErrorAndClose() {
        try (SqlSession session = MyBatisUtils.openSession()) {
        	InstrumentStatusMapper mapper = session.getMapper(InstrumentStatusMapper.class);
            mapper.setDevStatus("KOR", device, false, "D");
            session.commit();
        } catch (Exception e) {
            logger.error("Error updating device status", e);
        } finally {
            closeQuietly();
        }
    }

    @Override
    public void close() {
        closeQuietly();
    }

    private void closeQuietly() {
        try {
            if (parser != null) {
                parser.close();
            }
        } catch (Exception e) {
            logger.error("Error closing parser", e);
        }
    }
}
