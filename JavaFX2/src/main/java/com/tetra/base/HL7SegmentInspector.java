package com.tetra.base;

import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.model.Segment;
import ca.uhn.hl7v2.model.Type;
import ca.uhn.hl7v2.model.v25.message.ORU_R01;
import ca.uhn.hl7v2.parser.GenericParser;
import ca.uhn.hl7v2.parser.Parser;
import ca.uhn.hl7v2.util.Terser;

public class HL7SegmentInspector {

    public static void main(String[] args) {
        // HL7 메시지
        String hl7Message = "MSH|^~\\&|SendingApp|SendingFac|ReceivingApp|ReceivingFac|202307221200||ORU^R01|12345|P|2.5\r"
                + "PID|||123456||Doe^John||||||||||123 Main St^^Anytown^CA^12345||||||\r"
                + "OBR|1||1234|TEST^Test Order|||||||||||||||202307221200\r"
                + "OBX|1|NM|1234-5^Test Result 1||4.5|mg/dL|3.0-5.0|N|||F\r"
                + "OBX|2|NM|1234-6^Test Result 2||7.2|mg/dL|6.0-8.0|H|||F\r"
                + "OBX|3|NM|1234-7^Test Result 3||1.1|mg/dL|1.0-2.0|L|||F\r";

        try {
            // GenericParser를 사용하여 메시지 파싱
            Parser parser = new GenericParser();
            Message message = parser.parse(hl7Message);

            // 메시지의 세그먼트 목록 출력
            for (String segmentName : message.getNames()) {
                int rep = 0;
                Segment segment;
                try {
	                while ((segment = (Segment) message.get(segmentName, rep)) != null) {
	                    System.out.println("Segment Name: " + segmentName);
	                    for (int fieldIndex = 1; fieldIndex <= segment.numFields(); fieldIndex++) {
	                        Type[] fields = segment.getField(fieldIndex);
	                        for (Type field : fields) {
	                            String value = field.encode();
	                            System.out.println("  Field " + fieldIndex + ": " + value);
	                        }
	                    }
	                    rep++;
	                }
                } catch(Exception e) {}
            }
        } catch (HL7Exception e) {
            e.printStackTrace();
        }
    }
}
