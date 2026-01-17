package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.TransportOrderDTO;
import com.weirdfish.mylogistics.domain.po.TransportOrder;
import com.weirdfish.mylogistics.domain.vo.TransportOrderVO;
import com.weirdfish.mylogistics.mapper.TransportOrderMapper;
import com.weirdfish.mylogistics.service.TransportOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransportOrderServiceImpl implements TransportOrderService {

    private final TransportOrderMapper transportOrderMapper;

    @Override
    public List<TransportOrderVO> getTransportOrderList(Integer teamId, Integer driverId, Integer vehicleId, String status, LocalDateTime beginTime, LocalDateTime endTime) {
        if (teamId != null) {
            return transportOrderMapper.getTransportOrderByTeamId(teamId);
        } else {
            return transportOrderMapper.getTransportOrder(driverId, vehicleId, status, beginTime, endTime);
        }
    }

    @Override
    public void updateTransportOrder(TransportOrderDTO transportOrderDTO) {
        TransportOrder transportOrder = BeanUtil.copyProperties(transportOrderDTO, TransportOrder.class);
        transportOrder.setUpdateTime(LocalDateTime.now());
        transportOrderMapper.updateTransportOrder(transportOrder);
    }

    @Override
    public TransportOrderVO getTransportOrderById(Long id) {
        return transportOrderMapper.getTransportOrderById(id);
    }


}
