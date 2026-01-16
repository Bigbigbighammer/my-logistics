package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.Dispatcher;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface DispatcherMapper {

    @Select("SELECT * FROM dispatcher WHERE phone = #{phone}")
    Dispatcher getDispatcherByPhone(String phone);

    @Select("select id, name, phone, age, gender, team_id, password from dispatcher where team_id = #{teamId}")
    List<Dispatcher> getDispatcherByTeamId(int teamId);

    @Select("select id, name, phone, age, gender, team_id, password from dispatcher where id = #{id}")
    Dispatcher getDispatcherById(int id);

    @Insert("INSERT INTO dispatcher (name, phone, password, gender, team_id, age) values ('未知', #{phone}, #{password}, '男性', '1', '18')")
    void addDispatcher(String phone, String password);

    void updateDispatcher(Dispatcher dispatcher);
}
