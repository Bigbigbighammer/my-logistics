package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.dto.VehicleDTO;

public interface VehicleService {
    Result addVehicle(VehicleDTO vehicleDTO);
}
