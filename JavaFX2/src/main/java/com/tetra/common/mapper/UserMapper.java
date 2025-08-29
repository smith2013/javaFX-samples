package com.tetra.common.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import com.tetra.common.model.User;



@Mapper // MyBatis 3.4.0부터 어노테이션으로 Mapper 인식 가능 (XML 없이도 가능하지만 예제에서는 XML 사용)
public interface UserMapper {

 @Select("SELECT id, name, age FROM users")
 List<User> findAllUsers();

 @Select("SELECT id, name, age FROM users WHERE id = #{id}")
 User findUserById(int id);

 @Insert("INSERT INTO users (name, age) VALUES (#{name}, #{age})")
 @Options(useGeneratedKeys = true, keyProperty = "id") // PostgreSQL의 SERIAL/BIGSERIAL ID 자동 생성 매핑
 void insertUser(User user);

 // 다른 CRUD 메서드를 추가할 수 있습니다.
}