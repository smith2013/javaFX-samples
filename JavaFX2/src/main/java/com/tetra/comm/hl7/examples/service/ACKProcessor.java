package com.tetra.comm.hl7.examples.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.util.Terser;
public class ACKProcessor implements Runnable {

	 private static final Logger logger = LoggerFactory.getLogger(ACKProcessor.class);
	    private final Terser terser;

	    public ACKProcessor(Terser terser) {
	        this.terser = terser;
	    }

	    @Override
	    public void run() {
	        try {
	            // Process the ACK message
	            String messageControlID = terser.get("/MSA-2");
	            logger.info("Processing ACK for message control ID: {}", messageControlID);
	        } catch (HL7Exception e) {
	            logger.error("Error processing ACK message", e);
	        }
	    }

}
