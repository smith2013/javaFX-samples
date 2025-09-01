package com.tetra.comm.base;

import java.util.Arrays;
import java.util.stream.Collectors;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.message.OML_O33;
import ca.uhn.hl7v2.model.v25.segment.*;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.Terser;

public class HL7OrderCreator {
	public static void main(String[] args) throws Exception {
		// Step 1: TSREQ 메시지 파싱
		String tsreqMessage = "MSH|^~\\&|cobas 8000||host||20101020091052||TSREQ^TSREQ|15161||2.5||||ER||UNICODE UTF-8|\r"
				+ "QPD|TSREQ|15161|321070||50094|2||||S1|SC|R1|R|\r" + "RCP|I|1|R|\r";

		PipeParser parser = new PipeParser();
		Message tsreqParsedMessage = parser.parse(tsreqMessage);
		Terser terser = new Terser(tsreqParsedMessage);

		// Step 2: 정보 추출
		String patientId = terser.get("/QPD-3");
		String specimenId = terser.get("/QPD-4");
		String testCode = terser.get("/QPD-5");
		String priority = terser.get("/RCP-3");

		// Step 3: OML^O33 메시지 생성
		OML_O33 omlMessage = new OML_O33();
		omlMessage.initQuickstart("OML", "O33", "P");

		// MSH 세그먼트 설정
		MSH msh = omlMessage.getMSH();
		msh.getSendingApplication().getNamespaceID().setValue("host");
		msh.getReceivingApplication().getNamespaceID().setValue("cobas 8000");
		msh.getDateTimeOfMessage().getTime().setValue("20090508135730");
		msh.getMessageType().getMessageCode().setValue("OML");
		msh.getMessageType().getTriggerEvent().setValue("O33");

		// PID 세그먼트 설정
		PID pid = omlMessage.getPATIENT().getPID();
		pid.getPatientIdentifierList(0).getCx1_IDNumber().setValue(patientId);
		pid.getPatientName(0).getFamilyName().getSurname().setValue("Lastname");
		pid.getPatientName(0).getGivenName().setValue("Firstname");
		pid.getDateTimeOfBirth().getTime().setValue("19881231");
		pid.getAdministrativeSex().setValue("F");

		// SPM 세그먼트 설정
		SPM spm = omlMessage.getSPECIMEN().getSPM();
		spm.getSpecimenID().getPlacerAssignedIdentifier().getEntityIdentifier().setValue(specimenId);
		spm.getSpecimenType().getCwe1_Identifier().setValue("S1");
//        spm.getSpecimenSource().getCwe1_Identifier().setValue("not");
		spm.getSpecimenCollectionDateTime().getDr1_RangeStartDateTime().getTime().setValue("20101020122000");

		// SAC 세그먼트 설정
		SAC sac = omlMessage.getSPECIMEN().getSAC();
		sac.getContainerIdentifier().getEntityIdentifier().setValue(specimenId);
		sac.getCarrierIdentifier().getEi1_EntityIdentifier().setValue("50009");
		sac.getSac11_PositionInCarrier().getNa1_Value1().setValue("1");
		// TQ1 및 OBR 세그먼트 설정
		String[] obrCodes = { "990", "991", "8781", "8717^Inc" };
		for (int i = 0; i < obrCodes.length; i++) {
			TQ1 tq1 = omlMessage.getSPECIMEN(i).getORDER().getTIMING().getTQ1();
			tq1.getSetIDTQ1().setValue("1");
			tq1.getTq111_TextInstruction().setValue("R");
//            tq1.getPriority(). 

			OBR obr = omlMessage.getSPECIMEN(i).getORDER().getOBSERVATION_REQUEST().getOBR();
			obr.getSetIDOBR().setValue(String.valueOf(i + 1));
			obr.getUniversalServiceIdentifier().getIdentifier().setValue(obrCodes[i].split("\\^")[0]);
			if (obrCodes[i].contains("^")) {
				obr.getUniversalServiceIdentifier().getText().setValue(obrCodes[i].split("\\^")[1]);
			}
			obr.getObr11_SpecimenActionCode().setValue("A");
		}

		// Step 4: 메시지 출력
		boolean[] foundFirstSPM = { false };
		String omlEncodedMessage = parser.encode(omlMessage);
		omlEncodedMessage = Arrays.stream(omlEncodedMessage.split("\r")).filter(segment -> {
			
			if (segment.startsWith("SPM")) {
				if (!foundFirstSPM[0]) {
					foundFirstSPM[0] = true;
					return true; // 첫 번째 SPM만 남김
				}
				return false; // 첫 번째 이후 SPM 제거
			} 
			if (segment.startsWith("ORC")) return false;
			return true; // SPM이 아닌 세그먼트는 유지
		}) // ORC로 시작하는 행 제거
		.collect(Collectors.joining("\r")); // \r로 다시 조인

		System.out.println(omlEncodedMessage);
	}
}
