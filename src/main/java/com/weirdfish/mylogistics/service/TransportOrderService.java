package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.TransportOrderDTO;
import com.weirdfish.mylogistics.domain.vo.TransportOrderVO;

import java.time.LocalDateTime;
import java.util.List;

public interface TransportOrderService {
    List<TransportOrderVO> getTransportOrderList(Integer teamId, Integer driverId, Integer vehicleId, String status, LocalDateTime beginTime, LocalDateTime endTime);

    void updateTransportOrder(TransportOrderDTO transportOrderDTO);

    TransportOrderVO getTransportOrderById(Long id);
}
