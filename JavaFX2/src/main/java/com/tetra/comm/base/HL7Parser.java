package com.tetra.comm.base;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public interface HL7Parser {
	static Logger logger = LoggerFactory.getLogger(HL7Parser.class);
    static String parse(String hl7Message) {
    	List<List<String>> segments = Arrays.stream(hl7Message.split("\r"))
                .map(segment -> Arrays.asList(segment.split("\\|")))
                .collect(Collectors.toList());

        // 각 세그먼트를 출력
        segments.forEach(segment -> {
            logger.info("Segment Type: {} " ,segment.get(0));
            segment.forEach(field -> logger.info(field + " "));
           
        });
        return null;
    }
    void close() throws Exception;
}
