package com.tetra.comm.hl7.service;

import ca.uhn.hl7v2.llp.MinLowerLayerProtocol;
import ca.uhn.hl7v2.llp.HL7Writer;
import ca.uhn.hl7v2.llp.LLPException;
import ca.uhn.hl7v2.llp.LowerLayerProtocol;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ADT_A01;
import ca.uhn.hl7v2.parser.PipeParser;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousSocketChannel;
import java.nio.channels.CompletionHandler;
import java.nio.charset.StandardCharsets;
import java.nio.file.StandardOpenOption;
import java.util.concurrent.Future;

public class HL7AsyncTCPClient {

    public static void main(String[] args) {
        try {
            // 비동기 소켓 채널 생성 및 서버 연결
            AsynchronousSocketChannel clientChannel = AsynchronousSocketChannel.open();

            // 서버 연결 시도
            Future<Void> future = clientChannel.connect(new java.net.InetSocketAddress("localhost", 2575));
            future.get();  // 연결 완료까지 기다림

            // HL7 메시지 생성
            ADT_A01 adt = new ADT_A01();
            adt.initQuickstart("ADT", "A01", "P");
            adt.getPID().getPatientName(0).getFamilyName().getSurname().setValue("Doe");
            adt.getPID().getPatientName(0).getGivenName().setValue("John");

            // LLP와 PipeParser 생성
            @SuppressWarnings("deprecation")
			LowerLayerProtocol llp = MinLowerLayerProtocol.makeLLP(false);
            PipeParser parser = new PipeParser();

            // HL7 메시지를 LLP 형식으로 인코딩
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            HL7Writer writer = llp.getWriter(byteArrayOutputStream);
            writer.writeMessage("Test");
            byte[] messageBytes = byteArrayOutputStream.toByteArray();

            // 메시지를 ByteBuffer로 변환 후 비동기적으로 전송
            ByteBuffer writeBuffer = ByteBuffer.wrap(messageBytes);
            clientChannel.write(writeBuffer, null, new CompletionHandler<Integer, Void>() {
                @Override
                public void completed(Integer result, Void attachment) {
                    System.out.println("HL7 메시지가 서버로 전송되었습니다. 바이트 수: " + result);

                    // 서버 응답 받기
                    ByteBuffer readBuffer = ByteBuffer.allocate(1024);
                   ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readBuffer.array());
                    clientChannel.read(readBuffer, null, new CompletionHandler<Integer, Void>() {
                        @Override
                        public void completed(Integer result, Void attachment) {
                            readBuffer.flip();
                            String response = StandardCharsets.UTF_8.decode(readBuffer).toString();
                            try {
                                // LLP 응답을 파싱하고 처리
                                String ackMessage = llp.getReader(byteArrayInputStream).getMessage();
                                System.out.println("서버로부터 받은 ACK: " + ackMessage);
                            } catch (LLPException | IOException e) {
                                e.printStackTrace();
                            }
                        }

                        @Override
                        public void failed(Throwable exc, Void attachment) {
                            System.err.println("응답 수신 중 오류 발생: " + exc.getMessage());
                        }
                    });
                }

                @Override
                public void failed(Throwable exc, Void attachment) {
                    System.err.println("메시지 전송 중 오류 발생: " + exc.getMessage());
                }
            });

            // 추가 작업을 위한 시간 지연 (비동기 작업이 완료될 때까지 유지)
            Thread.sleep(5000);

            // 채널 닫기
            clientChannel.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
