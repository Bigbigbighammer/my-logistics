package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.dto.VehicleDTO;
import com.weirdfish.mylogistics.domain.vo.VehicleVO;
import com.weirdfish.mylogistics.service.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 车辆相关接口
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping("/add")
    public Result addVehicle(@RequestBody VehicleDTO vehicleDTO) {
        vehicleService.addVehicle(vehicleDTO);
        return Result.success();
    }

    @GetMapping
    public Result<List<VehicleVO>> getVehicleList(Integer driverId, Integer teamId, String status) {
        List<VehicleVO> vehicleVOList = vehicleService.getVehicleList(driverId, teamId, status);
        return Result.success(vehicleVOList);
    }

    @GetMapping("/{id}")
    public Result<VehicleVO> getVehicleById(@PathVariable("id") Integer id) {
        VehicleVO vehicleVO = vehicleService.getVehicleById(id);
        return Result.success(vehicleVO);
    }

}
