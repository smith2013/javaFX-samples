package com.tetra.comm.hl7.model;

import java.util.Map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor 
public class HL7Message {
    private String msgType;
    private Map<String, Object> segments;

    public HL7Message(String msgType, Map<String, Object> segments) {
        this.msgType = msgType;
        this.segments = segments;
    }

    
}
