package com.tetra.comm.hl7.examples.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.util.Terser;
public class TSREQ_Processor implements Runnable {

	private static final Logger logger = LoggerFactory.getLogger(TSREQ_Processor.class);
    private final Terser terser;

    public TSREQ_Processor(Terser terser) {
        this.terser = terser;
    }

    @Override
    public void run() {
        try {
            // Process the TSREQ message
            String patientID = terser.get("/QPD-3");
            logger.info("Processing TSREQ for patient ID: {}", patientID);
        } catch (HL7Exception e) {
            logger.error("Error processing TSREQ message", e);
        }
    }

}
