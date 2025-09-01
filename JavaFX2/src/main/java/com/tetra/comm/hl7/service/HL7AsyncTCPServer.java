package com.tetra.comm.hl7.service;

import ca.uhn.hl7v2.llp.MinLowerLayerProtocol;
import ca.uhn.hl7v2.llp.HL7Writer;
import ca.uhn.hl7v2.llp.LLPException;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.model.Message;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousServerSocketChannel;
import java.nio.channels.AsynchronousSocketChannel;
import java.nio.channels.CompletionHandler;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class HL7AsyncTCPServer {
    
    public static void main(String[] args) {
        try {
            // 비동기 서버 소켓 채널 생성
            AsynchronousServerSocketChannel serverChannel = AsynchronousServerSocketChannel.open();
            serverChannel.bind(new InetSocketAddress("localhost", 2575));

            System.out.println("서버가 2575번 포트에서 시작되었습니다...");

            // 클라이언트 연결을 비동기적으로 기다림
            serverChannel.accept(null, new CompletionHandler<AsynchronousSocketChannel, Void>() {
                @Override
                public void completed(AsynchronousSocketChannel clientChannel, Void attachment) {
                    // 다음 클라이언트 연결을 기다림 (비동기적으로 계속 수신)
                    serverChannel.accept(null, this);

                    // 클라이언트에서 데이터를 읽음
                    ByteBuffer buffer = ByteBuffer.allocate(1024);
                    ByteBuffer readBuffer = ByteBuffer.allocate(1024);
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readBuffer.array());
                    clientChannel.read(buffer, buffer, new CompletionHandler<Integer, ByteBuffer>() {
                        @Override
                        public void completed(Integer result, ByteBuffer buffer) {
                            buffer.flip();

                            try {
                                // LLP 프로토콜 및 파서 생성
                                MinLowerLayerProtocol llp = new MinLowerLayerProtocol();
                                PipeParser parser = new PipeParser();

                                // 수신된 데이터를 LLP 메시지로 변환
                                byte[] data = new byte[buffer.remaining()];
                                buffer.get(data);
                                
                                // 메시지를 파싱
//                                Message hl7Message = llp.getMessage(data, parser);
                                String ackMessage = llp.getReader(byteArrayInputStream).getMessage();
                                System.out.println("수신된 메시지: " + ackMessage);

                                // ACK 응답 생성 및 클라이언트로 전송
//                                Message ack = hl7Message.generateACK();
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//                                llp.writeMessage(ackMessage, byteArrayOutputStream);
                                HL7Writer writer = llp.getWriter(byteArrayOutputStream);
                                writer.writeMessage("Test");
                                ByteBuffer ackBuffer = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());

                                clientChannel.write(ackBuffer, ackBuffer, new CompletionHandler<Integer, ByteBuffer>() {
                                    @Override
                                    public void completed(Integer result, ByteBuffer ackBuffer) {
                                        System.out.println("ACK 메시지가 클라이언트로 전송되었습니다.");
                                    }

                                    @Override
                                    public void failed(Throwable exc, ByteBuffer ackBuffer) {
                                        System.err.println("ACK 전송 중 오류 발생: " + exc.getMessage());
                                    }
                                });

                            } catch (LLPException | IOException e) {
                                e.printStackTrace();
                            }
                        }

                        @Override
                        public void failed(Throwable exc, ByteBuffer attachment) {
                            System.err.println("클라이언트로부터 데이터 읽기 실패: " + exc.getMessage());
                        }
                    });
                }

                @Override
                public void failed(Throwable exc, Void attachment) {
                    System.err.println("클라이언트 연결 실패: " + exc.getMessage());
                }
            });

            // 서버를 종료하지 않도록 대기
            Thread.sleep(Long.MAX_VALUE);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
