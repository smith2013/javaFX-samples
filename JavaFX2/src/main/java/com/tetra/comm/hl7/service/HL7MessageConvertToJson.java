package com.tetra.comm.hl7.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tetra.comm.hl7.model.HL7C8kMessage;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Group;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.MessageQuery.Result;
import ca.uhn.hl7v2.util.Terser;

public class HL7MessageConvertToJson {

	public static void main(String[] args) {
		// Sample HL7 message
		String hl7Message = "MSH|^~\\&|cobas 8000^1.04||host||20101020111635||OUL^R22|15593||2.5.1||||ER||UNICODE UTF-8|\r"
				+ "PID|1|PatZID1|321015||Lastname^Firstname||19451231|M|\r"
				+ "SPM||321015||S1||not|||||P|||C1^C2^C3^C4^C5|||20101019174209||||||||||SC|\r"
				+ "SAC||||||||||50071|1|\r" + "OBR|1|||990|\r" + "TQ1|1||||||||R|\r"
				+ "OBX|1||990||0.91|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||F|||20101019174423|bmserv^SYSTEM||128|ISE^2^MU\r"
				+ "TCD|990|1|\r" + "NTE|1|I|23^ISE Sample range over|I|\r" + "OBR|2|||991|\r" + "TQ1|1||||||||R|\r"
				+ "SID|10003^^1310003^ASY^4^0|244929|5257|"+ "\r"  
				+ "OBX|2||991||0.70|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||C|||20101019174459|bmserv^SYSTEM||125|ISE^1^MU\r"
				+ "TCD|991|1|\r" + "NTE|1|I|23^ISE Sample range over|I|\r" + "OBR|3|||992|\r" + "TQ1|1||||||||R|\r"
				+ "OBX|3||992||0.75|mmol/L|^TECH~^NORM~^CRIT~< 0^USER||||F|||20101020095735|bmserv^SYSTEM||125|ISE^1^MU\r"
				+ "TCD|992|1|\r" + "NTE|1|I|23^ISE Sample range over|I|\r"
				+ "SID|10019^^1310019^ASY^7^0|258852|2892|"+ "\r"  ;

		try {
			// Parse the HL7 message
			PipeParser parser = new PipeParser();
			Message message = parser.parse(hl7Message);

			message.getName();
			// Use Terser to extract values from the message
			Terser terser = new Terser(message);
			Group group = (Group) message;
			List<Map<String, Object>> results = new ArrayList<>();
			Map<String, Object> resultMap = new HashMap<>();
			Map<String, Object> observation = new HashMap<>();
			Arrays.stream(group.getNames()).forEach(name -> {
				int index = 0;
				try {

					switch (name.substring(0, 3)) {

					case "MSH" -> {
						Map<String, Object> mshMap = new HashMap<>();
						mshMap.put("sendingApplication", terser.get("/" + name + "-3"));
						mshMap.put("sendingFacility", terser.get("/" + name + "-4"));
						mshMap.put("receivingApplication", terser.get("/" + name + "-5"));
						mshMap.put("dateTimeOfMessage", terser.get("/" + name + "-7"));
						mshMap.put("messageType", terser.get("/" + name + "-9-1"));
						mshMap.put("messageTrigger", terser.get("/" + name + "-9-2"));

						mshMap.put("Processing ID", terser.get("/" + name + "-10"));
						mshMap.put("Version ID", terser.get("/" + name + "-11"));
						resultMap.put("MSH", mshMap);
					}
					case "PID" -> {
						Map<String, Object> pidMap = new HashMap<>();
						pidMap.put("patientId", terser.get("/" + name + "-3"));
						pidMap.put("patientName", terser.get("/" + name + "-5"));
						pidMap.put("patientBirthDate", terser.get("/" + name + "-7"));
						pidMap.put("patientSex", terser.get("/" + name + "-8"));
						resultMap.put("PID", pidMap);
					}
					case "SPM" -> {
						// Process SPM segment

						Map<String, Object> spmMap = new HashMap<>();
						spmMap.put("specimenId", terser.get("/" + name + "-2"));
						spmMap.put("specimenType", terser.get("/" + name + "-4"));
						spmMap.put("collectionDate", terser.get("/" + name + "-17"));
						resultMap.put("SPM", spmMap);
					}
					case "SAC" -> {

						// Process SAC segment

						Map<String, Object> sacMap = new HashMap<>();
						sacMap.put("containerIdentifier", terser.get("/" + name + "-10"));
						sacMap.put("Container Type", terser.get("/" + name + "-11"));
						resultMap.put("SAC", sacMap);

					}
					case "OBR" -> {

						Map<String, Object> obrMap = new HashMap<>();
						obrMap.put("orderNumber", terser.get("/" + name + "-1"));
						obrMap.put("Universal Service Identifier", terser.get("/" + name + "-4"));
						observation.put("OBR", obrMap);

					}
					case "TQ1" -> {
						// Process TQ1 segment
						Map<String, Object> tq1Map = new HashMap<>();
						tq1Map.put("timingQuantity", terser.get("/" + name + "-1"));
						tq1Map.put("Priority", terser.get("/" + name + "-8"));
						observation.put("TQ1", tq1Map);

					}

					case "OBX" -> {
						Map<String, Object> obxMap = new HashMap<>();

						obxMap.put("Set ID", terser.get("/" + name + "-1"));
						obxMap.put("Observation Identifier", terser.get("/" + name + "-3"));
						obxMap.put("Observation Value", terser.get("/" + name + "-5"));
						obxMap.put("Units", terser.get("/" + name + "-6"));
						obxMap.put("References Range", terser.get("/" + name + "-7"));
						obxMap.put("abnormalFlags", terser.get("/" + name + "-8"));
						obxMap.put("Observation Result Status", terser.get("/" + name + "-11"));
						obxMap.put("Date/Time of Observation", terser.get("/" + name + "-14"));
						obxMap.put("Observation Method", terser.get("/" + name + "-18"));
						observation.put("OBX", obxMap);

					}
					case "TCD" -> {
						Map<String, Object> tcdMap = new HashMap<>();
						tcdMap.put("Universal Service Identifier.", terser.get("/" + name + "-1"));
						tcdMap.put("Auto-dilution factor.", terser.get("/" + name + "-2"));
						observation.put("TCD", tcdMap);

					}
					case "SID" -> {
						Map<String, Object> sidMap = new HashMap<>();
						sidMap.put("Set ID", terser.get("/" + name + "-1"));
//						sidMap.put("Set ID", terser.get("/" + name + "-1.*"));
						System.out.println(terser.getSegment(name));
						// 필드2 (컴포넌트 분리)
						String[] subFields = ((String) sidMap.get("Set ID")).split("\\^");
						
//						sidMap.set("ID components", subFieldsArray);
						sidMap.put("Sub ID", terser.get("/" + name + "-2"));

						sidMap.put("Order ID", terser.get("/" + name + "-3"));
						sidMap.put("Another ID",terser.get("/" + name + "-4"));
						observation.put("SID", sidMap);
					}
					case "NTE" -> {
						Map<String, Object> nteMap = new HashMap<>();
						nteMap.put("noteCode", terser.get("/" + name + "-3"));
						nteMap.put("noteText", terser.get("/" + name + "-3-2"));
						nteMap.put("Source of comment text.", terser.get("/" + name + "-2"));
						nteMap.put("Code for qualifying the comment segment type.", terser.get("/" + name + "-4"));
						observation.put("NTE", nteMap);

						results.add(index++, new HashMap(observation));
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
			resultMap.put("Results", results);
			ObjectMapper objectMapper = new ObjectMapper();
			String jsonOutput = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(resultMap);

			// Print the JSON output
			System.out.println(jsonOutput);
			HL7C8kMessage resultMessage = objectMapper.readValue(jsonOutput, HL7C8kMessage.class);

			// Drools 초기화
            KieServices kieServices = KieServices.Factory.get();
            KieContainer kieContainer = kieServices.getKieClasspathContainer();
            KieSession kieSession = kieContainer.newKieSession("ksession-other-rules");

            // 자바 객체를 Drools 세션에 삽입
            kieSession.insert(resultMessage);
            for (@SuppressWarnings("deprecation") Result result : resultMessage.getResults()) {
                kieSession.insert(result);
            }

            // 규칙 실행
            kieSession.fireAllRules();

            // 세션 종료
            kieSession.dispose();

		} catch (HL7Exception | IOException e) {
			e.printStackTrace();
		}
	}
}