package com.tetra.comm.base.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class MyBatisUtils {
	private static SqlSessionFactory sqlSessionFactory;

    static {
        try {
//            // MyBatis 설정 파일 로드
//        	Path configFilePath = Paths.get("src/main/resources/mybatis-config.xml");
//            try (BufferedReader reader = Files.newBufferedReader(configFilePath)) {
//                sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
//            }

       
            try (Reader reader = Resources.getResourceAsReader("mybatis-config.xml")) {
                sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
            }

            // 데이터베이스 속성 로드
            Properties properties = new Properties();
            try (Reader propertiesReader = Resources.getResourceAsReader("database.properties")) {
                properties.load(propertiesReader);
            }
//            // 데이터베이스 속성 로드
//            Properties properties = new Properties();
//            Path propertiesFilePath = Paths.get("src/main/resources/database.properties");
//            try (BufferedReader propertiesReader = Files.newBufferedReader(propertiesFilePath)) {
//                properties.load(propertiesReader);
//            }
//           
//
//            // 암호화된 비밀번호 복호화
//            String encryptedPassword = properties.getProperty("password");
//            String decryptedPassword = EncryptionUtil.decrypt(encryptedPassword);
//            properties.setProperty("password", decryptedPassword);

            // SQLSessionFactory에 properties 설정
            sqlSessionFactory.getConfiguration().getEnvironment().getDataSource().setLoginTimeout(30);
//            sqlSessionFactory.getConfiguration().addMappers("com.tetra.hl7.mappers.JsonMapper");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
    
    public static SqlSession openSession() {
        return sqlSessionFactory.openSession();
    }
    
}
