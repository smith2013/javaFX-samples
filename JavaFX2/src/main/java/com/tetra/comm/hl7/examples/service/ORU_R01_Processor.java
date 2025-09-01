package com.tetra.comm.hl7.examples.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.util.Terser;

//ORU_R01 메시지 처리기
public class ORU_R01_Processor implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(ORU_R01_Processor.class);
    private Terser terser;

    public ORU_R01_Processor(Terser terser) {
        this.terser = terser;
    }

    @Override
    public void run() {
        try {
        	  // Drools 설정 및 규칙 적용
            KieServices ks = KieServices.Factory.get();
            KieContainer kContainer = ks.getKieClasspathContainer();
            KieSession kSession = kContainer.newKieSession("ksession-rules");

            // Drools 세션에 현재 객체 삽입
            kSession.insert(this);
            kSession.fireAllRules();
            kSession.dispose();

            String observationID = terser.get("/OBR-4-1");
            String observationValue = terser.get("/OBX-5");
            logger.info("Processing ORU_R01:");
            logger.info("Observation ID: {}", observationID);
            logger.info("Observation Value: {}", observationValue);
        } catch (HL7Exception e) {
            logger.error("Error processing ORU_R01 message", e);
        }
        
    }
    // Drools 규칙에 의해 호출될 메서드
    public void logProcessStart() {
        logger.info("Process Start: ORU_R01 Processor is starting.");
    }
}