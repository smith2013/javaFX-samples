package com.tetra.hl7.service;

import ca.uhn.hl7v2.llp.LLPException;
import ca.uhn.hl7v2.llp.LowerLayerProtocol;
import ca.uhn.hl7v2.llp.MinLowerLayerProtocol;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ADT_A01;
import ca.uhn.hl7v2.parser.PipeParser;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class HL7TCPClient {

    public static void main(String[] args) {
        try {
            // 클라이언트가 연결할 서버 주소와 포트
            String host = "localhost";
            int port = 2575;

            // HL7 메시지 생성
            ADT_A01 adt = new ADT_A01();
            adt.initQuickstart("ADT", "A01", "P");
            adt.getPID().getPatientName(0).getFamilyName().getSurname().setValue("Doe");
            adt.getPID().getPatientName(0).getGivenName().setValue("John");

            // TCP 소켓을 열고 서버에 연결
            Socket socket = new Socket(host, port);
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();
            PipeParser parser = new PipeParser();
            LowerLayerProtocol llp = MinLowerLayerProtocol.makeLLP();

            // HL7 메시지 전송
            Message response = sendHL7Message(adt, parser, inputStream, outputStream, llp);
            System.out.println("서버 응답: " + response.encode());

            // 소켓 종료
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Message sendHL7Message(Message message, PipeParser parser,InputStream inputStream, OutputStream outputSstream, MinLowerLayerProtocol llp) throws IOException, LLPException {
        // HL7 메시지를 LLP 프로토콜로 인코딩 후 전송
        llp.writeMessage(message, stream.getOutputStream());

        // 서버로부터 응답 수신
        return llp.getMessage(stream.getInputStream(), parser);
    }
}
