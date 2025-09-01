package com.tetra.comm.hl7.examples.service;


import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ORU_R01;
import ca.uhn.hl7v2.util.Terser;

//ORU_R01 TerserFactory 구현
public class ORU_R01_TerserFactory implements TerserFactory {
    @Override
    public Terser createSpecificTerser(Message message) throws HL7Exception {
        ORU_R01 oruMessage = new ORU_R01();
        oruMessage.parse(message.encode());
        return new Terser(oruMessage);
    }
}