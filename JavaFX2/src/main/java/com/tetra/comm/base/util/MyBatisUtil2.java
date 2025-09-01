package com.tetra.comm.base.util;

import org.apache.ibatis.datasource.pooled.PooledDataSource;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;

import com.tetra.base.mappers.DeviceStatusMapper;

public class MyBatisUtil2 {

    private static SqlSessionFactory sqlSessionFactory;

    static {
        try {
            // Configure data source
            PooledDataSource dataSource = new PooledDataSource();
            dataSource.setDriver("org.postgresql.Driver");
            dataSource.setUrl("jdbc:postgresql://localhost:5432/your_database");
            dataSource.setUsername("your_username");
            dataSource.setPassword("your_password");

            // Configure MyBatis
            Configuration configuration = new Configuration();
  
            configuration.addMapper(DeviceStatusMapper.class);
            
            // Build session factory
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(configuration);
            sqlSessionFactory.getConfiguration().setEnvironment(
                new org.apache.ibatis.mapping.Environment(
                    "development",
                    new JdbcTransactionFactory(),
                    dataSource
                )
            );
        } catch (Exception e) {
            throw new RuntimeException("Error initializing MyBatis", e);
        }
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }

    public static SqlSession openSession() {
        return sqlSessionFactory.openSession();
    }
}
