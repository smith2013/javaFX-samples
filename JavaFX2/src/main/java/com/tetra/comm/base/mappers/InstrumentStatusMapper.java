package com.tetra.comm.base.mappers;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface InstrumentStatusMapper {

    @Update("UPDATE tetra.instrumentstatus SET status = #{status}, workcycle = #{action} WHERE company = #{company} AND devcode = #{devcode}")
    void setDevStatus(@Param("company") String company, 
            @Param("devcode") String devcode, 
            @Param("status") boolean status, 
            @Param("action") String action);

	
}
