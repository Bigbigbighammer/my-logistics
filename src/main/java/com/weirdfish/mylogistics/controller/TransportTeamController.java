package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.TransportTeamVO;
import com.weirdfish.mylogistics.service.TransportTeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/transport-team")
@RequiredArgsConstructor
public class TransportTeamController {

    private final TransportTeamService transportTeamService;

    @GetMapping
    public Result<List<TransportTeamVO>> getTransportTeamList() {
        List<TransportTeamVO> transportTeamVOList = transportTeamService.getTransportTeamList();
        return Result.success(transportTeamVOList);
    }

}
