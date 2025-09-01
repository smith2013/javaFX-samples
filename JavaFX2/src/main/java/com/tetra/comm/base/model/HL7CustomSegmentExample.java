package com.tetra.comm.base.model;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.AbstractMessage;
import ca.uhn.hl7v2.model.GenericSegment;
import ca.uhn.hl7v2.model.v25.message.OML_O33;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.parser.Parser;

public class HL7CustomSegmentExample {

    public static void main(String[] args) throws HL7Exception {
        // HL7 메시지 생성 (OML_O33 예시)
        AbstractMessage message = new OML_O33();

        // MSH 세그먼트 설정 (표준 방식)
        ((OML_O33) message).getMSH().getFieldSeparator().setValue("|");
        ((OML_O33) message).getMSH().getEncodingCharacters().setValue("^~\\&");
        ((OML_O33) message).getMSH().getSendingApplication().getNamespaceID().setValue("host");
        ((OML_O33) message).getMSH().getReceivingApplication().getNamespaceID().setValue("cobas 8000");
        ((OML_O33) message).getMSH().getDateTimeOfMessage().getTime().setValue("20090508135730");
        ((OML_O33) message).getMSH().getMessageType().getMessageCode().setValue("OML");
        ((OML_O33) message).getMSH().getMessageType().getTriggerEvent().setValue("O33");
        ((OML_O33) message).getMSH().getMessageControlID().setValue("38749");
        ((OML_O33) message).getMSH().getVersionID().getVersionID().setValue("2.5");

        // GenericSegment를 사용하여 비표준 세그먼트 추가
        GenericSegment customSegment = new GenericSegment(message, "ZCS");  // "ZCS"라는 비표준 세그먼트 추가
        customSegment.getField(1, 1);
//        customSegment.getField(2, "CUSTOM_VALUE_2");
        
        // 메시지에 비표준 세그먼트 추가
        message.addNonstandardSegment(customSegment.getName());

        // 메시지 인코딩 및 출력
        Parser parser = new PipeParser();
        String encodedMessage = parser.encode(message);
        System.out.println("Encoded HL7 Message with Custom Segment:\n" + encodedMessage);
    }
}
