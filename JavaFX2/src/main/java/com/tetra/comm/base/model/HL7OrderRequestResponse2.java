package com.tetra.comm.base.model;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.v25.message.OML_O33;
import ca.uhn.hl7v2.model.v25.segment.MSH;
import ca.uhn.hl7v2.model.v25.segment.PID;
import ca.uhn.hl7v2.model.v25.segment.SPM;
import ca.uhn.hl7v2.model.v25.segment.OBR;
import ca.uhn.hl7v2.parser.PipeParser;
import ca.uhn.hl7v2.parser.Parser;
import ca.uhn.hl7v2.model.AbstractMessage;

public class HL7OrderRequestResponse2 {

    public static void main(String[] args) throws HL7Exception {
        // 메시지 객체 생성
        AbstractMessage response = new OML_O33();

        // MSH 세그먼트 설정
        MSH msh = new MSH(response, null);
        msh.getFieldSeparator().setValue("|");
        msh.getEncodingCharacters().setValue("^~\\&");
        msh.getSendingApplication().getNamespaceID().setValue("host");
        msh.getReceivingApplication().getNamespaceID().setValue("cobas 8000");
        msh.getDateTimeOfMessage().getTime().setValue("20090508135730");
        msh.getMessageType().getMessageCode().setValue("OML");
        msh.getMessageType().getTriggerEvent().setValue("O33");
        msh.getMessageControlID().setValue("38749");
        msh.getVersionID().getVersionID().setValue("2.5");
        response.addNonstandardSegment(msh.getName());

        // PID 세그먼트 설정
        PID pid = new PID(response, null);
        pid.getPatientIdentifierList(0).getIDNumber().setValue("PatID3");
        pid.getPatientName(0).getFamilyName().getSurname().setValue("Lastname");
        pid.getPatientName(0).getGivenName().setValue("Firstname");
        pid.getDateTimeOfBirth().getTime().setValue("19881231");
        pid.getAdministrativeSex().setValue("F");
        response.addNonstandardSegment(pid.getName());

        // SPM 세그먼트 설정
        SPM spm = new SPM(response, null);
        spm.getSpecimenID().getEip1_PlacerAssignedIdentifier().getEi1_EntityIdentifier().setValue("321070");
        spm.getSpecimenType().getIdentifier().setValue("S1");
        spm.getSpecimenCollectionDateTime().getRangeStartDateTime().getTime().setValue("20101020122000");
        spm.getContainerType().getIdentifier().setValue("SC");

        response.addNonstandardSegment(spm.getName());

        // OBR 세그먼트 설정
        for (int i = 1; i <= 4; i++) {
            OBR obr = new OBR(response, null);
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

            // 메시지에 OBR 세그먼트 추가
           
            response.addNonstandardSegment(obr.getName());
        }

        // 메시지에 세그먼트 추가
//        response.addNonstandardSegment(msh);
//        response.addNonstandardSegment(pid);
//        response.addNonstandardSegment(spm);
        
//        response.addNonstandardSegment(msh.getName());

        // 응답 메시지 인코딩 및 출력
        Parser parser = new PipeParser();
        String responseString = parser.encode(response);
        System.out.println("Generated Order Response:\n" + responseString);
    }
}
