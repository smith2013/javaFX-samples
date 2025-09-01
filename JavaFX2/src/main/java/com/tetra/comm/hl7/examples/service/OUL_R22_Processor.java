package com.tetra.comm.hl7.examples.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.util.Terser;
public class OUL_R22_Processor implements Runnable {

	private static final Logger logger = LoggerFactory.getLogger(OUL_R22_Processor.class);
    private final Terser terser;

    public OUL_R22_Processor(Terser terser) {
        this.terser = terser;
    }

    @Override
    public void run() {
        try {
            // Process the OUL_R22 message
            String observationID = terser.get("/.OBX-3-1");
           
            logger.info("Processing OUL_R22 for observation ID: {}", observationID);
        } catch (HL7Exception e) {
            logger.error("Error processing OUL_R22 message", e);
        }
    }

}
