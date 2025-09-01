package com.tetra.comm.hl7.examples.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.OML_O33;
import ca.uhn.hl7v2.util.Terser;

// OML^O33 TerserFactory 구현
public class OML_O33_TerserFactory implements TerserFactory {
    @Override
    public Terser createSpecificTerser(Message message) throws HL7Exception {
        OML_O33 omlMessage = new OML_O33();
        omlMessage.parse(message.encode());
        return new Terser(omlMessage);
    }

	
}