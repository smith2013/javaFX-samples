package com.tetra.common;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import javax.sql.DataSource;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DataSourceFactory {
    private static HikariDataSource dataSource;
    private static final Logger logger = LoggerFactory.getLogger(DataSourceFactory.class);

    static {
    	
    		Properties dbProps = loadDatabaseProperties();

		HikariConfig config = new HikariConfig();
		config.setJdbcUrl(dbProps.getProperty("jdbc.url"));
		config.setUsername(dbProps.getProperty("jdbc.username"));
		config.setPassword(dbProps.getProperty("jdbc.password"));
		config.setDriverClassName(dbProps.getProperty("jdbc.driver"));

        config.setMaximumPoolSize(Integer.valueOf(dbProps.getProperty("maximum-pool-size")));
        config.setMinimumIdle(Integer.valueOf(dbProps.getProperty("minimum-idle")));
        config.setIdleTimeout(Integer.valueOf(dbProps.getProperty("idle-timeout")));
        config.setConnectionTimeout(Integer.valueOf(dbProps.getProperty("connection-timeout")));

        dataSource = new HikariDataSource(config);
    }
    
 // DB 프로퍼티 로드 (private 유틸리티 메서드)
 	private static Properties loadDatabaseProperties() {
 		// ... (기존과 동일)
 		Properties dbProps = new Properties();
 		try (InputStream input = DataSourceFactory.class.getClassLoader().getResourceAsStream("db.properties")) {
 			if (input == null) {
 				logger.error("Sorry, unable to find db.properties in classpath.");
 				throw new RuntimeException("db.properties not found.");
 			}
 			dbProps.load(input);
 			logger.info("db.properties loaded successfully from classpath.");
 		} catch (IOException ex) {
 			logger.error("Error loading db.properties: {}", ex.getMessage(), ex);
 			throw new RuntimeException("Failed to load db.properties.", ex);
 		}
 		return dbProps;
 	}


    public static DataSource getDataSource() {
        return dataSource;
    }
}
