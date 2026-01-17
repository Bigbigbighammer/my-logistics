package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.dto.VehicleDTO;
import com.weirdfish.mylogistics.domain.po.TransportTeam;
import com.weirdfish.mylogistics.domain.po.Vehicle;
import com.weirdfish.mylogistics.domain.vo.VehicleVO;
import com.weirdfish.mylogistics.mapper.TransportTeamMapper;
import com.weirdfish.mylogistics.mapper.VehicleMapper;
import com.weirdfish.mylogistics.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleMapper vehicleMapper;

    private final TransportTeamMapper transportTeamMapper;

    @Override
    public void addVehicle(VehicleDTO vehicleDTO) {
        Vehicle vehicle = BeanUtil.copyProperties(vehicleDTO, Vehicle.class);
        vehicleMapper.insertVehicle(vehicle);
    }

    @Override
    public List<VehicleVO> getVehicleList(Integer driverId, Integer teamId, String status) {
        if (driverId == null) {
            return vehicleMapper.queryVehicle(teamId, status);
        } else {
            return vehicleMapper.getVehicleByDriverId(driverId);
        }
    }

    @Override
    public VehicleVO getVehicleById(Integer id) {
        return vehicleMapper.getVehicleById(id);
    }
}
