package com.tetra.hl7.examples;
import ca.uhn.hl7v2.DefaultHapiContext;
import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.HapiContext;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ADT_A01;
import ca.uhn.hl7v2.model.v25.message.ORM_O01;
import ca.uhn.hl7v2.model.v25.message.ORU_R01;
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.Terser;
import ca.uhn.hl7v2.validation.impl.NoValidation;

import java.util.Map;
import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tetra.hl7.examples.service.MessageProcessorFactory;
import com.tetra.hl7.examples.service.TerserFactory;
import com.tetra.hl7.messages.IHL7Messages;

public class HL7MessageTerserExample {
    private static final Map<String, Function<Message, Runnable>> messageProcessors = MessageProcessorFactory.createMessageProcessors();
    private static final Logger logger  = LoggerFactory.getLogger(HL7MessageTerserExample.class);
    private static final HapiContext hapiContext=new DefaultHapiContext();
   

    public static void main(String[] args) {
        String hl7MessageString = "MSH|^~\\&|ADT1|MCM|LABADT|MCM|198808181126|SECURITY|ADT^A01^ADT_A01|MSG00001|P|2.5.1\rEVN|A01|198808181123\rPID|1||123456||DOE^JOHN";
    
        try {
            // 메시지 문자열을 HL7 Message 객체로 디코드합니다.
//        	hl7MessageString = IHL7Messages.TSREQ.replace("TSREQ|", "TSREQ^QRY^QRY_R02|");
//        	hl7MessageString = IHL7Messages.ACK_MESSAGE;
        	hl7MessageString = IHL7Messages.RESULT_REPORT;
        	PipeParser parser = new PipeParser();
            Message message = parser.parse(hl7MessageString);

            // Terser 객체 생성 및 메시지 타입과 이벤트 추출
            Terser terser = TerserFactory.createTerser(message);
            String messageType = TerserFactory.getMessageType(terser);
            String triggerEvent = TerserFactory.getTriggerEvent(terser);
            String messageKey = messageType + "^" + triggerEvent;
            logger.info("Message Type: {}, Trigger Event: {}", messageType, triggerEvent);

            // 람다식을 사용하여 메시지 처리기 실행
            Runnable task = messageProcessors.getOrDefault(messageKey, msg -> () -> {
                logger.warn("Unsupported message type: {} with event: {}", messageType, triggerEvent);
            }).apply(message);
            new Thread(task).start();

        } catch (HL7Exception e) {
            logger.error("Error parsing message", e);
            handleHL7Exception(e);
        } catch (Exception e) {
            logger.error("Unexpected error", e);
        }
    }

    private static void handleHL7Exception(HL7Exception e) {
        // Custom handling logic for HL7Exception
        logger.error("HL7Exception occurred: {}", e.getMessage());
        // Add additional error handling logic as needed
    }

   
    
}