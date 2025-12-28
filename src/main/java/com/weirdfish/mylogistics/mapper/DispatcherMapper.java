package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.Dispatcher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface DispatcherMapper {

    @Select("SELECT * FROM dispatcher WHERE phone = #{phone}")
    Dispatcher getDispatcherByPhone(String phone);
}
