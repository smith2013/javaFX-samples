package com.tetra.comm.hl7.examples.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tetra.comm.base.util.DroolsUtil;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.util.Terser;

//ADT_A01 메시지 처리기
public class ADT_A01_Processor implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(ADT_A01_Processor.class);
    private Terser terser;

    public ADT_A01_Processor(Terser terser) {
        this.terser = terser;
    }

    @Override
    public void run() {
        try {
        	DroolsUtil.applyRules(this, "ksession-rules");
            String patientID = terser.get("/PID-3-1");
            String patientLastName = terser.get("/PID-5-1");
            String patientFirstName = terser.get("/PID-5-2");
            logger.info("Processing ADT_A01:");
            logger.info("Patient ID: {}", patientID);
            logger.info("Patient Name: {}, {}", patientLastName, patientFirstName);
        } catch (HL7Exception e) {
            logger.error("Error processing ADT_A01 message", e);
        }
    }
    
    // Drools 규칙에 의해 호출될 메서드
    public void logProcessStart() {
        logger.info("Process Start: ORU_R01 Processor is starting.");
    }
}
