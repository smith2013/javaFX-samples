package com.tetra.comm.hl7.service;

import ca.uhn.hl7v2.app.Application;
import ca.uhn.hl7v2.app.SimpleServer;
import ca.uhn.hl7v2.llp.MinLowerLayerProtocol;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.protocol.ReceivingApplication;
import ca.uhn.hl7v2.protocol.ReceivingApplicationException;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class HL7ExecutorServer {

    public static void main(String[] args) {
        // ExecutorService를 사용하여 스레드 풀 관리
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        try {
            // 서버 생성: 2575번 포트에서 HL7 메시지 수신 대기
            int port = 2575;
            SimpleServer server = new SimpleServer(port, MinLowerLayerProtocol.makeLLP(), new PipeParser());

            // 수신 메시지를 처리할 핸들러 등록
            server.registerApplication(new MyApplication());

            // 서버를 ExecutorService에서 비동기로 실행
            executorService.submit(() -> {
                server.start();
            });

            System.out.println("HL7 TCP 서버가 포트 " + port + "에서 실행 중입니다.");

            // 서버가 실행되는 동안 추가적인 작업을 할 수 있음
            // 예시로 60초간 실행 후 종료
            TimeUnit.SECONDS.sleep(60);

            // 서버를 종료하려면 stop 메서드를 호출
            server.stop();
            System.out.println("HL7 TCP 서버가 종료되었습니다.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // ExecutorService 종료
            executorService.shutdown();
        }
    }

    // 수신한 메시지를 처리하는 클래스
    public static class MyApplication implements ReceivingApplication<Message> {

        @Override
        public Message processMessage(Message message, Map<String, Object> metadata) throws ReceivingApplicationException {
            try {
                System.out.println("수신된 메시지: " + message.encode());
                return message.generateACK(); // 기본 ACK 응답 생성
            } catch (Exception e) {
                e.printStackTrace();
                throw new ReceivingApplicationException(e);
            }
        }

        @Override
        public boolean canProcess(Message message) {
            return true; // 모든 메시지 처리 가능
        }
    }
}
