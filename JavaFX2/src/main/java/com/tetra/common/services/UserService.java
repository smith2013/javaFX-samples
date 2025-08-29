package com.tetra.common.services;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.tetra.common.mapper.UserMapper;
import com.tetra.common.model.User;
import com.tetra.common.MyBatisUtil;

public class UserService {

    // 모든 사용자 조회
    public List<User> getAllUsers() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.findAllUsers();
        }
    }

    // ID로 사용자 조회
    public User getUserById(int id) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.findUserById(id);
        }
    }

    // 사용자 추가
    public void addUser(User user) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.insertUser(user);
            session.commit(); // 트랜잭션 커밋
        } catch (Exception e) {
            if (session != null) {
                session.rollback(); // 오류 발생 시 롤백
            }
            throw e;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    // try-with-resources를 사용한 간단한 버전
    public void addUserSimple(User user) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.insertUser(user);
            session.commit();
        }
    }
}