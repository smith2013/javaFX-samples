package com.tetra.comm.base.mappers;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface JsonMapper {
    @Insert("INSERT INTO tetra.json_test (jsonb_data) VALUES (#{json}::jsonb)")
    void insertJson(@Param("json") String json);
}
