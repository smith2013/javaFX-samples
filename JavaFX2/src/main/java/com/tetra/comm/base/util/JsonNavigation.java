package com.tetra.comm.base.util;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonNavigation {
    public static void main(String[] args) throws Exception {
        String jsonString = "{ \"Orders\" : [ ], \"MSH\" : { \"messageType\" : \"TSREQ\", \"messageTrigger\" : \"TSREQ\", \"receivingApplication\" : \"host\", \"sendingApplication\" : \"cobas 8000\", \"sendingFacility\" : null, \"dateTimeOfMessage\" : \"20101020091110\" }, \"QPD\" : { \"testCode\" : null, \"queryTag\" : \"TSREQ\", \"messageQueryName\" : \"15164\", \"queryID\" : \"321040\" }, \"RCP\" : { \"limitedNumberOfResults\" : \"1\", \"queryPriority\" : \"I\" } }";

        // JSON 문자열을 JsonNode로 파싱
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(jsonString);

        // MSH 세그먼트 탐색
        JsonNode mshNode = rootNode.path("MSH");
        String sendingApplication = mshNode.path("sendingApplication").asText();
        String messageType = mshNode.path("messageType").asText();

        // QPD 세그먼트 탐색
        JsonNode qpdNode = rootNode.path("QPD");
        String queryID = qpdNode.path("queryID").asText();

        // RCP 세그먼트 탐색
        JsonNode rcpNode = rootNode.path("RCP");
        String limitedNumberOfResults = rcpNode.path("limitedNumberOfResults").asText();

        // 탐색 결과 출력
        System.out.println("Sending Application: " + sendingApplication);
        System.out.println("Message Type: " + messageType);
        System.out.println("Query ID: " + queryID);
        System.out.println("Limited Number Of Results: " + limitedNumberOfResults);
    }
}
