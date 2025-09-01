package com.tetra.comm.hl7.service;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.segment.MSH;
import ca.uhn.hl7v2.parser.PipeParser;

import java.util.HashMap;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.tetra.comm.base.util.MyBatisUtils;
import com.tetra.comm.base.mappers.JsonMapper;
import com.tetra.comm.hl7.messages.IHL7Messages;
import com.tetra.comm.hl7.model.HL7Message;

public class HL7Parser implements IParser {
	public static void main(String [] args) {
		
		String hl7Message = "MSH|^~\\&|cobas 8000||host||20101020091110||TSREQ^A01^TSREQ|15164||2.5||||ER||UNICODE UTF-8| \r" 
				+ "QPD|TSREQ|15164|321040||40002|3||||S1|SC|R1|S|\r"  
				+ "RCP|I|1|R|\r";
		
			String jsonString = new HL7Parser().parse(IHL7Messages.TEST_RESULT);
			System.out.println(jsonString);
			SqlSessionFactory sqlSessionFactory = MyBatisUtils.getSqlSessionFactory();
			 try (SqlSession session = sqlSessionFactory.openSession()) {
	                JsonMapper jsonMapper = session.getMapper(JsonMapper.class);
	              
	                jsonMapper.insertJson(jsonString);
	                session.commit();
	                System.out.println("Data inserted successfully");
	            }
		
	}

	@Override
	public String parse(String message) {
		// TODO Auto-generated method stub
		ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode jsonNodes = objectMapper.createObjectNode();

        String[] segments = message.split("\r");

        for (String segment : segments) {
            String[] fields = segment.split("\\|");
            ObjectNode segmentNode = objectMapper.createObjectNode();

            String segmentName = fields[0].replaceAll("[^a-zA-Z0-9]", "");
         

            try {
            switch (segmentName) {
	            case "MSH":
	                segmentNode.put("Encoding Characters", fields[1]);
	                segmentNode.put("Sending Application", fields[2]);
	                segmentNode.put("Sending Facility", fields[3]);
	                segmentNode.put("Receiving Application", fields[4]);
	                segmentNode.put("Receiving Facility", fields[5]);
	                segmentNode.put("Date/Time Of Message", fields[6]);
	                segmentNode.put("Security", fields[7]);
	                segmentNode.put("Message Type", fields[8]);
	                segmentNode.put("Message Control ID", fields[9]);
	                segmentNode.put("Processing ID", fields[10]);
	                segmentNode.put("Version ID", fields[11]);
	                break;
	            case "PID":
	                segmentNode.put("Set ID", fields[1]);
	                segmentNode.put("Patient ID", fields[2]);
	                segmentNode.put("Patient Identifier List", fields[3]);
	                segmentNode.put("Alternate Patient ID", fields[4]);
	                segmentNode.put("Patient Name", fields[5]);
	                segmentNode.put("Mother's Maiden Name", fields[6]);
	                segmentNode.put("Date/Time of Birth", fields[7]);
	                segmentNode.put("Sex", fields[8]);
	                segmentNode.put("Patient Alias", fields[9]);
	                segmentNode.put("Race", fields[10]);
	                segmentNode.put("Patient Address", fields[11]);
	                break;
	            case "SPM":
	                segmentNode.put("Set ID", fields[1]);
	                segmentNode.put("Specimen ID", fields[2]);
	                segmentNode.put("Specimen Type", fields[3]);
	                segmentNode.put("Specimen Collection Method", fields[4]);
	                segmentNode.put("Specimen Source Site", fields[5]);
	                segmentNode.put("Specimen Role", fields[6]);
	                segmentNode.put("Specimen Collection Date/Time", fields[17]);
	                segmentNode.put("Specimen Condition", fields[25]);
	                break;
	            case "SAC":
	                segmentNode.put("Container Identifier", fields[10]);
	                segmentNode.put("Container Type", fields[11]);
	                break;
	            case "OBR":
	                segmentNode.put("Set ID", fields[1]);
	                segmentNode.put("Universal Service Identifier", fields[4]);
	                break;
	            case "TQ1":
	                segmentNode.put("Set ID", fields[1]);
	                segmentNode.put("Priority", fields[8]);
	                break;
	            case "OBX":
	                segmentNode.put("Set ID", fields[1]);
	                segmentNode.put("Observation Identifier", fields[3]);
	                segmentNode.put("Observation Value", fields[5]);
	                segmentNode.put("Units", fields[6]);
	                segmentNode.put("References Range", fields[7]);
	                segmentNode.put("Observation Result Status", fields[11]);
	                segmentNode.put("Date/Time of Observation", fields[14]);
	                segmentNode.put("Observation Method", fields[18]);
	                break;
	            case "TCD":
	                segmentNode.put("Universal Service Identifier", fields[1]);
	                segmentNode.put("Test Code Detail", fields[2]);
	                break;
	            case "SID":
                    segmentNode.put("Set ID", fields[1]);
                    
                    // 필드2 (컴포넌트 분리)
                    String[] subFields = fields[1].split("\\^");
                    ArrayNode subFieldsArray = objectMapper.createArrayNode();
                    for (String subField : subFields) {
                        subFieldsArray.add(subField);
                    }
                    segmentNode.set("ID components", subFieldsArray);
                    segmentNode.put("Sub ID", fields[2]);
                    
                    segmentNode.put("Order ID", fields[3]);
                    segmentNode.put("Another ID", fields[4]);
                    break;
                    
	            case "NTE":
	                segmentNode.put("Set ID", fields[1]);
	                segmentNode.put("Source of Comment", fields[2]);
	                segmentNode.put("Comment", fields[3]);
	                break;
	            default:
	                break;
            }
            } catch(Exception e) {
            	
            }
            // 다른 세그먼트에 대해서도 동일하게 처리
         // 동일한 세그먼트 이름을 배열로 처리
            switch(segmentName) {
            case "MSH":
            case "PID":
            case "SPM":
            case "SAC":
            			jsonNodes.set(segmentName, segmentNode);
            			break;
            default:
            	 if (jsonNodes.has(segmentName)) {
                     ArrayNode arrayNode = (ArrayNode) jsonNodes.get(segmentName);
                     arrayNode.add(segmentNode);
                 } else {
                     ArrayNode arrayNode = objectMapper.createArrayNode();
                     arrayNode.add(segmentNode);
                     jsonNodes.set(segmentName, arrayNode);
                 }
            	 break;
            }
           
            
//            jsonNodes.set(segmentName, segmentNode);
        }
        return jsonNodes.toPrettyString();
	}
    
  
}
