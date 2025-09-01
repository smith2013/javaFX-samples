package com.tetra.comm.hl7.model;

import ca.uhn.hl7v2.parser.DefaultModelClassFactory;
import ca.uhn.hl7v2.parser.ModelClassFactory;
import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import java.util.HashMap;
import java.util.Map;

public class CustomModelClassFactory extends DefaultModelClassFactory {

    private static final Map<String, Class<? extends Message>> customMessageTypes = new HashMap<>();

    static {
        customMessageTypes.put("TSREQ", TSREQ.class);
    }

    public Class<? extends Message> getMessageClass(String theName, String theVersion) throws HL7Exception {
        Class<? extends Message> messageClass = customMessageTypes.get(theName);
        if (messageClass != null) {
            return messageClass;
        }
        return super.getMessageClass(theName, theVersion, false);
    }
}
