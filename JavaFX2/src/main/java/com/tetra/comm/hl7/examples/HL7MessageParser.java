package com.tetra.hl7.examples;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.model.Message;

public class HL7MessageParser {
    public static void main(String[] args) {
        String hl7MessageString = "MSH|^~\\&|ADT1|MCM|LABADT|MCM|198808181126|SECURITY|ADT^A01^ADT_A01|MSG00001|P|2.5.1\rEVN|A01|198808181123\rPID|1||123456||DOE^JOHN";
        
        PipeParser parser = new PipeParser();
        try {
            // 메시지 문자열을 HL7 Message 객체로 디코드합니다.
            Message message = parser.parse(hl7MessageString);
            System.out.println("Decoded message: " + message.encode());
//            message.
        } catch (HL7Exception e) {
            e.printStackTrace();
        }
    }
}
