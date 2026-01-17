package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.TransportTeam;
import com.weirdfish.mylogistics.domain.vo.TransportTeamVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TransportTeamMapper {

    @Select("select transport_team.id, transport_team.name as name, distribution_center.name as centerName from transport_team join distribution_center on transport_team.center_id = distribution_center.id")
    List<TransportTeamVO> getTransportTeams();

    @Select("select * from transport_team where id = #{id}")
    TransportTeam getTransportTeamById(int id);

}
