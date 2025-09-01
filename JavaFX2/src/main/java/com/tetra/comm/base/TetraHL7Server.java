package com.tetra.base;

import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.AsynchronousServerSocketChannel;
import java.nio.channels.AsynchronousSocketChannel;
import java.nio.channels.CompletionHandler;
import java.util.concurrent.Executors;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tetra.base.mappers.InstrumentStatusMapper;
import com.tetra.base.util.MyBatisUtils;

public class TetraHL7Server implements Runnable, Closeable {

    private static final ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();
    private final String port;
    private final String ip;
    private final String dev;
    private final Logger logger = LoggerFactory.getLogger(TetraHL7Server.class);
    private static boolean shutdownHookAdded = false;
    public TetraHL7Server(String ip, String port, String dev) {
        this.port = port;
        this.ip = ip;
        this.dev = dev;
        logger.debug("Device {}  started\n", dev);
        setupShutdownHook();
    }

       
    private void setupShutdownHook() {
        if (!shutdownHookAdded) {
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                // Cleanup code here
            }));
            shutdownHookAdded = true;
        }
    }

    private void shutdownProcedure() {
        try (SqlSession session = MyBatisUtils.openSession()) {
            InstrumentStatusMapper mapper = session.getMapper(InstrumentStatusMapper.class);
            mapper.setDevStatus("KOR", dev, false, "D");
            session.commit();
        }
    }

    public static void main(String[] args) {
        try (var server = new TetraHL7Server(args[0], args[1], args[2])) {
        	executorService.execute(server);
        	try {
				executorService.awaitTermination(365*27, TimeUnit.DAYS);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            
        }
    }

    @Override
    public void run() {
        try (var listener = AsynchronousServerSocketChannel.open().bind(new InetSocketAddress(Integer.parseInt(port)))) {
            acceptConnections(listener);
        } catch (IOException e) {
            handleIOException(e);
        }
    }

    private void acceptConnections(AsynchronousServerSocketChannel listener) {
        listener.accept(null, new CompletionHandler<>() {
            @Override
            public void completed(AsynchronousSocketChannel channel, Object attachment) {
                listener.accept(null, this);
                logger.info("Connection completed");

                try (SqlSession session = MyBatisUtils.openSession()) {
                    InstrumentStatusMapper mapper = session.getMapper(InstrumentStatusMapper.class);
                    mapper.setDevStatus("NML", dev, true, "A");
                    session.commit();

                    var connectionHandler = new TetraHL7ConnHandler(channel, dev);
                    executorService.submit(connectionHandler);
                } catch (Exception e) {
                    logger.error("Error handling connection", e);
                }
            }

        
			@Override
			public void failed(Throwable exc, Object attachment) {
				// TODO Auto-generated method stub
				
			}


        });
    }

    private void handleIOException(IOException e) {
        logger.error("Server error", e);
        shutdownProcedure();
    }

    @Override
    public void close() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
        logger.info("Server closed");
        shutdownProcedure();
    }
}
