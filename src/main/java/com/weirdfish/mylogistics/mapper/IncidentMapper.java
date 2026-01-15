package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.Incident;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface IncidentMapper {

    @Insert("insert into incident (type, order_id, vehicle_id, driver_id, handler_id, occur_time, description, handle_status, penalty_amount, handle_time)" +
            "values (#{type}, #{orderId}, #{vehicleId}, #{driverId}, #{handlerId}, #{occurTime}, #{description}, #{handleStatus}, #{penaltyAmount}, #{handleTime})")
    void insertIncident(Incident incident);

    @Select("select id, type, order_id, vehicle_id, driver_id, handler_id, occur_time, description, handle_status, penalty_amount, handle_time from incident where id = #{id}")
    Incident getIncidentById(long id);

    @Select("select id, type, order_id, vehicle_id, driver_id, handler_id, occur_time, description, handle_status, penalty_amount, handle_time from incident where order_id = #{orderId}")
    Incident getIncidentByOrderId(long orderId);

    @Select("select id, type, order_id, vehicle_id, driver_id, handler_id, occur_time, description, handle_status, penalty_amount, handle_time from incident where vehicle_id = #{vehicleId}")
    Incident getIncidentByVehicleId(int vehicleId);

    @Select("select id, type, order_id, vehicle_id, driver_id, handler_id, occur_time, description, handle_status, penalty_amount, handle_time from incident where driver_id = #{driverId}")
    Incident getIncidentByDriverId(int driverId);

    @Select("select id, type, order_id, vehicle_id, driver_id, handler_id, occur_time, description, handle_status, penalty_amount, handle_time from incident where handler_id = #{handler_id}")
    Incident getIncidentByHandlerId(int handlerId);

    void updateIncident(Incident incident);

    @Delete("delete from incident where id = #{id}")
    void deleteIncident(long id);

}
