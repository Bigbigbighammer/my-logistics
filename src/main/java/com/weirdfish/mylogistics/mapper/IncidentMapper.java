package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.Incident;
import com.weirdfish.mylogistics.domain.vo.IncidentVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface IncidentMapper {

    @Insert("insert into incident (type, order_id, vehicle_id, driver_id, handler_id, occur_time, description, handle_status, penalty_amount, handle_time)" +
            "values (#{type}, #{orderId}, #{vehicleId}, #{driverId}, #{handlerId}, #{occurTime}, #{description}, #{handleStatus}, #{penaltyAmount}, #{handleTime})")
    void insertIncident(Incident incident);

    IncidentVO getIncidentById(Long id);

    void updateIncident(Incident incident);

    @Delete("delete from incident where id = #{id}")
    void deleteIncident(long id);

    List<IncidentVO> getIncidentList(Long orderId, Integer vehicleId, Integer teamId, Integer driverId, Integer handlerId, String handleStatus, LocalDateTime beginTime, LocalDateTime endTime);
}
