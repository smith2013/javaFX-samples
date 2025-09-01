package com.tetra.base;

public class TetraHL7Parser implements HL7Parser {

    private final String device;

    public TetraHL7Parser(String device) {
        this.device = device;
        // Additional initialization if needed
    }

   
    @Override
    public void close() {
        // Implement any cleanup logic if necessary
    }
    
    public static void main(String [] args) {
    	
    	String hl7Message = "MSH|^~\\&|SendingApp|SendingFac|ReceivingApp|ReceivingFac|202307221200||ORU^R01|12345|P|2.3\r"
                + "PID|||123456||Doe^John||||||||||123 Main St^^Anytown^CA^12345||||||\r"
                + "OBR|1||1234|TEST^Test Order|||||||||||||||202307221200\r"
                + "OBX|1|NM|1234-5^Test Result||4.5|mg/dL|3.0-5.0|N|||F\r";
    	HL7Parser.parse(hl7Message);
    }
    

}
