package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.dto.VehicleDTO;
import com.weirdfish.mylogistics.domain.po.Vehicle;
import com.weirdfish.mylogistics.mapper.VehicleMapper;
import com.weirdfish.mylogistics.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleMapper vehicleMapper;

    @Override
    public Result addVehicle(VehicleDTO vehicleDTO) {
        Vehicle vehicle = BeanUtil.copyProperties(vehicleDTO, Vehicle.class);
        vehicleMapper.insertVehicle(vehicle);
        return Result.ok();
    }
}
