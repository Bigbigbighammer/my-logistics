package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.IncidentDTO;
import com.weirdfish.mylogistics.domain.vo.IncidentVO;

import java.time.LocalDateTime;
import java.util.List;

public interface IncidentService {
    List<IncidentVO> getIncidentList(Long orderId, Integer vehicleId,
                                     Integer teamId, Integer driverId, Integer handlerId,
                                     String handleStatus, LocalDateTime beginTime, LocalDateTime endTime);

    IncidentVO getIncidentById(Long id);

    void updateIncident(IncidentDTO incidentDTO);

    void createIncident(IncidentDTO incidentDTO);
}
