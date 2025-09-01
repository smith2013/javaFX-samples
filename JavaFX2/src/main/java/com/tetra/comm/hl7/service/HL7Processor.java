package com.tetra.hl7.service;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

public class HL7Processor {
    private static final SqlSessionFactory sqlSessionFactory = MyBatisUtils.getSqlSessionFactory();

    public static void processMessage(String content) {
        try {
            HL7ResultMessage message = HL7Parser.parse(content);

            try (SqlSession session = sqlSessionFactory.openSession()) {
                HL7Mapper mapper = session.getMapper(HL7Mapper.class);
                mapper.insertMessage(message.getMsgType(), Timestamp.from(Instant.now()), message.getSegments());
                session.commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
