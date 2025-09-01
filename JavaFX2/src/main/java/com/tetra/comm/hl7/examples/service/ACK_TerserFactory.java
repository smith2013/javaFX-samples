package com.tetra.comm.hl7.examples.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ACK;
import ca.uhn.hl7v2.util.Terser;

public class ACK_TerserFactory implements TerserFactory {

	 @Override
     public Terser createSpecificTerser(Message message) throws HL7Exception {
         ACK ackMessage = new ACK();
         ackMessage.parse(message.encode());
         return new Terser(ackMessage);
     }
}
