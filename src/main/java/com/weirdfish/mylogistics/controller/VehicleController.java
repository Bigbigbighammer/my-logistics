package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.dto.VehicleDTO;
import com.weirdfish.mylogistics.service.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 车辆相关接口
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    private final VehicleService vehicleService;

    public Result addVehicle(@RequestBody VehicleDTO vehicleDTO) {
        return vehicleService.addVehicle(vehicleDTO);
    }

}
