package com.tetra.comm.base.util;
import com.tetra.comm.hl7.messages.IHL7Messages;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.Segment;
import ca.uhn.hl7v2.model.v25.message.OUL_R22;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.Terser;

public class HL7StructureExplorer {
	
	public static void main(String [] args) {
		String hl7MessageString = IHL7Messages.RESULT_REPORT;
    	PipeParser parser = new PipeParser();
        try {
			Message message = parser.parse(hl7MessageString);
			exploreStructure(message);
		} catch (HL7Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
    public static void exploreStructure(Message message) {
    	
    	OUL_R22 oulMessage = new OUL_R22();
        try {
			oulMessage.parse(message.encode());
		} catch (HL7Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        Terser terser = new Terser(oulMessage);
        try {
			System.out.println(terser.get("/.OBX-3-2"));
		} catch (HL7Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

       
        	 // 메시지의 세그먼트를 탐색합니다.
		
			     try {
			         // i번째 세그먼트를 가져옵니다.
			    	 String segmentName = "OBX";
			         Segment segment = terser.getSegment(segmentName);
			        
			         System.out.println("Segment: " + segment.getName());
			         
			         // 세그먼트의 필드를 탐색합니다.
			         for (int j = 1; j <= segment.numFields(); j++) {
			             try {
			                 // j번째 필드를 가져옵니다.
			                 String field = terser.get(segment.getName() + "-" + j);
			                 System.out.println("  Field " + j + ": " + field);
			             } catch (HL7Exception e) {
			                 System.out.println("  Field " + j + ": Error retrieving field");
			             }
			         }
			     } catch (HL7Exception e) {
			        
			        
			     }
			 
        }
    }
