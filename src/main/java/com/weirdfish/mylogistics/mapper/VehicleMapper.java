package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.Vehicle;
import com.weirdfish.mylogistics.domain.vo.VehicleVO;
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

    List<VehicleVO> queryVehicleByDriverId(int driverId);

    @Delete("delete from vehicle where id = #{id}")
    void deleteVehicleById(int id);

    void updateVehicle(Vehicle vehicle);

    List<VehicleVO> queryVehicle(Integer teamId, String status);

    VehicleVO getVehicleById(Integer id);

    List<VehicleVO> getVehicleByDriverId(Integer driverId);

}
