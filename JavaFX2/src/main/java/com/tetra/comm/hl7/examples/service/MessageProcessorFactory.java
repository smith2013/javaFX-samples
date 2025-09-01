package com.tetra.comm.hl7.examples.service;

import java.util.Map;
import java.util.function.Function;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;

//MessageProcessorFactory 인터페이스
public interface MessageProcessorFactory {
    static Map<String, Function<Message, Runnable>> createMessageProcessors() {
    	  return Map.of(
    	            "TSREQ", message -> {
    	                try {
    	                    return new TSREQ_Processor(TerserFactoryRegistry.createSpecificTerser("TSREQ", message));
    	                } catch (HL7Exception e) {
    	                    throw new RuntimeException(e);
    	                }
    	            },
    	            "OUL^R22", message -> {
    	                try {
    	                    return new OUL_R22_Processor(TerserFactoryRegistry.createSpecificTerser("OUL^R22", message));
    	                } catch (HL7Exception e) {
    	                    throw new RuntimeException(e);
    	                }
    	            },
    	            
    	            "ESU^U01", message -> {
    	                try {
    	                    return new ESU_U01_Processor(TerserFactoryRegistry.createSpecificTerser("ESU^U01", message));
    	                } catch (HL7Exception e) {
    	                    throw new RuntimeException(e);
    	                }
    	            },
    	    
    	            "ACK", message -> {
    	                try {
    	                    return new ACKProcessor(TerserFactoryRegistry.createSpecificTerser("ACK", message));
    	                } catch (HL7Exception e) {
    	                    throw new RuntimeException(e);
    	                }
    	            }
    	        );
    }
}
