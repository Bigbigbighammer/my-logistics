package com.weirdfish.mylogistics.service.impl;

import com.weirdfish.mylogistics.domain.vo.DriverSummaryVO;
import com.weirdfish.mylogistics.domain.vo.TeamPerformanceVO;
import com.weirdfish.mylogistics.mapper.PerformanceMapper;
import com.weirdfish.mylogistics.service.PerformanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PerformanceServiceImpl implements PerformanceService {

    private final PerformanceMapper performanceMapper;

    @Override
    public TeamPerformanceVO getTeamPerformance(Integer teamId, Integer year, Integer month) {
        Map<String, Object> param = new HashMap<>();
        param.put("teamId", teamId);
        param.put("year", year);
        param.put("month", month);
        Map<String, Object> result = performanceMapper.calculateTeamPerformance(param);
        TeamPerformanceVO teamPerformanceVO = new TeamPerformanceVO();
        teamPerformanceVO.setTeamId(teamId);
        teamPerformanceVO.setTeamName((String) result.get("team_name"));
        teamPerformanceVO.setYear(year);
        teamPerformanceVO.setMonth(month);
        teamPerformanceVO.setTotalOrders(((Number) result.get("total_orders")).intValue());
        teamPerformanceVO.setCompletedOrders(((Number) result.get("completed_orders")).intValue());
        teamPerformanceVO.setTotalWeight(((Number) result.get("total_weight")).doubleValue());
        teamPerformanceVO.setIncidentCount(((Number) result.get("incident_count")).intValue());
        teamPerformanceVO.setCompletionRatePercent(((Number) result.get("completion_rate_percent")).doubleValue());
        return teamPerformanceVO;
    }

    @Override
    public DriverSummaryVO getDriverSummary(Integer driverId, Integer year, Integer month) {
        Map<String, Object> param = new HashMap<>();
        param.put("driverId", driverId);
        param.put("year", year);
        param.put("month", month);
        Map<String, Object> result = performanceMapper.calculateDriverSummary(param);
        DriverSummaryVO driverSummaryVO = new DriverSummaryVO();
        driverSummaryVO.setDriverId(driverId);
        driverSummaryVO.setDriverName((String) result.get("driver_name"));
        driverSummaryVO.setLicenseLevel((String) result.get("license_level"));
        driverSummaryVO.setTeamName((String) result.get("team_name"));
        driverSummaryVO.setYear(year);
        driverSummaryVO.setMonth(month);
        driverSummaryVO.setTotalOrders(((Number) result.get("total_orders")).intValue());
        driverSummaryVO.setCompletedOrders(((Number) result.get("completed_orders")).intValue());
        driverSummaryVO.setTotalWeight(((Number) result.get("total_weight")).doubleValue());
        driverSummaryVO.setIncidentCount(((Number) result.get("incident_count")).intValue());
        driverSummaryVO.setCompletionRatePercent(((Number) result.get("completion_rate_percent")).doubleValue());
        return driverSummaryVO;
    }


}
