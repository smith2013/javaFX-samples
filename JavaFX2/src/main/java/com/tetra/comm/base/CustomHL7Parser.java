package com.tetra.comm.base;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.GenericMessage;
import ca.uhn.hl7v2.model.v25.message.ADT_A01; // ADT_A01 메시지 형식을 사용하여 커스텀 처리
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.parser.Parser;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.Terser;

public class CustomHL7Parser {

    public static void main(String[] args) {
        // 표준이 아닌 커스텀 HL7 메시지
        String customHL7Message = "MSH|^~\\&|SendingApp|SendingFac|ReceivingApp|ReceivingFac|202307221200||TSREQ|12345|P|2.5\r"
                + "PID|||123456||Doe^John||||||||||123 Main St^^Anytown^CA^12345||||||";

        try {
            // GenericParser를 사용하여 메시지 파싱
        	customHL7Message=customHL7Message.replaceAll("TSREQ","TSREQ^TSREQ^TSREQ");
            Parser parser = new PipeParser();
            GenericMessage message = (GenericMessage) parser.parse(customHL7Message); // ADT_A01 형식으로 캐스팅

            // Terser 생성
            Terser terser = new Terser(message);
            
            message.printStructure();
          

            // 메시지 세그먼트와 필드 접근
            String sendingApp = terser.get("/.MSH-3");
            String patientId = terser.get("/.PID-3");
            String patientName = terser.get("/.PID-5");
            String patientAddress = terser.get("/.PID-11");

            // 값 출력
            System.out.println("Sending Application: " + sendingApp);
            System.out.println("Patient ID: " + patientId);
            System.out.println("Patient Name: " + patientName);
            System.out.println("Patient Address: " + patientAddress);
        } catch (HL7Exception e) {
            e.printStackTrace();
        }
    }
}
