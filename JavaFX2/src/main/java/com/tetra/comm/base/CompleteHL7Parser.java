package com.tetra.comm.base;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.util.Terser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class CompleteHL7Parser {

    public static void main(String[] args) {
        // HL7 메시지에 여러 세그먼트 포함
        String hl7Message = "MSH|^~\\&|SendingApp|SendingFac|ReceivingApp|ReceivingFac|202307221200||ORU^R01|12345|P|2.5.1\r"
                + "PID|||123456||Doe^John||||||||||123 Main St^^Anytown^CA^12345||||||\r"
                + "OBR|1||1234|TEST^Test Order|||||||||||||||202307221200\r"
                + "OBX|1||1234-5^Test Result 1||4.5|mg/dL|3.0-5.0|N|||F\r"
                + "OBX|2||1234-6^Test Result 2||7.2|mg/dL|6.0-8.0|H|||F\r"
                + "OBX|3||1234-7^Test Result 3||1.1|mg/dL|1.0-2.0|L|||F\r";

        try {
            // GenericParser를 사용하여 메시지 파싱
            GenericParser parser = new GenericParser();
            Message message = parser.parse(hl7Message);

            // Terser 생성
            Terser terser = new Terser(message);

            // JSON 변환을 위한 ObjectMapper 생성
            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode jsonRoot = objectMapper.createObjectNode();

            // MSH 세그먼트 파싱 및 JSON 변환
            ObjectNode mshNode = jsonRoot.putObject("MSH");
            mshNode.put("sendingApplication", terser.get("/.MSH-3"));
            mshNode.put("sendingFacility", terser.get("/.MSH-4"));
            mshNode.put("receivingApplication", terser.get("/.MSH-5"));
            mshNode.put("receivingFacility", terser.get("/.MSH-6"));
            mshNode.put("messageDateTime", terser.get("/.MSH-7"));
            mshNode.put("messageType", terser.get("/.MSH-9"));
            mshNode.put("messageControlId", terser.get("/.MSH-10"));
            mshNode.put("processingId", terser.get("/.MSH-11"));
            mshNode.put("versionId", terser.get("/.MSH-12"));

            // PID 세그먼트 파싱 및 JSON 변환
            ObjectNode pidNode = jsonRoot.putObject("PID");
            pidNode.put("patientId", terser.get("/.PID-3"));
            pidNode.put("patientName", terser.get("/.PID-5"));
            pidNode.put("patientAddress", terser.get("/.PID-11"));

            // OBR 세그먼트 파싱 및 JSON 변환
            ObjectNode obrNode = jsonRoot.putObject("OBR");
            obrNode.put("fillerOrderNumber", terser.get("/.OBR-3"));
            obrNode.put("universalServiceId", terser.get("/.OBR-4"));
            obrNode.put("observationDateTime", terser.get("/.OBR-7"));

            // OBX 세그먼트 파싱 및 JSON 변환
            ArrayNode obxArray = jsonRoot.putArray("OBX");
            int obxIndex = 0;
            String obxSegmentPath = "/.OBX(" + obxIndex + ")-1";
            while (terser.get(obxSegmentPath) != null) {
                ObjectNode obxNode = obxArray.addObject();
                obxNode.put("setId", terser.get("/.OBX(" + obxIndex + ")-1"));
                obxNode.put("valueType", terser.get("/.OBX(" + obxIndex + ")-2"));
                obxNode.put("observationId", terser.get("/.OBX(" + obxIndex + ")-3"));
                obxNode.put("observationValue", terser.get("/.OBX(" + obxIndex + ")-5"));
                obxNode.put("unit", terser.get("/.OBX(" + obxIndex + ")-6"));
                obxNode.put("referenceRange", terser.get("/.OBX(" + obxIndex + ")-7"));
                obxNode.put("abnormalFlags", terser.get("/.OBX(" + obxIndex + ")-8"));

                // 다음 세그먼트로 이동
                obxIndex++;
                obxSegmentPath = "/.OBX(" + obxIndex + ")-1";
            }

            // 전체 JSON 출력
            String jsonString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonRoot);
            System.out.println("Complete HL7 Message as JSON:");
            System.out.println(jsonString);

        } catch (HL7Exception | com.fasterxml.jackson.core.JsonProcessingException e) {
            e.printStackTrace();
        }
    }
}
