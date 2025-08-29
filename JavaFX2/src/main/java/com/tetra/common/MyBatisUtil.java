package com.tetra.common;

import org.apache.ibatis.datasource.pooled.PooledDataSource;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.pool.HikariPool;

import java.io.Reader;

public class MyBatisUtil {
    private static SqlSessionFactory sqlSessionFactory;
    private static Logger logger = LoggerFactory.getLogger(MyBatisUtil.class);

    static {
        try {
            Reader reader = Resources.getResourceAsReader("mybatis-config.xml");

            // Environment 재설정 (HikariCP DataSource 사용)
            Environment environment = new Environment(
                    "development",
                    new JdbcTransactionFactory(),
                    DataSourceFactory.getDataSource()
            );

            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
            sqlSessionFactory.getConfiguration().setEnvironment(environment);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
    
    public static SqlSession getSqlSession() {
    		return sqlSessionFactory.openSession();
    }

    public static void closeSqlSession(SqlSession session) {
        if (session != null) {
            session.close();
        }
    }
    
    public static void monitoring() {
    	HikariDataSource pooledDataSource =  (HikariDataSource) sqlSessionFactory
    		    .getConfiguration().getEnvironment().getDataSource();

    		logger.info("Active connections: " + pooledDataSource.getHikariPoolMXBean().getActiveConnections());
    		logger.info("Idle connections: " + pooledDataSource.getHikariPoolMXBean().getIdleConnections());
    		logger.info("Max pool size: " + pooledDataSource.getMaximumPoolSize());
    }
}
