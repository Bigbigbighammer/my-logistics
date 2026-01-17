package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.po.Driver;
import com.weirdfish.mylogistics.domain.po.HistoryLog;
import com.weirdfish.mylogistics.domain.po.Vehicle;
import com.weirdfish.mylogistics.domain.vo.HistoryLogVO;
import com.weirdfish.mylogistics.domain.vo.VehicleVO;
import com.weirdfish.mylogistics.mapper.DriverMapper;
import com.weirdfish.mylogistics.mapper.HistoryLogMapper;
import com.weirdfish.mylogistics.mapper.VehicleMapper;
import com.weirdfish.mylogistics.service.HistoryLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HistoryLogServiceImpl implements HistoryLogService {

    private final HistoryLogMapper historyLogMapper;

    private final DriverMapper driverMapper;

    private final VehicleMapper vehicleMapper;

    @Override
    public List<HistoryLogVO> getHistoryLog(Integer teamId) {
        List<HistoryLog> historyLogList = historyLogMapper.getHistoryLogs();
        List<HistoryLogVO> historyLogVOList = new ArrayList<>();
        for (HistoryLog historyLog : historyLogList) {
            if (historyLog.getTableName().equals("driver")) {
                Integer driverId = Integer.valueOf(historyLog.getRecordId());
                Driver driver = driverMapper.getDriverById(driverId);
                if (driver == null) {
                    continue;
                }
                if (driver.getTeamId().equals(teamId)) {
                    HistoryLogVO historyLogVO = BeanUtil.copyProperties(historyLog, HistoryLogVO.class);
                    historyLogVO.setObjectType(historyLog.getTableName());
                    historyLogVO.setObjectName(driver.getName());
                    historyLogVOList.add(historyLogVO);
                }
            } else if (historyLog.getTableName().equals("vehicle")) {
                Integer vehicleId = Integer.valueOf(historyLog.getRecordId());
                VehicleVO vehicle = vehicleMapper.getVehicleById(vehicleId);
                if (vehicle == null) {
                    continue;
                }
                if (vehicle.getTeamId().equals(teamId)) {
                    HistoryLogVO historyLogVO = BeanUtil.copyProperties(historyLog, HistoryLogVO.class);
                    historyLogVO.setObjectType(historyLog.getTableName());
                    historyLogVO.setObjectName(vehicle.getLicensePlate());
                    historyLogVOList.add(historyLogVO);
                }
            }
        }
        return historyLogVOList;
    }
}
