package com.tetra.comm.base;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousServerSocketChannel;
import java.nio.channels.AsynchronousSocketChannel;
import java.nio.channels.CompletionHandler;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HL7ServerDaemon {
    private static final int PORT = 9090;
    private static final Random random = new Random();
    private static final String[] MESSAGE_TYPES = {"ORDER_RESPONSE", "RESULT", "QC_RESULT"};

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newCachedThreadPool();

        try (AsynchronousServerSocketChannel serverSocketChannel = AsynchronousServerSocketChannel.open()) {
            serverSocketChannel.bind(new InetSocketAddress(PORT));
            System.out.println("Server started on port " + PORT);

            serverSocketChannel.accept(null, new CompletionHandler<AsynchronousSocketChannel, Void>() {
                @Override
                public void completed(AsynchronousSocketChannel clientChannel, Void attachment) {
                    serverSocketChannel.accept(null, this);
                    handleClient(clientChannel);
                }

                @Override
                public void failed(Throwable exc, Void attachment) {
                    exc.printStackTrace();
                }
            });

            // Keep the server running
            while (true) {
                Thread.sleep(1000);
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        executorService.shutdown();
    }

    private static void handleClient(AsynchronousSocketChannel clientChannel) {
        ByteBuffer buffer = ByteBuffer.allocate(1024);
        clientChannel.read(buffer, buffer, new CompletionHandler<Integer, ByteBuffer>() {
            @Override
            public void completed(Integer result, ByteBuffer attachment) {
                attachment.flip();
                String message = StandardCharsets.UTF_8.decode(attachment).toString();
                System.out.println("Received: " + message);

                // Handle order request and send response
                if (message.contains("ORDER_REQUEST")) {
                    String responseMessage;
                    try {
                        responseMessage = HL7MessageGenerator.generateHL7Message("ORDER_RESPONSE");
                        ByteBuffer responseBuffer = ByteBuffer.wrap(responseMessage.getBytes(StandardCharsets.UTF_8));
                        clientChannel.write(responseBuffer);

                        // Send random messages to the client
                        for (int i = 0; i < 5000; i++) {
                            String randomMessageType = MESSAGE_TYPES[random.nextInt(MESSAGE_TYPES.length)];
                            String randomMessage = HL7MessageGenerator.generateHL7Message(randomMessageType);
                            ByteBuffer randomBuffer = ByteBuffer.wrap(randomMessage.getBytes(StandardCharsets.UTF_8));
                            clientChannel.write(randomBuffer);
                        }
                    } catch (HL7Exception e) {
                        e.printStackTrace();
                    }
                }

                attachment.clear();
                clientChannel.read(attachment, attachment, this);
            }

            @Override
            public void failed(Throwable exc, ByteBuffer attachment) {
                exc.printStackTrace();
            }
        });
    }
}

