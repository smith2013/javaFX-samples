package com.tetra.comm.hl7.examples.service;


import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ADT_A01;
import ca.uhn.hl7v2.util.Terser;

// ADT_A01 TerserFactory 구현
public class ADT_A01_TerserFactory implements TerserFactory {
    @Override
    public Terser createSpecificTerser(Message message) throws HL7Exception {
        ADT_A01 adtMessage = new ADT_A01();
        adtMessage.parse(message.encode());
        return new Terser(adtMessage);
    }
}