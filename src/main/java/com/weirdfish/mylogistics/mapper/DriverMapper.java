package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.Dispatcher;
import com.weirdfish.mylogistics.domain.po.Driver;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DriverMapper {

    @Select("SELECT id, name, phone, age, gender, license_level, team_id, password FROM driver WHERE phone = #{phone}")
    Driver getDriverByPhone(String phone);

    @Select("select id, name, phone, age, gender, license_level, team_id, password from driver where team_id = #{teamId}")
    List<Driver> getDriversByTeamId(int teamId);

    @Insert("INSERT INTO driver (name, phone, password, gender, team_id, age, license_level) values ('未知', #{phone}, #{password}, '男性', '1', '18', '未知')")
    void addDriver(String phone, String password);

    void updateDriver(Driver driver);

    @Delete("delete from driver where id = #{id}")
    void deleteDriver(int id);

    @Select("select * from driver where id = #{id}")
    Driver getDriverById(Integer id);
}
