package com.tetra.comm.hl7.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.v25.message.ORU_R01;
import ca.uhn.hl7v2.model.v25.message.*;
import ca.uhn.hl7v2.parser.PipeParser;

import java.io.IOException;
import java.util.Random;

	

public class HL7MessageGenerator {
	    private static final Random random = new Random();

	    public static String generateHL7Message(String messageType) throws HL7Exception {
	        switch (messageType) {
	            case "ORDER_REQUEST":
	                return generateOrderRequestMessage();
	            case "ORDER_RESPONSE":
	                return generateOrderResponseMessage();
	            case "RESULT":
	                return generateResultMessage();
	            case "QC_RESULT":
	                return generateQcResultMessage();
	            default:
	                throw new IllegalArgumentException("Unsupported message type: " + messageType);
	        }
	    }

	    private static String generateOrderRequestMessage() throws HL7Exception {
	        ORU_R01 oru = new ORU_R01();
	        try {
				oru.initQuickstart("ORU", "R01", "P");
			} catch (HL7Exception | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        oru.getMSH().getFieldSeparator().setValue("|");
	        oru.getMSH().getSendingApplication().getNamespaceID().setValue("App");
	        oru.getMSH().getSendingFacility().getNamespaceID().setValue("Facility");

	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBR().getSetIDOBR().setValue("1");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBR().getUniversalServiceIdentifier().getIdentifier().setValue("TEST");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBR().getUniversalServiceIdentifier().getText().setValue("Test Order Request");

	        PipeParser parser = new PipeParser();
	        return parser.encode(oru);
	    }

	    private static String generateOrderResponseMessage() throws HL7Exception {
	        ORU_R01 oru = new ORU_R01();
	        try {
				oru.initQuickstart("ORU", "R01", "P");
			} catch (HL7Exception | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        oru.getMSH().getFieldSeparator().setValue("|");
	        oru.getMSH().getSendingApplication().getNamespaceID().setValue("App");
	        oru.getMSH().getSendingFacility().getNamespaceID().setValue("Facility");

	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBR().getSetIDOBR().setValue("1");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBR().getUniversalServiceIdentifier().getIdentifier().setValue("RESP");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBR().getUniversalServiceIdentifier().getText().setValue("Test Order Response");

	        PipeParser parser = new PipeParser();
	        return parser.encode(oru);
	    }

	    private static String generateResultMessage() throws HL7Exception {
	        ORU_R01 oru = new ORU_R01();
	        try {
				oru.initQuickstart("ORU", "R01", "P");
			} catch (HL7Exception | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        oru.getMSH().getFieldSeparator().setValue("|");
	        oru.getMSH().getSendingApplication().getNamespaceID().setValue("App");
	        oru.getMSH().getSendingFacility().getNamespaceID().setValue("Facility");

	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBSERVATION().getOBX().getSetIDOBX().setValue("1");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBSERVATION().getOBX().getObservationIdentifier().getIdentifier().setValue("RESULT");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBSERVATION().getOBX().getObservationIdentifier().getText().setValue("Test Result");

	        PipeParser parser = new PipeParser();
	        return parser.encode(oru);
	    }

	    private static String generateQcResultMessage() throws HL7Exception {
	        ORU_R01 oru = new ORU_R01();
	        try {
				oru.initQuickstart("ORU", "R01", "P");
			} catch (HL7Exception | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

	        oru.getMSH().getFieldSeparator().setValue("|");
	        oru.getMSH().getSendingApplication().getNamespaceID().setValue("App");
	        oru.getMSH().getSendingFacility().getNamespaceID().setValue("Facility");

	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBSERVATION().getOBX().getSetIDOBX().setValue("1");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBSERVATION().getOBX().getObservationIdentifier().getIdentifier().setValue("QC");
	        oru.getPATIENT_RESULT().getORDER_OBSERVATION().getOBSERVATION().getOBX().getObservationIdentifier().getText().setValue("QC Result");

	        PipeParser parser = new PipeParser();
	        return parser.encode(oru);
	    }

	    public static void main(String[] args) throws HL7Exception {
	        String[] messageTypes = {"ORDER_REQUEST", "ORDER_RESPONSE", "RESULT", "QC_RESULT"};
	        for (int i = 0; i < 5000; i++) {
	            String randomMessageType = messageTypes[random.nextInt(messageTypes.length)];
	            System.out.println(generateHL7Message(randomMessageType));
	        }
	    }
}

