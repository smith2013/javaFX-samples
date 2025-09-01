package com.tetra.comm.hl7.examples.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.QRY_R02;
import ca.uhn.hl7v2.util.Terser;

// EAC^U07 TerserFactory 구현
public class EAC_U07_TerserFactory implements TerserFactory {
    @Override
    public Terser createSpecificTerser(Message message) throws HL7Exception {
        QRY_R02 qryMessage = new QRY_R02();
        qryMessage.parse(message.encode());
        return new Terser(qryMessage);
    }

	
}