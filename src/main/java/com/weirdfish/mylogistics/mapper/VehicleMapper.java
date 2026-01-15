package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.Vehicle;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface VehicleMapper {

    @Insert("insert into vehicle (license_plate, team_id, max_load, max_volume) " +
            "VALUES (#{licensePlate}, #{teamId}, #{maxLoad}, #{maxVolume})")
    void insertVehicle(Vehicle vehicle);

    @Select("select id, license_plate, team_id, max_load, cur_load, max_volume, cur_volume, status, total_orders " +
            "from vehicle where id = #{id}")
    Vehicle queryVehicleById(int id);

    @Select("select id, license_plate, team_id, max_load, cur_load, max_volume, cur_volume, status, total_orders " +
            "from vehicle where team_id = #{teamId}")
    List<Vehicle> queryVehicleByTeamId(int teamId);

    @Delete("delete from vehicle where id = #{id}")
    void deleteVehicleById(int id);

    void updateVehicle(Vehicle vehicle);

}
