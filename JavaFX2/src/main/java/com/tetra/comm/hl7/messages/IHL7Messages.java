package com.tetra.comm.hl7.messages;

public interface IHL7Messages {
	public static final String TSREQ = "MSH|^~\\&|c8k||host||20121020091052||TSREQ|15161||2.5||||ER||UNICODE UTF-8|\r\n"
			+ "QPD|TSREQ|15161|321070||50094|2||||S1|SC|R1|R|\r\n"
			+ "RCP|I|1|R"
			+ "";
	
	public static final String RESULT_REPORT = "MSH|^~\\&|LAB|1234|HIS|5678|202307201210||OUL^R22|123456|P|2.3.1\r\n"
			+ "PID|1||123456||DOE^JOHN\r\n"
			+ "SPM|1|||BLD\r\n"
			+ "OBR|1|||TEST^Complete Blood Count\r\n"
			+ "OBX|1|NM|WBC^White Blood Cells||5.4|10^9/L\r\n"
			+ "";
	public static final String EQUIP_STATUS = "MSH|^~\\&|LAB|1234|HIS|5678|202307201210||ESU^U01|123456|P|2.3.1\r\n"
			+ "EQU|1234|INSTR|STATUS";
	
	public static final String ACK_MESSAGE="MSH|^~\\&|LAB|1234|HIS|5678|202307201210||ACK|123456|P|2.3.1\r\n"
			+ "MSA|AA|123456\r\n"
			+ "";
	
	public static String RESULTMSG =  "MSH|^~\\&|cobas 8000||host||20140709092904||OUL^R22|220||2.5||||ER||UNICODE UTF-8|"+ "\r"
			+ "PID|1||||^||||"+ "\r"
			+ "SPM||8174ZZ||S1||not|||||P|||^^^^|||20140709092738||||||||||SC|"+ "\r"
			+ "SAC||||||||||50060|1|" + "\r"
			+ "OBR|1|||31726|"+ "\r"
			+ "TQ1|1||||||||R|"+ "\r"
			+ "OBX|3||31726||165|count|^TECH~^NORM~^CRIT~^USER||||F|||20140709092850|bmserv^SYSTEM||EFV|e801^1^MU1# e801#4#1^14|20140709092850|"+ "\r"
			+ "TCD|31726|1|"+ "\r"
			+ "NTE|1|I|66^Current range check error|I|"+ "\r"
			+ "OBX|7||17226||18|count|^TECH~^NORM~^CRIT~^USER||||F|||20140709092853|bmserv^SYSTEM||EFS|e801^1^MU1#e 801#4#1^14|20140709092853|"+ "\r"
			+ "TCD|17226|1|"+ "\r"
			+ "NTE|1|I|67^Sample hovering|I|"+ "\r"
			
			+ "\r" + "";
	
	public static String QUERY_ROUTINE_RACK = "MSH|^~\\&|cobas 8000||host||20101020091052||TSREQ|15161||2.5||||ER||UNICODE UTF-8| " + "\r"
			+ "QPD|TSREQ|15161|08242512012||50470|1||||S1|SC|R1|R| "+ "\r"
			+ "RCP|I|1|R|" + "\r"
			+  "";
	
	public static String ORER_MSG_ROUNTINE_RACK="MSH|^~\\&|host||cobas 8000||20090508135730||OML^O33|38749||2.5||||ER||UNICODE UTF-8 " + "\r"
			+ "PID|1|PatID3|||Lastname^Firstname||19881231|F "+ "\r"
			+ "SPM||321070||S1||not||||||||Comm1^Comm2^Comm3^Comm4^Comm5|||20101020122000||||||||||SC "+ "\r"
			+ "SAC||||||||||50094|2 "+ "\r"
			+ "TQ1|1||||||||R "+ "\r"
			+ "OBR|1|||990^|||||||A "+ "\r"
			+ "TQ1|1||||||||R "+ "\r"
			+ "OBR|2|||991^|||||||A "+ "\r"
			+ "TQ1|1||||||||R "+ "\r"
			+ "OBR|3|||8781^|||||||A "+ "\r"
			+ "TQ1|1||||||||R "+ "\r"
			+ "OBR|4|||8717^Inc|||||||A"  + "\r"
			+  "";
	
//	
//MSH|^~\&||610|||20170907181237||OML^O33|1||2.5|||NE|NE||UNICODE UTF-8
//	 PID|1|||||||
//	 SAC||||||||||50470|1
//	 TQ1|1||||||||
//	 OBR|1|||10081^|||||||A	 

	public static String QUERY_STAT_RACK=	"MSH|^~\\&|cobas 8000||host||20101020091110||TSREQ|15164||2.5||||ER||UNICODE UTF-8| "+ "\r"
			+ "QPD|TSREQ|15164|321040||40002|3||||S1|SC|R1|S|" + "\r"
			+ "RCP|I|1|R|"+ "\r"
			+  "";
	
	public static String ORER_MSG_STAT_RACK="MSH|^~\\&|host||cobas 8000||20101020123900||OML^O33|38749||2.5||||ER||UNICODE UTF-8 "+ "\r"
			+ "PID|1|PatID3|||Lastname^Firstname||19881231|F "+ "\r"
			+ "SPM||321040||S1||not||||||||Comm1^Comm2^Comm3^Comm4^Comm5|||20101020122000||||||||||SC"+ "\r"
			+ "SAC||||||||||4000232 "+ "\r"
			+ "TQ1|1||||||||S "+ "\r"
			+ "OBR|1|||990^|||||||A "+ "\r"
			+ "TQ1|1||||||||S "+ "\r"
			+ "OBR|2|||991^|||||||A "+ "\r"
			+ "TQ1|1||||||||S "+ "\r"
			+ "OBR|3|||8781^|||||||A"+ "\r"
			+ "TQ1|1||||||||S "+ "\r"
			+ "OBR|4|||8717^Inc|||||||A"+ "\r"
			+ "";
	public final String TEST_RESULT=" MSH|^~\\&|cobas 8000||host||20171020134406||OUL^R22|296587||2.5||||NE||UNICODE UTF-8|"+ "\r"  +
			"PID|1||||^||||"+ "\r" +
			"SPM||09292012282||S1||not|||||P|||^^^^|||20171019101255||||||||||SC|"+ "\r"+
			"SAC||||||||||50421|5|"+ "\r" +
			"OBR|1|||10003|"+ "\r"  +
			"TQ1|1||||||||R|"+ "\r"  +
			"OBX|1||10003||3.21|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20171019145151|bmserv^SYSTEM||27|e801^1^MU1#e801#2#1^6|20171019151023|"+ "\r"  +
			"TCD|10003|1|"+ "\r"  +
			"SID|10003^^1310003^ASY^4^0|244929|5257|"+ "\r"  +
			"NTE|1|I|0|I|"+ "\r"  +
			"OBR|2|||10019|" + "\r"  +
			"TQ1|1||||||||R|"+ "\r"  +
			"OBX|1||10019||6.69|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20171019145203|bmserv^SYSTEM||30|e801^2^MU1#e801#2#2^7|20171019151035|"+ "\r"  +
			"TCD|10019|1|"+ "\r"  +
			"SID|10019^^1310019^ASY^7^0|258852|2892|"+ "\r"  + 
			"NTE|1|I|0|I|"+ "\r"  +
			"OBR|3|||10121|"+ "\r"  +
			"TQ1|1||||||||R|"+ "\r"  +
			"OBX|1||10121||2.55|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20171019145215|bmserv^SYSTEM||28|e801^1^MU1#e801#2#1^6|20171019151047|"+ "\r"  + 
			"TCD|10121|1|"+ "\r"  +
			"SID|10121^^1310121^ASY^5^0|164969|2196|"  + "\r" +
			"NTE|1|I|3^test|I|" + "\r";
		
	public final String hl7Message2 = 
		    "MSH|^~\\&|cobas 8000||host||20170907185708||OUL^R22|262301||2.5||||NE||UNICODE UTF-8|\r" +
		    "PID|1||||^||||\r" +
		    "SPM||3181||S1||not|||||P|||^^^^|||20170801115507|||||||||||\r" +
		    "SAC||||||||||50060|1|\r" +
		    "OBR|1|||10001|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10001||0.0175|쨉IU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113555|bmserv^SYSTEM||6|e801^2^MU1#e801#1#2^4|20170801115428|\r" +
		    "TCD|10001|1|\r" +
		    "SID|10001^^1310001^ASY^7^0|226387|6927|\r" +
		    "NTE|1|I|0|I|\r" +
		    "OBR|2|||10002|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10002||1.50|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120156|bmserv^SYSTEM||27|e801^2^MU1#e801#2#2^7|20170801122040|\r" +
		    "TCD|10002|1|\r" +
		    "SID|10002^^1310002^ASY^6^0|164961|1031|\r" +
		    "NTE|1|I|27^Technical limit over (lower)|I|\r" +
		    "OBR|3|||10003|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10003||0.300|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120220|bmserv^SYSTEM||73|e801^1^MU1#e801#2#1^6|20170801122052|\r" +
		    "TCD|10003|1|\r" +
		    "SID|10003^^1310003^ASY^17^0|244929|489|\r" +
		    "NTE|1|I|27^Technical limit over (lower)|I|\r" +
		    "OBR|4|||10011|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10011||       |ng/mL|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133206|\r" +
		    "TCD|10011|1|\r" +
		    "NTE|1|I|3^Sample short|I|\r" +
		    "OBR|5|||10018|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10018||0.600|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120144|bmserv^SYSTEM||52|e801^2^MU1#e801#2#2^7|20170801122016|\r" +
		    "TCD|10018|1|\r" +
		    "SID|10018^^1310018^ASY^19^0|256236|1306|\r" +
		    "NTE|1|I|27^Technical limit over (lower)|I|\r" +
		    "OBR|6|||10019|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10019||2.00|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120232|bmserv^SYSTEM||47|e801^2^MU1#e801#2#2^7|20170801122104|\r" +
		    "TCD|10019|1|\r" +
		    "SID|10019^^1310019^ASY^9^0|258852|834|\r" +
		    "NTE|1|I|27^Technical limit over (lower)|I|\r" +
		    "OBR|7|||10020|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10020||0.111|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120244|bmserv^SYSTEM||29|e801^1^MU1#e801#2#1^6|20170801122116|\r" +
		    "TCD|10020|1|\r" +
		    "SID|10020^^1310020^ASY^8^0|147004|1246|\r" +
		    "NTE|1|I|0|I|\r" +
		    "OBR|8|||10026|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10026||0.800|IU/L|^TECH~^NORM~^CRIT~^USER||||F|||20170801113619|bmserv^SYSTEM||109|e801^1^MU1#e801#1#1^3|20170801120328|\r" +
		    "TCD|10026|1|\r" +
		    "SID|10026^^1310026^ASY^4^0|163369|891|\r" +
		    "NTE|1|I|27^Technical limit over (lower)|I|\r" +
		    "OBR|9|||10027|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10027||2.71|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120256|bmserv^SYSTEM||35|e801^2^MU1#e801#2#2^7|20170801122128|\r" +
		    "TCD|10027|1|\r" +
		    "SID|10027^^1310027^ASY^15^0|147337|533|\r" +
		    "NTE|1|I|0|I|\r" +
		    "OBR|10|||10030|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10030||0.829|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120320|bmserv^SYSTEM||43|e801^2^MU1#e801#2#2^7|20170801122152|\r" +
		    "TCD|10030|1|\r" +
		    "SID|10030^^1310030^ASY^1^0|169077|1626|\r" +
		    "NTE|1|I|0|I|\r" +
		    "OBR|11|||10032|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10032||59.6|ng/dL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113607|bmserv^SYSTEM||65|e801^1^MU1#e801#1#1^3|20170801115440|\r" +
		    "TCD|10032|1|\r" +
		    "SID|10032^^1310032^ASY^12^0|154469|700|\r" +
		    "NTE|1|I|0|I|\r" +
		    "OBR|12|||10035|\r" +
		    "TQ1|1||||||||R|\r" +
		    "OBX|1||10035||0.0112|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120344|bmserv^SYSTEM||45|e801^2^MU1#e801#2#2^7|20170801122216|\r" +
		    "TCD|10035|1|\r" +
		    "SID|10035^^1310035^ASY^5^0|168510|1963|\r" +
		    "NTE|1|I|0|I|\r";

	
//	public final String TEST_RESULT2 ="?MSH|^~\&|cobas 8000||host||20170907185708||OUL^R22|262301||2.5||||NE||UNICODE UTF-8|
//	 PID|1||||^||||
//	 SPM||3181||S1||not|||||P|||^^^^|||20170801115507|||||||||||
//	 SAC||||||||||50060|1|
//	 OBR|1|||10001|
//	 TQ1|1||||||||R|
//	 OBX|1||10001||0.0175|쨉IU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113555|bmserv^SYSTEM||6|e801^2^MU1#e801#1#2^4|20170801115428|
//	 TCD|10001|1|
//	 SID|10001^^1310001^ASY^7^0|226387|6927|
//	 NTE|1|I|0|I|
//	 OBR|2|||10002|
//	 TQ1|1||||||||R|
//	 OBX|1||10002||1.50|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120156|bmserv^SYSTEM||27|e801^2^MU1#e801#2#2^7|20170801122040|
//	 TCD|10002|1|
//	 SID|10002^^1310002^ASY^6^0|164961|1031|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|3|||10003|
//	 TQ1|1||||||||R|
//	 OBX|1||10003||0.300|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120220|bmserv^SYSTEM||73|e801^1^MU1#e801#2#1^6|20170801122052|
//	 TCD|10003|1|
//	 SID|10003^^1310003^ASY^17^0|244929|489|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|4|||10011|
//	 TQ1|1||||||||R|
//	 OBX|1||10011||       |ng/mL|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133206|
//	 TCD|10011|1|
//	 NTE|1|I|3^Sample short|I|
//	 OBR|5|||10018|
//	 TQ1|1||||||||R|
//	 OBX|1||10018||0.600|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120144|bmserv^SYSTEM||52|e801^2^MU1#e801#2#2^7|20170801122016|
//	 TCD|10018|1|
//	 SID|10018^^1310018^ASY^19^0|256236|1306|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|6|||10019|
//	 TQ1|1||||||||R|
//	 OBX|1||10019||2.00|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120232|bmserv^SYSTEM||47|e801^2^MU1#e801#2#2^7|20170801122104|
//	 TCD|10019|1|
//	 SID|10019^^1310019^ASY^9^0|258852|834|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|7|||10020|
//	 TQ1|1||||||||R|
//	 OBX|1||10020||0.111|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120244|bmserv^SYSTEM||29|e801^1^MU1#e801#2#1^6|20170801122116|
//	 TCD|10020|1|
//	 SID|10020^^1310020^ASY^8^0|147004|1246|
//	 NTE|1|I|0|I|
//	 OBR|8|||10026|
//	 TQ1|1||||||||R|
//	 OBX|1||10026||0.800|IU/L|^TECH~^NORM~^CRIT~^USER||||F|||20170801113619|bmserv^SYSTEM||109|e801^1^MU1#e801#1#1^3|20170801120328|
//	 TCD|10026|1|
//	 SID|10026^^1310026^ASY^4^0|163369|891|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|9|||10027|
//	 TQ1|1||||||||R|
//	 OBX|1||10027||2.71|U/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120256|bmserv^SYSTEM||35|e801^2^MU1#e801#2#2^7|20170801122128|
//	 TCD|10027|1|
//	 SID|10027^^1310027^ASY^15^0|147337|533|
//	 NTE|1|I|0|I|
//	 OBR|10|||10030|
//	 TQ1|1||||||||R|
//	 OBX|1||10030||0.829|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120320|bmserv^SYSTEM||43|e801^2^MU1#e801#2#2^7|20170801122152|
//	 TCD|10030|1|
//	 SID|10030^^1310030^ASY^1^0|169077|1626|
//	 NTE|1|I|0|I|
//	 OBR|11|||10032|
//	 TQ1|1||||||||R|
//	 OBX|1||10032||59.6|ng/dL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113607|bmserv^SYSTEM||65|e801^1^MU1#e801#1#1^3|20170801115440|
//	 TCD|10032|1|
//	 SID|10032^^1310032^ASY^12^0|154469|700|
//	 NTE|1|I|0|I|
//	 OBR|12|||10035|
//	 TQ1|1||||||||R|
//	 OBX|1||10035||0.0112|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120344|bmserv^SYSTEM||45|e801^2^MU1#e801#2#2^7|20170801122216|
//	 TCD|10035|1|
//	 SID|10035^^1310035^ASY^5^0|168510|1963|
//	 NTE|1|I|0|I|
//	 OBR|13|||10038|
//	 TQ1|1||||||||R|
//	 OBX|1||10038||       |pg/mL|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133205|
//	 TCD|10038|1|
//	 NTE|1|I|3^Sample short|I|
//	 OBR|14|||10041|
//	 TQ1|1||||||||R|
//	 OBX|1||10041||0.300|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113643|bmserv^SYSTEM||7|e801^2^MU1#e801#1#2^4|20170801115516|
//	 TCD|10041|1|
//	 SID|10041^^1010041^ASY^21^0|164856|1297|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|15|||10042|
//	 TQ1|1||||||||R|
//	 OBX|1||10042||0.0544|쨉g/dL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113631|bmserv^SYSTEM||75|e801^1^MU1#e801#1#1^3|20170801115504|
//	 TCD|10042|1|
//	 SID|10042^^1310042^ASY^11^0|161307|2020|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|16|||10044|
//	 TQ1|1||||||||R|
//	 OBX|1||10044||9.69|pg/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113707|bmserv^SYSTEM||20|e801^2^MU1#e801#1#2^4|20170801115540|
//	 TCD|10044|1|
//	 SID|10044^^1310044^ASY^18^0|227854|413|
//	 NTE|1|I|0|I|
//	 OBR|17|||10045|
//	 TQ1|1||||||||R|
//	 OBX|1||10045||0.0500|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113655|bmserv^SYSTEM||105|e801^1^MU1#e801#1#1^3|20170801115528|
//	 TCD|10045|1|
//	 SID|10045^^1310045^ASY^17^0|217287|1597|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|18|||10046|
//	 TQ1|1||||||||R|
//	 OBX|1||10046||       |pg/mL|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133205|
//	 TCD|10046|1|
//	 NTE|1|I|3^Sample short|I|
//	 OBR|19|||10056|
//	 TQ1|1||||||||R|
//	 OBX|1||10056||       |ng/mL|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133205|
//	 TCD|10056|1|
//	 NTE|1|I|3^Sample short|I|
//	 OBR|20|||10057|
//	 TQ1|1||||||||R|
//	 OBX|1||10057||0.462|IU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113731|bmserv^SYSTEM||18|e801^2^MU1#e801#1#2^4|20170801115604|
//	 TCD|10057|1|
//	 SID|10057^^1010057^ASY^19^0|173046|675|
//	 NTE|1|I|0|I|
//	 OBR|21|||10059|
//	 TQ1|1||||||||R|
//	 OBX|1||10059||0.400|쨉U/mL|^TECH~^NORM~^CRIT~^USER||||C|||20170801123632|bmserv^SYSTEM||49|e801^2^MU1#e801#2#2^7|20170801125504|
//	 TCD|10059|1|
//	 SID|10059^^1010059^ASY^7^0|161306|1202|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|22|||10060|
//	 TQ1|1||||||||R|
//	 OBX|1||10060||       |ng/mL|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133205|
//	 TCD|10060|1|
//	 NTE|1|I|3^Sample short|I|
//	 OBR|23|||10061|
//	 TQ1|1||||||||R|
//	 OBX|1||10061||29.5|pg/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120308|bmserv^SYSTEM||87|e801^1^MU1#e801#2#1^6|20170801122140|
//	 TCD|10061|1|
//	 SID|10061^^1310061^ASY^18^0|220435|2310|
//	 NTE|1|I|0|I|
//	 OBR|24|||10062|
//	 TQ1|1||||||||R|
//	 OBX|1||10062||0.850|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801120332|bmserv^SYSTEM||33|e801^1^MU1#e801#2#1^6|20170801122204|
//	 TCD|10062|1|
//	 SID|10062^^1010062^ASY^13^0|181844|428|
//	 NTE|1|I|0|I|
//	 OBR|25|||10065|
//	 TQ1|1||||||||R|
//	 OBX|1||10065||10.0|IU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113719|bmserv^SYSTEM||162|e801^1^MU1#e801#1#1^3|20170801115552|
//	 TCD|10065|1|
//	 SID|10065^^1310065^ASY^10^0|230148|1326|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|26|||10066|
//	 TQ1|1||||||||R|
//	 OBX|1||10066||9.00|IU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113755|bmserv^SYSTEM||161|e801^2^MU1#e801#1#2^4|20170801115628|
//	 TCD|10066|1|
//	 SID|10066^^1310066^ASY^6^0|170636|1146|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|27|||10068|
//	 TQ1|1||||||||R|
//	 OBX|1||10068||       |쨉g/dL|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133205|
//	 TCD|10068|1|
//	 NTE|1|I|3^Sample short|I|
//	 OBR|28|||10071|
//	 TQ1|1||||||||R|
//	 OBX|1||10071||       |nmol/L|^TECH~^NORM~^CRIT~^USER||||F||||bmserv^SYSTEM||0|c8000^0^MU1#c8000#0#0^1|20170810133205|
//	 TCD|10071|1|
//	 NTE|1|I|3^Sample short|I|
//	 OBR|29|||10072|
//	 TQ1|1||||||||R|
//	 OBX|1||10072||0.200|mIU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113819|bmserv^SYSTEM||14|e801^2^MU1#e801#1#2^4|20170801115652|
//	 TCD|10072|1|
//	 SID|10072^^1310072^ASY^15^0|156547|963|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|30|||10073|
//	 TQ1|1||||||||R|
//	 OBX|1||10073||0.661|ng/mL|^TECH~^NORM~^CRIT~^USER||||C|||20170801123656|bmserv^SYSTEM||44|e801^2^MU1#e801#2#2^7|20170801125528|
//	 TCD|10073|1|
//	 SID|10073^^1310073^ASY^3^0|164847|814|
//	 NTE|1|I|0|I|
//	 OBR|31|||10075|
//	 TQ1|1||||||||R|
//	 OBX|1||10075||4.90|pg/mL|^TECH~^NORM~^CRIT~^USER||||C|||20170801123720|bmserv^SYSTEM||56|e801^2^MU1#e801#2#2^7|20170801125552|
//	 TCD|10075|1|
//	 SID|10075^^1010075^ASY^2^0|174024|1323|
//	 NTE|1|I|0|I|
//	 OBR|32|||10077|
//	 TQ1|1||||||||R|
//	 OBX|1||10077||0.0400|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113843|bmserv^SYSTEM||8|e801^2^MU1#e801#1#2^4|20170801115716|
//	 TCD|10077|1|
//	 SID|10077^^1310077^ASY^9^0|175170|639|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|33|||10081|
//	 TQ1|1||||||||R|
//	 OBX|1||10081||0.0266|ng/mL|^TECH~^NORM~^CRIT~^USER||||C|||20170801123620|bmserv^SYSTEM||46|e801^1^MU1#e801#2#1^6|20170801125452|
//	 TCD|10081|1|
//	 SID|10081^^1010081^ASY^11^0|174022|877|
//	 NTE|1|I|0|I|
//	 OBR|34|||10082|
//	 TQ1|1||||||||R|
//	 OBX|1||10082||1.76|pmol/L|^TECH~^NORM~^CRIT~^USER||||F|||20170801113907|bmserv^SYSTEM||13|e801^2^MU1#e801#1#2^4|20170801115740|
//	 TCD|10082|1|
//	 SID|10082^^1310082^ASY^14^0|226810|1446|
//	 NTE|1|I|0|I|
//	 OBR|35|||10083|
//	 TQ1|1||||||||R|
//	 OBX|1||10083||0.199|ng/dL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113743|bmserv^SYSTEM||12|e801^1^MU1#e801#1#1^3|20170801115616|
//	 TCD|10083|1|
//	 SID|10083^^1310083^ASY^13^0|225159|1308|
//	 NTE|1|I|0|I|
//	 OBR|36|||10092|
//	 TQ1|1||||||||R|
//	 OBX|1||10092||0.0634|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113931|bmserv^SYSTEM||41|e801^2^MU1#e801#1#2^4|20170801115804|
//	 TCD|10092|1|
//	 SID|10092^^1310092^ASY^8^0|204084|633|
//	 NTE|1|I|0|I|
//	 OBR|37|||10095|
//	 TQ1|1||||||||R|
//	 OBX|1||10095||5.33|IU/L|^TECH~^NORM~^CRIT~^USER||||C|||20170801123644|bmserv^SYSTEM||32|e801^1^MU1#e801#2#1^6|20170801125516|
//	 TCD|10095|1|
//	 SID|10095^^1310095^ASY^12^0|220055|718|
//	 NTE|1|I|0|I|
//	 OBR|38|||10100|
//	 TQ1|1||||||||R|
//	 OBX|1||10100||5.00|pg/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113955|bmserv^SYSTEM||19|e801^2^MU1#e801#1#2^4|20170801115828|
//	 TCD|10100|1|
//	 SID|10100^^1310100^ASY^1^0|217308|1758|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|39|||10102|
//	 TQ1|1||||||||R|
//	 OBX|1||10102||15.0|pmol/L|^TECH~^NORM~^CRIT~^USER||||C|||20170801123708|bmserv^SYSTEM||31|e801^1^MU1#e801#2#1^6|20170801125540|
//	 TCD|10102|1|
//	 SID|10102^^1010102^ASY^16^0|181580|479|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|40|||10111|
//	 TQ1|1||||||||R|
//	 OBX|1||10111||0.0940|ng/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113807|bmserv^SYSTEM||10|e801^1^MU1#e801#1#1^3|20170801115640|
//	 TCD|10111|1|
//	 SID|10111^^1310111^ASY^20^0|172258|2209|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|41|||10113|
//	 TQ1|1||||||||R|
//	 OBX|1||10113||0.300|mIU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801113831|bmserv^SYSTEM||21|e801^1^MU1#e801#1#1^3|20170801115704|
//	 TCD|10113|1|
//	 SID|10113^^1310113^ASY^3^0|157863|2417|
//	 NTE|1|I|27^Technical limit over (lower)|I|
//	 OBR|42|||10114|
//	 TQ1|1||||||||R|
//	 OBX|1||10114||0.324|mIU/mL|^TECH~^NORM~^CRIT~^USER||||F|||20170801114019|bmserv^SYSTEM||3|e801^2^MU1#e801#1#2^4|20170801115852|
//	 TCD|10114|1|
//	 SID|10114^^1310114^ASY^22^0|147070|1487|
//	 NTE|1|I|0|I|
//	 OBR|43|||10120|
//	 TQ1|1||||||||R|
//	 OBX|1||10120||0.525|쨉g/dL|^TECH~^NORM~^CRIT~^USER||||F|||...

}

