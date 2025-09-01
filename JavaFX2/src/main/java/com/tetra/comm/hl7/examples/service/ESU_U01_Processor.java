package com.tetra.comm.hl7.examples.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.ESU_U01;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.Terser;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ESU_U01_Processor implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(ESU_U01_Processor.class);
    private final Terser terser;


    public ESU_U01_Processor(Terser terser) {
        this.terser = terser;
    }

    @Override
    public void run() {
        try { 
        	String observationID = terser.get("/OBX-3-1");
            // Process the message
            logger.info("Processing ESU_U01: {}", observationID);
        } catch (HL7Exception e) {
            logger.error("Error processing ESU_U01 message", e);
        }
    }
}