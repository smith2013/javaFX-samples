package com.tetra.comm.base;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Group;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.OUL_R22;
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.Terser;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HL7ResultParsingToJson {

	public static void main(String[] args) {
		// Sample HL7 message
//		String hl7Message = "MSH|^~\\&|cobas 8000^1.04||host||20101020111635||OUL^R22|15593||2.5.1||||ER||UNICODE UTF-8|\r"
//				+ "PID|1|PatZID1|321015||Lastname^Firstname||19451231|M|\r"
//				+ "SPM||321015||S1||not|||||P|||C1^C2^C3^C4^C5|||20101019174209||||||||||SC|\r"
//				+ "SAC||||||||||50071|1|\r" + "OBR|1|||990|\r" + "TQ1|1||||||||R|\r"
//				+ "OBX|1||990||0.91|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||F|||20101019174423|bmserv^SYSTEM||128|ISE^2^MU\r"
//				+ "TCD|990|1|\r" + "NTE|1|I|23^ISE Sample range over|I|\r" + "OBR|2|||991|\r" + "TQ1|1||||||||R|\r"
//				+ "OBX|2||992||0.70|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||C|||20101019174459|bmserv^SYSTEM||125|ISE^1^MU\r"
//				+ "TCD|990|1|\r" + "NTE|1|I|23^ISE Sample range over|I|\r" + "OBR|3|||992|\r" + "TQ1|1||||||||R|\r"
//				+ "OBX|3||992||0.75|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||F|||20101020095735|bmserv^SYSTEM||125|ISE^1^MU\r"
//				+ "TCD|992|1|\r" + "NTE|1|I|23^ISE Sample range over|I|\r";

		String hl7Message = "MSH|^~\\&|cobas 8000||host||20101020091110||TSREQ^TSREQ|15164||2.5||||ER||UNICODE UTF-8|\r" +
                "QPD|TSREQ|15164|321040||40002|3||||S1|SC|R1|S|\r" +
                "RCP|I|1|R|\r";
		try {
			// Parse the HL7 message
			PipeParser parser = new PipeParser();
			Message message = parser.parse(hl7Message);

			// Use Terser to extract values from the message
			Terser terser = new Terser(message);
			Group group = (Group) message;
			List<Map<String, Object>> orders = new ArrayList<>();
			Map<String, Object> resultMap = new HashMap<>();
			Map<String, Object> observation = new HashMap<>();
			Arrays.stream(group.getNames()).forEach(name -> {
				int index = 0;
				try {

					switch (name.substring(0, 3)) {

					case "MSH" -> {
						Map<String, Object> mshMap = new HashMap<>();
						mshMap.put("sendingApplication", terser.get("/MSH-3"));
						mshMap.put("sendingFacility", terser.get("/MSH-4"));
						mshMap.put("receivingApplication", terser.get("/MSH-5"));
						mshMap.put("dateTimeOfMessage", terser.get("/MSH-7"));
						mshMap.put("messageType", terser.get("/MSH-9-1"));
						mshMap.put("messageTrigger", terser.get("/MSH-9-2"));
						resultMap.put("MSH", mshMap);
					}
					case "PID" -> {
						Map<String, Object> pidMap = new HashMap<>();
						pidMap.put("patientId", terser.get("/PID-3"));
						pidMap.put("patientName", terser.get("/PID-5"));
						pidMap.put("patientBirthDate", terser.get("/PID-7"));
						pidMap.put("patientSex", terser.get("/PID-8"));
						resultMap.put("PID", pidMap);
					}
					case "SPM" -> {
						// Process SPM segment

						Map<String, Object> spmMap = new HashMap<>();
						spmMap.put("specimenId", terser.get("/SPM-2"));
						spmMap.put("specimenType", terser.get("/SPM-4"));
						spmMap.put("collectionDate", terser.get("/SPM-17"));
						resultMap.put("SPM", spmMap);
					}
					case "SAC" -> {

						// Process SAC segment

						Map<String, Object> sacMap = new HashMap<>();
						sacMap.put("containerIdentifier", terser.get("/SAC-10"));
						sacMap.put("containerStatus", terser.get("/SAC-11"));
						resultMap.put("SAC", sacMap);

					}
					case "OBR" -> {

						Map<String, Object> obrMap = new HashMap<>();
						obrMap.put("orderNumber", terser.get("/" + name + "-1"));
						obrMap.put("testId", terser.get("/" + name + "-4"));
						observation.put("OBR", obrMap);

					}
					case "TQ1" -> {
						// Process TQ1 segment
						Map<String, Object> tq1Map = new HashMap<>();
						tq1Map.put("timingQuantity", terser.get("/" + name + "-1"));
						observation.put("TQ1", tq1Map);

					}

					case "OBX" -> {
						Map<String, Object> obxMap = new HashMap<>();
						obxMap.put("observationId", terser.get("/" + name + "-3"));
						obxMap.put("value", terser.get("/" + name + "-5"));
						obxMap.put("units", terser.get("/" + name + "-6"));
						obxMap.put("referenceRange", terser.get("/" + name + "-7"));
						obxMap.put("abnormalFlags", terser.get("/" + name + "-8"));
						observation.put("OBX", obxMap);

					}
					case "TCD" -> {
						Map<String, Object> tcdMap = new HashMap<>();
						tcdMap.put("Universal Service Identifier.", terser.get("/" + name + "-1"));
						tcdMap.put("Auto-dilution factor.", terser.get("/" + name + "-2"));
						observation.put("TCD", tcdMap);

					}
					case "NTE" -> {
						Map<String, Object> nteMap = new HashMap<>();
						nteMap.put("noteCode", terser.get("/" + name + "-3"));
						nteMap.put("noteText", terser.get("/" + name + "-3-2"));
						nteMap.put("Source of comment text.", terser.get("/" + name + "-2"));
						nteMap.put("Code for qualifying the comment segment type.", terser.get("/" + name + "-4"));
						observation.put("NTE", nteMap);

						orders.add(index++, observation);
					}
					
					case "QPD" -> {
				        Map<String, Object> qpdMap = new HashMap<>();
				        qpdMap.put("queryTag", terser.get("/QPD-1"));
				        qpdMap.put("messageQueryName", terser.get("/QPD-2"));
				        qpdMap.put("queryID", terser.get("/QPD-3"));
				        qpdMap.put("testCode", terser.get("/QPD-4"));
				        resultMap.put("QPD", qpdMap);
				    }
				    case "RCP" -> {
				        Map<String, Object> rcpMap = new HashMap<>();
				        rcpMap.put("queryPriority", terser.get("/RCP-1"));
				        rcpMap.put("limitedNumberOfResults", terser.get("/RCP-2"));
				        resultMap.put("RCP", rcpMap);
				    }

					default -> System.out.println(name.substring(0, 2));
					}

				} catch (HL7Exception e) {
					e.printStackTrace();
				}

			});
			// Combine everything into a final result map

//            resultMap.put("MSH", mshMap);
//            resultMap.put("PID", pidMap);
//            resultMap.put("SPM", spmMap);
//            resultMap.put("SAC", sacMap);
//            resultMap.put("Orders", orders);

			// Convert the result map to JSON using Jackson
			resultMap.put("Orders", orders);
			ObjectMapper objectMapper = new ObjectMapper();
			String jsonOutput = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(resultMap);

			// Print the JSON output
			System.out.println(jsonOutput);

//			Map<String, Object> resultMap2 = objectMapper.readValue(jsonOutput, Map.class);
//
//			 // orders 배열 가져오기
//			List<Map<String, Object>> orders2 = (List<Map<String, Object>>) resultMap.get("Orders");
//
//			/// orders[0] 값 가져오기
//			Map<String, Object> order0 = orders2.get(0);
//
//			 // orders[0]의 OBX 값 출력
//			System.out.println(order0.get("OBX"));

		} catch (HL7Exception | IOException e) {
			e.printStackTrace();
		}
	}
}
