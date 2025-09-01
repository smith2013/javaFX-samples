package com.tetra.comm.hl7.examples.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.util.Terser;

// TerserFactory 인터페이스
public interface TerserFactory {
    static Terser createTerser(Message message) throws HL7Exception {
        return new Terser(message);
    }

    static String getMessageType(Terser terser) throws HL7Exception {
        return terser.get("/MSH-9-1");
    }

    static String getTriggerEvent(Terser terser) throws HL7Exception {
        return terser.get("/MSH-9-2");
    }

    Terser createSpecificTerser(Message message) throws HL7Exception;
}
