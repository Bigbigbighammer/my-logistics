package com.weirdfish.mylogistics.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface PerformanceMapper {


    Map<String, Object> calculateTeamPerformance(Map<String, Object> param);

    Map<String, Object> calculateDriverSummary(Map<String, Object> param);
}
