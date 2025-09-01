package com.tetra.comm.hl7.examples.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.OUL_R22;
import ca.uhn.hl7v2.util.Terser;

public class OUL_R22_TerserFactory implements TerserFactory {

	@Override
    public Terser createSpecificTerser(Message message) throws HL7Exception {
//        OUL_R22 oulMessage = new OUL_R22();
//        oulMessage.parse(message.encode());
        return new Terser(message);
    }
}
