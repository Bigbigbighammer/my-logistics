package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.DriverSummaryVO;
import com.weirdfish.mylogistics.domain.vo.TeamPerformanceVO;
import com.weirdfish.mylogistics.service.PerformanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/performance")
@RequiredArgsConstructor
public class PerformanceController {

    private final PerformanceService performanceService;

    @GetMapping("/team")
    public Result<TeamPerformanceVO> getTeamPerformance(Integer teamId, Integer year, Integer month) {
        TeamPerformanceVO teamPerformanceVO = performanceService.getTeamPerformance(teamId, year, month);
        return Result.success(teamPerformanceVO);
    }

    @GetMapping("/driver")
    public Result<DriverSummaryVO> getDriverSummary(Integer driverId, Integer year, Integer month) {
        DriverSummaryVO driverSummaryVO = performanceService.getDriverSummary(driverId, year, month);
        return Result.success(driverSummaryVO);
    }
}
