package com.tetra.comm.base.drools;


import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class DroolsHL7Example {
    public static void main(String[] args) {
        try {
        	
        	String hl7Message = "MSH|^~\\&|SendingApp|SendingFac|ReceivingApp|ReceivingFac|202307221200||ORU^R01|12345|P|2.3\r"
                    + "PID|||123456||Doe^John||||||||||123 Main St^^Anytown^CA^12345||||||\r"
                    + "OBR|1||1234|TEST^Test Order|||||||||||||||202307221200\r"
                    + "OBX|1|NM|1234-5^Test Result||4.5|mg/dL|3.0-5.0|N|||F\r";

            // HL7 메시지 파싱 및 처리
            HL7MessageProcessor processor = new HL7MessageProcessor(hl7Message);
            processor.parseHL7Message(hl7Message);
            
            KieServices ks = KieServices.Factory.get();
            KieContainer kContainer = ks.getKieClasspathContainer();
            KieSession kSession = kContainer.newKieSession("ksession-rules");

            HL7MessageProcessor oruMessage = new HL7MessageProcessor("ORU^R01");
            HL7MessageProcessor otherMessage = new HL7MessageProcessor("ADT^A01");

            kSession.insert(processor);
//            kSession.insert(otherMessage);

            kSession.fireAllRules();
            kSession.dispose();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
