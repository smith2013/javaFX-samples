package com.tetra.comm.base.model;
import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.v25.group.OML_O33_ORDER;
import ca.uhn.hl7v2.model.v25.group.OML_O33_SPECIMEN;
import ca.uhn.hl7v2.model.v25.group.OML_O33_TIMING;
import ca.uhn.hl7v2.model.v25.message.OML_O33;
import ca.uhn.hl7v2.model.v25.segment.MSH;
import ca.uhn.hl7v2.model.v25.segment.OBR;
import ca.uhn.hl7v2.model.v25.segment.PID;
import ca.uhn.hl7v2.model.v25.segment.SAC;
import ca.uhn.hl7v2.model.v25.segment.SPM;
import ca.uhn.hl7v2.parser.Parser;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.util.Terser;

public class HL7OrderRequestResponse {
    
    public static void main(String[] args) throws HL7Exception {
        // HL7 메시지 오더 요청 예시 (Data Manager가 보낸 메시지)
        String hl7RequestMessage = "MSH|^~\\&|cobas 8000||host||20101020091052||TSREQ^TSREQ^TSREQ|15161||2.5||||ER||UNICODE UTF-8|\r" +
                                   "QPD|TSREQ|15161|321070||50094|2||||S1|SC|R1|R|\r" +
                                   "RCP|I|1|R|\r";
        
        // 1. HL7 요청 메시지 파싱
        Parser parser = new PipeParser();
        Message request = parser.parse(hl7RequestMessage);
        
        // Terser로 QPD 세그먼트 추출
        Terser terser = new Terser(request);
        String sampleID = terser.get("/QPD-3");
        String rackID = terser.get("/QPD-5");
        String rackPosition = terser.get("/QPD-6");
        
        System.out.println("Received Order Request for Sample ID: " + sampleID + ", Rack ID: " + rackID + ", Rack Position: " + rackPosition);
        
        // 2. 응답 메시지 생성 (Host가 보내는 메시지)
        OML_O33 response = new OML_O33();
        
        // MSH 세그먼트 설정
        MSH mshResponse = response.getMSH();
        mshResponse.getFieldSeparator().setValue("|");  // MSH-1 필드 구분자 설정
        mshResponse.getEncodingCharacters().setValue("^~\\&");
        mshResponse.getSendingApplication().getNamespaceID().setValue("host");
        mshResponse.getReceivingApplication().getNamespaceID().setValue("cobas 8000");
        
        mshResponse.getDateTimeOfMessage().getTime().setValue("20090508135730");
        mshResponse.getMessageType().getMessageCode().setValue("OML");
        mshResponse.getMessageType().getTriggerEvent().setValue("O33");
        mshResponse.getMessageControlID().setValue("38749");
        mshResponse.getVersionID().getVersionID().setValue("2.5");
        
        // PID 세그먼트 설정
        PID pid = response.getPATIENT().getPID();
        pid.getPatientIdentifierList(0).getIDNumber().setValue("PatID3");
        pid.getPatientName(0).getFamilyName().getSurname().setValue("Lastname");
        pid.getPatientName(0).getGivenName().setValue("Firstname");
        pid.getDateTimeOfBirth().getTime().setValue("19881231");
        pid.getAdministrativeSex().setValue("F");
        
        // SPM 세그먼트 설정
        
        OML_O33_SPECIMEN specimenGroup = response.getSPECIMEN();  // OML_O33_SPECIMEN 그룹 접근
        SPM spm = specimenGroup.getSPM();  // SPM 세그먼트 접근

        spm.getSpecimenID().getEip1_PlacerAssignedIdentifier().getEi1_EntityIdentifier().setValue("321070");
        spm.getSpecimenType().getIdentifier().setValue("S1");
        spm.getSpecimenCollectionDateTime().getRangeStartDateTime().getTime().setValue("20101020122000");
        spm.getContainerType().getIdentifier().setValue("SC");

//        SAC||||||||||50094|2
        SAC sac = specimenGroup.getSAC();
        sac.getSac10_CarrierIdentifier().getEi1_EntityIdentifier().setValue("50094");
        sac.getSac11_PositionInCarrier().getNa1_Value1().setValue("2");
        

        // ORDER 그룹 설정
       
        for (int i = 1; i <= 4; i++) {
        	 OML_O33_ORDER orderGroup = specimenGroup.insertORDER(i - 1);

            // TIMING 그룹에서 TQ1 세그먼트 설정
            OML_O33_TIMING timingGroup = orderGroup.getTIMING();
            ca.uhn.hl7v2.model.v25.segment.TQ1 tq1 = timingGroup.getTQ1();
            tq1.getSetIDTQ1().setValue(String.valueOf(i));
//            tq1.getPriority().setValue("R");

            // OBR 세그먼트 설정
            OBR obr = orderGroup.getOBSERVATION_REQUEST().getOBR();
            obr.getSetIDOBR().setValue(String.valueOf(i));
            switch (i) {
                case 1:
                    obr.getUniversalServiceIdentifier().getIdentifier().setValue("990");
                    break;
                case 2:
                    obr.getUniversalServiceIdentifier().getIdentifier().setValue("991");
                    break;
                case 3:
                    obr.getUniversalServiceIdentifier().getIdentifier().setValue("8781");
                    break;
                case 4:
                    obr.getUniversalServiceIdentifier().getIdentifier().setValue("8717");
                    obr.getFillerOrderNumber().getEntityIdentifier().setValue("Inc");
                    break;
            }
            obr.getResultStatus().setValue("A");
        }

        // 응답 메시지 파싱 및 출력
        
        String responseString = parser.encode(response);
        System.out.println("Generated Order Response:\n" + responseString);
    }
}
