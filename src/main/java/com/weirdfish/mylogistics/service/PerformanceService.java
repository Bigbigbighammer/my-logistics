package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.vo.DriverSummaryVO;
import com.weirdfish.mylogistics.domain.vo.TeamPerformanceVO;

public interface PerformanceService {
    TeamPerformanceVO getTeamPerformance(Integer teamId, Integer year, Integer month);

    DriverSummaryVO getDriverSummary(Integer driverId, Integer year, Integer month);
}
