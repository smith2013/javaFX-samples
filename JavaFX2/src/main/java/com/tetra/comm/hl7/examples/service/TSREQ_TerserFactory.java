package com.tetra.comm.hl7.examples.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.GenericMessage;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.QRY_R02;
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.util.Terser;

public class TSREQ_TerserFactory implements TerserFactory {

	 @Override
     public Terser createSpecificTerser(Message message) throws HL7Exception {
		 GenericParser parser = new GenericParser();
         Message parsedMessage = parser.parse(message.encode());
         return new Terser(parsedMessage);
     }
}
