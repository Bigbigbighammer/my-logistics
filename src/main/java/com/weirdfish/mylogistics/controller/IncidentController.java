package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.IncidentDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.IncidentVO;
import com.weirdfish.mylogistics.service.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/incident")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    @GetMapping("/{id}")
    public Result<IncidentVO> getIncidentById(@PathVariable Long id) {
        IncidentVO incidentVO = incidentService.getIncidentById(id);
        return Result.success(incidentVO);
    }

    @GetMapping
    public Result<List<IncidentVO>> getIncidentList(Long orderId, Integer vehicleId, Integer teamId,
                                                    Integer driverId, Integer handlerId,
                                                    String handleStatus, LocalDateTime beginTime, LocalDateTime endTime) {
        List<IncidentVO> incidentVOList = incidentService.getIncidentList(orderId, vehicleId, teamId, driverId, handlerId, handleStatus, beginTime, endTime);
        return Result.success(incidentVOList);
    }

    @PutMapping
    public Result<Void> updateIncident(@RequestBody IncidentDTO incidentDTO) {
        incidentService.updateIncident(incidentDTO);
        return Result.success();
    }

    @PostMapping
    public Result<Void> createIncident(@RequestBody IncidentDTO incidentDTO) {
        incidentService.createIncident(incidentDTO);
        return Result.success();
    }



}
