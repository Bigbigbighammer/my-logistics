package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.dto.VehicleDTO;
import com.weirdfish.mylogistics.domain.vo.VehicleVO;

import java.util.List;

public interface VehicleService {
    void addVehicle(VehicleDTO vehicleDTO);

    List<VehicleVO> getVehicleList(Integer driverId, Integer teamId, String status);

    VehicleVO getVehicleById(Integer id);
}
