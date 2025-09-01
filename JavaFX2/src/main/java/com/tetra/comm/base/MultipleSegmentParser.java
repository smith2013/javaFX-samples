package com.tetra.base;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.GenericMessage;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ORU_R01;
import ca.uhn.hl7v2.model.v25.segment.OBX;
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.parser.Parser;
import ca.uhn.hl7v2.util.Terser;

public class MultipleSegmentParser {

	private static final Logger logger = LoggerFactory.getLogger(MultipleSegmentParser.class);
    public static void main(String[] args) throws JsonProcessingException {
        // HL7 메시지에 여러 OBX 세그먼트 포함
        String hl7Message = "MSH|^~\\&|SendingApp|SendingFac|ReceivingApp|ReceivingFac|202307221200||ORU^R01|12345|P|2.5\r"
                + "PID|||123456||Doe^John||||||||||123 Main St^^Anytown^CA^12345||||||\r"
                + "OBR|1||1234|TEST^Test Order|||||||||||||||202307221200\r"
                + "OBX|1|NM|1234-5^Test Result 1||4.5|mg/dL|3.0-5.0|N|||F\r"
                + "OBX|2|NM|1234-6^Test Result 2||7.2|mg/dL|6.0-8.0|H|||F\r"
                + "OBX|3|NM|1234-7^Test Result 3||1.1|mg/dL|1.0-2.0|L|||F\r";

        try {
            // GenericParser를 사용하여 메시지 파싱
            Parser parser = new GenericParser();
            Message message = parser.parse(hl7Message);

            // Terser 생성
            Terser terser = new Terser(message);
            // JSON 변환을 위한 ObjectMapper 생성
            ObjectMapper objectMapper = new ObjectMapper();
            // 여러 OBX 세그먼트 처리
            int obxIndex = 0;
            String obxSegmentPath = "/PATIENT_RESULT/ORDER_OBSERVATION/OBSERVATION(" + obxIndex + ") /.OBX(" + obxIndex + ")-1";
            while (terser.get(obxSegmentPath) != null) {
                // 세그먼트의 특정 필드 접근
                String observationId = terser.get("/.OBX(" + obxIndex + ")-3");
                String value = terser.get("/.OBX(" + obxIndex + ")-5");
                String unit = terser.get("/.OBX(" + obxIndex + ")-6");
                String referenceRange = terser.get("/.OBX(" + obxIndex + ")-7");
                String abnormalFlags = terser.get("/.OBX(" + obxIndex + ")-8");

                // 결과 출력
                logger.info("OBX Segment {} " , (obxIndex + 1));
                logger.info("Observation ID: {}", observationId);
                logger.info("Value: {} {}" , value ,unit);
                logger.info("Reference Range: {}",referenceRange);
                logger.info("Abnormal Flags: {}" ,abnormalFlags);
                logger.info("---");

                
                // JSON 객체 생성
                ObjectNode obxJson = objectMapper.createObjectNode();
                obxJson.put("observationId", observationId);
                obxJson.put("value", value);
                obxJson.put("unit", unit);
                obxJson.put("referenceRange", referenceRange);
                obxJson.put("abnormalFlags", abnormalFlags);

                // JSON 출력
                String jsonString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obxJson);
                logger.info("OBX Segment {} as JSON:", (obxIndex + 1));
                logger.info(jsonString);
                logger.info("---");
                // 다음 세그먼트로 이동
                obxIndex++;
                obxSegmentPath = "/PATIENT_RESULT/ORDER_OBSERVATION/OBSERVATION(" + obxIndex + ") /.OBX(" + obxIndex + ")-1";
            }
        } catch (HL7Exception e) {
            e.printStackTrace();
        }
    }
}
