package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.IncidentDTO;
import com.weirdfish.mylogistics.domain.po.Incident;
import com.weirdfish.mylogistics.domain.vo.IncidentVO;
import com.weirdfish.mylogistics.mapper.IncidentMapper;
import com.weirdfish.mylogistics.service.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentServiceImpl implements IncidentService {

    private final IncidentMapper incidentMapper;

    @Override
    public List<IncidentVO> getIncidentList(Long orderId, Integer vehicleId, Integer teamId,
                                            Integer driverId, Integer handlerId, String handleStatus,
                                            LocalDateTime beginTime, LocalDateTime endTime) {
        return incidentMapper.getIncidentList(orderId, vehicleId, teamId, driverId, handlerId, handleStatus, beginTime, endTime);
    }

    @Override
    public IncidentVO getIncidentById(Long id) {
        return incidentMapper.getIncidentById(id);
    }

    @Override
    public void updateIncident(IncidentDTO incidentDTO) {
        Incident incident = BeanUtil.copyProperties(incidentDTO, Incident.class);
        incidentMapper.updateIncident(incident);
    }

    @Override
    public void createIncident(IncidentDTO incidentDTO) {
        Incident incident = BeanUtil.copyProperties(incidentDTO, Incident.class);
        incidentMapper.insertIncident(incident);
    }
}
