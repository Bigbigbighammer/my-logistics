package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.HistoryLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HistoryLogMapper {

    @Select("select * from history_log order by change_time desc")
    List<HistoryLog> getHistoryLogs();

}
