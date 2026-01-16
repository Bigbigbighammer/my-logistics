package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.TransportTeam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TransportTeamMapper {

    @Select("select * from transport_team")
    List<TransportTeam> getTransportTeams();

    @Select("select * from transport_team where id = #{id}")
    TransportTeam getTransportTeamById(int id);

}
