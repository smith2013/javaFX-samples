package com.tetra.comm.hl7.examples.service;


import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ORM_O01;
import ca.uhn.hl7v2.util.Terser;

// ORM_O01 TerserFactory 구현
public class ORM_O01_TerserFactory implements TerserFactory {
    @Override
    public Terser createSpecificTerser(Message message) throws HL7Exception {
        ORM_O01 ormMessage = new ORM_O01();
        ormMessage.parse(message.encode());
        return new Terser(ormMessage);
    }
}
