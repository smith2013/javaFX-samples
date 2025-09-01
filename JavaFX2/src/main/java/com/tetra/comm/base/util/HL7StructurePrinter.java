package com.tetra.comm.base.util;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Group;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.Segment;
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.model.Structure;
import ca.uhn.hl7v2.model.v25.message.OUL_R22;
import ca.uhn.hl7v2.model.v25.segment.PID;
import ca.uhn.hl7v2.util.Terser;

public class HL7StructurePrinter {

    public static void main(String[] args) {
    	String hl7Message = 
    			"MSH|^~\\&|cobas 8000^1.04||host||20101020111635||OUL^R22|15593||2.5.1||||ER||UNICODE UTF-8|\r" +
    	                "PID|1|PatID1|||Lastname^Firstname||19451231|M|\r" +
    	                "SPM||321015||S1||not|||||P|||C1^C2^C3^C4^C5|||20101019174209||||||||||SC|\r" +
    	                "SAC||||||||||50071|1|\r" +
    	                "OBR|1|||990|\r" +
    	                "TQ1|1||||||||R|\r" +
    	                "OBX|1||990||0.91|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||F|||20101019174423|bmserv^SYSTEM||128|ISE^2^MU\r" +
    	                "TCD|990|1|\r" +
    	                "NTE|1|I|23^ISE Sample range over|I|\r" +
    	                "OBR|2|||990|\r" +
    	                "TQ1|1||||||||R|\r" +
    	                "OBX|2||990||0.70|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||C|||20101019174459|bmserv^SYSTEM||125|ISE^1^MU\r" +
    	                "TCD|990|1|\r" +
    	                "NTE|1|I|23^ISE Sample range over|I|\r" +
    	                "OBR|3|||990|\r" +
    	                "TQ1|1||||||||R|\r" +
    	                "OBX|3||990||0.75|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||F|||20101020095735|bmserv^SYSTEM||125|ISE^1^MU\r" +
    	                "TCD|990|1|\r" +
    	                "NTE|1|I|23^ISE Sample range over|I|\r";
        try {
        	// 파서 생성 및 메시지 파싱
            GenericParser parser = new GenericParser();
            Message message = parser.parse(hl7Message);
////            message.get
//            for (String  groups : message.getNames()) {
//				System.out.println(groups);
//			}	
//            
//            PID pidSegment = message.getPATIENT().getPID();
//            if (pidSegment.isEmpty() ) System.out.println("empty");
//            System.out.println(pidSegment.getDateTimeOfBirth().getTime());
           
            // 메시지 구조 출력
            printMessageStructure(message);

        } catch (HL7Exception e) {
            e.printStackTrace();
        }
    }

    public static void printMessageStructure(Structure structure) throws HL7Exception {
    	 System.out.println("Structure: " + structure.getName());
    	// 구조가 Group일 경우, 자식 세그먼트 및 그룹 탐색
         if (structure instanceof Group) {
             Group group = (Group) structure;
             for (String childName : group.getNames()) {
            	 System.out.println("group name: " + childName);
                 Structure[] children = group.getAll(childName);
                 for (Structure child : children) {
                     printMessageStructure(child); // ?ш? ?몄텧
                 }
             }
         } else if (structure instanceof Segment) {
        	// 세그먼트라면 필드 출력
             Segment segment = (Segment) structure;
             System.out.println("Segment: " + segment.getName());
         }
    }
}
