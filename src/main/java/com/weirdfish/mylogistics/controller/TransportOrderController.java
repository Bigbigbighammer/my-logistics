package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.dto.TransportOrderDTO;
import com.weirdfish.mylogistics.domain.vo.TransportOrderVO;
import com.weirdfish.mylogistics.service.TransportOrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/order")
public class TransportOrderController {

    private final TransportOrderService transportOrderService;

    @GetMapping("/{id}")
    public Result<TransportOrderVO> getTransportOrderById(@PathVariable("id") Long id) {
        TransportOrderVO transportOrderVO = transportOrderService.getTransportOrderById(id);
        return Result.success(transportOrderVO);
    }

    @GetMapping
    public Result<List<TransportOrderVO>> getTransportOrderList(Integer teamId, Integer driverId, Integer vehicleId, String status, LocalDateTime beginTime, LocalDateTime endTime) {
        List<TransportOrderVO> transportOrderVOList = transportOrderService.getTransportOrderList(teamId, driverId, vehicleId, status, beginTime, endTime);
        return Result.success(transportOrderVOList);
    }

    @PutMapping
    public Result updateTransportOrder(@RequestBody TransportOrderDTO transportOrderDTO) {
        transportOrderService.updateTransportOrder(transportOrderDTO);
        return Result.success();
    }

}
