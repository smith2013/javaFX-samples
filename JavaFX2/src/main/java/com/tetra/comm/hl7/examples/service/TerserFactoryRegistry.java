package com.tetra.comm.hl7.examples.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.util.Terser;

// TerserFactoryRegistry 클래스
public final class TerserFactoryRegistry {
	private static final Map<String, TerserFactory> factoryMap;
    static {
    	factoryMap =  new HashMap<>();
    	TerserFactory oulR22Factory = new OUL_R22_TerserFactory();
    	 List.of("OUL^R22", "OUL^R22^PCUPL", "OUL^R22^ICUPL", "OUL^R22^ECUPL", "OUL^R22^REAL", "OUL^R22^BATCH")
         .forEach(variant -> factoryMap.put(variant, oulR22Factory));
    	factoryMap.put("TSREQ", new TSREQ_TerserFactory());
    	factoryMap.put("OUL^R22", new OUL_R22_TerserFactory());
    	factoryMap.put("RSREQ", new RSREQ_TerserFactory());
    	factoryMap.put("OML^O33", new OML_O33_TerserFactory());
    	factoryMap.put("EAC^U07", new EAC_U07_TerserFactory());
    	factoryMap.put("OUL^R22^PCUPL", new OUL_R22_TerserFactory());
    	factoryMap.put("OUL^R22^ICUPL", new OUL_R22_TerserFactory());
    	factoryMap.put("OUL^R22^ECUPL", new OUL_R22_TerserFactory());
    	factoryMap.put("OUL^R22^REAL", new OUL_R22_TerserFactory());
    	factoryMap.put("OUL^R22^BATCH", new OUL_R22_TerserFactory());
    	factoryMap.put("ACK", new ACK_TerserFactory());
    }

//    factoryMap = new HashMap<>();
//    factoryMap.put("TSREQ", new TSREQ_TerserFactory());
//    factoryMap.put("RSREQ", new RSREQ_TerserFactory());
//    factoryMap.put("OML^O33", new OML_O33_TerserFactory());
//    factoryMap.put("OUL^R22", new OUL_R22_TerserFactory());1
//    factoryMap.put("EAC^U07", new EAC_U07_TerserFactory());
//    factoryMap.put("ACK", new ACK_TerserFactory());
//    factoryMap.put("ESU^U01^ESU_U01", new ESU_U01_TerserFactory());
//    factoryMap.put("ESR^U02^ESR_U02", new ESR_U02_TerserFactory());
//    factoryMap.put("INU^U05^INU_U05", new INU_U05_TerserFactory());
//    factoryMap.put("INR^U06^INR_U06", new INR_U06_TerserFactory());
//    factoryMap.put("OUL^R22^PCUPL", new OUL_R22_TerserFactory());
//    factoryMap.put("OUL^R22^ICUPL", new OUL_R22_TerserFactory());
//    factoryMap.put("OUL^R22^ECUPL", new OUL_R22_TerserFactory());
//    factoryMap.put("OUL^R22^REAL", new OUL_R22_TerserFactory());
//    factoryMap.put("OUL^R22^BATCH", new OUL_R22_TerserFactory());
    
    
    public static Terser createSpecificTerser(String messageType, Message message) throws HL7Exception {
        TerserFactory factory = factoryMap.get(messageType);
        if (factory != null) {
            return factory.createSpecificTerser(message);
        } else {
            throw new HL7Exception("Unsupported message type: " + messageType);
        }
    }
}