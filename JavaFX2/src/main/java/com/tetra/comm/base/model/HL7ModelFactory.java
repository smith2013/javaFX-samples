package com.tetra.comm.base.model;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.v25.group.OML_O33_OBSERVATION_REQUEST;
import ca.uhn.hl7v2.model.v25.group.OML_O33_ORDER;
import ca.uhn.hl7v2.model.v25.group.OML_O33_SPECIMEN;
import ca.uhn.hl7v2.model.v25.message.OML_O33;
import ca.uhn.hl7v2.parser.PipeParser;

public class HL7ModelFactory {

    public static OML_O33 createOMLO33Message() throws HL7Exception {
        // 메시지 생성
        OML_O33 message = new OML_O33();

        // MSH 세그먼트 설정
        ca.uhn.hl7v2.model.v25.segment.MSH msh = message.getMSH();
        msh.getFieldSeparator().setValue("|");
        msh.getEncodingCharacters().setValue("^~\\&");
        msh.getSendingApplication().getNamespaceID().setValue("host");
        msh.getReceivingApplication().getNamespaceID().setValue("cobas 8000");
        msh.getDateTimeOfMessage().getTime().setValue("20090508135730");
        msh.getMessageType().getMessageCode().setValue("OML");
        msh.getMessageType().getTriggerEvent().setValue("O33");
        msh.getMessageControlID().setValue("38749");
        msh.getVersionID().getVersionID().setValue("2.5");

        // PID 세그먼트 설정
        ca.uhn.hl7v2.model.v25.segment.PID pid = message.getPATIENT().getPID();
        pid.getSetIDPID().setValue("1");
        pid.getPatientIdentifierList(0).getIDNumber().setValue("PatID3");
        pid.getPatientName(0).getFamilyName().getSurname().setValue("Lastname");
        pid.getPatientName(0).getGivenName().setValue("Firstname");
        pid.getDateTimeOfBirth().getTime().setValue("19881231");
        pid.getAdministrativeSex().setValue("F");

        // SPECIMEN 그룹 및 SPM 세그먼트 설정
        OML_O33_SPECIMEN specimenGroup = message.getSPECIMEN();
        ca.uhn.hl7v2.model.v25.segment.SPM spm = specimenGroup.getSPM();
        spm.getSpecimenID().getIdentifier().setValue("321070");
        spm.getSpecimenType().getIdentifier().setValue("S1");
        spm.getSpecimenCollectionDateTime().getTime().setValue("20101020122000");
        spm.getSpecimenCondition().getIdentifier().setValue("not");
        spm.getSpecimenDescription(0).setValue("Comm1^Comm2^Comm3^Comm4^Comm5");
        spm.getSpecimenRole().getIdentifier().setValue("SC");

        // SAC 세그먼트 설정
        ca.uhn.hl7v2.model.v25.segment.SAC sac = specimenGroup.getSAC();
        sac.getCarrierIdentifier().getEntityIdentifier().setValue("50094");
        sac.getPositionInCarrier().setValue("2");

        // ORDER 그룹 설정
        for (int i = 1; i <= 4; i++) {
            OML_O33_ORDER orderGroup = specimenGroup.getORDER();
            OML_O33_OBSERVATION_REQUEST request = orderGroup.getOBSERVATION_REQUEST();
            
            // TQ1 세그먼트 설정
            TQ1 tq1 = request.getTQ1();
            tq1.getSetIDTQ1().setValue(String.valueOf(i));
            tq1.getPriority().setValue("R");

            // OBR 세그먼트 설정
            OBR obr = orderGroup.getOBR();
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

        return message;
    }

    public static void main(String[] args) {
        try {
            // 메시지 생성 및 인코딩
            OML_O33 message = createOMLO33Message();
            PipeParser parser = new PipeParser();
            String encodedMessage = parser.encode(message);

            // 출력 (확인용)
            System.out.println("Generated HL7 OML_O33 Message:\n" + encodedMessage);
        } catch (HL7Exception e) {
            e.printStackTrace();
        }
    }
}
