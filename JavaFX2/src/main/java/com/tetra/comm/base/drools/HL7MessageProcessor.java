package com.tetra.comm.base.drools;

import java.util.Arrays;

public class HL7MessageProcessor {
    private String messageType;
    private String hl7Message;
    public String getHl7Message() {
		return hl7Message;
	}

	// Constructor
    public HL7MessageProcessor(String messageType) {
        this.messageType = messageType;
    }

    // Getter for messageType
    public String getMessageType() {
        return messageType;
    }
    
    public void parseHL7Message(String hl7Message) {
        // HL7 메시지에서 메시지 타입 추출
    	this.hl7Message = hl7Message;
        Arrays.stream(hl7Message.split("\r"))
        .filter(segment -> segment.contains("MSH"))
        .findFirst()
        .ifPresent(segment -> {
            String[] fields = segment.split("\\|");
            if (fields.length > 8) {
                this.messageType = fields[8];
            }
        });
    }

    // Other methods related to processing HL7 messages
}