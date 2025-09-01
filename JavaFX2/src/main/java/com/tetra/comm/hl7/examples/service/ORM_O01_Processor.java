package com.tetra.comm.hl7.examples.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.util.Terser;

// ORM_O01 메시지 처리기
public class ORM_O01_Processor implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(ORM_O01_Processor.class);
    private Terser terser;

    public ORM_O01_Processor(Terser terser) {
        this.terser = terser;
    }

    @Override
    public void run() {
        try {
            String orderControl = terser.get("/ORC-1");
            String orderID = terser.get("/ORC-2");
            logger.info("Processing ORM_O01:");
            logger.info("Order Control: {}", orderControl);
            logger.info("Order ID: {}", orderID);
        } catch (HL7Exception e) {
            logger.error("Error processing ORM_O01 message", e);
        }
    }
}