package com.tetra.comm.hl7.service;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousSocketChannel;
import java.nio.charset.StandardCharsets;

public class HL7Client {
    private static final String HOST = "localhost";
    private static final int PORT = 9090;

    public static void main(String[] args) {
        try (AsynchronousSocketChannel clientChannel = AsynchronousSocketChannel.open()) {
            clientChannel.connect(new InetSocketAddress(HOST, PORT)).get();

            String message = HL7MessageGenerator.generateHL7Message("ORDER_REQUEST");
            ByteBuffer buffer = ByteBuffer.wrap(message.getBytes(StandardCharsets.UTF_8));
            clientChannel.write(buffer).get();
            buffer.clear();

            clientChannel.read(buffer).get();
            buffer.flip();
            String receivedMessage = StandardCharsets.UTF_8.decode(buffer).toString();
            System.out.println("Received from server: " + receivedMessage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
