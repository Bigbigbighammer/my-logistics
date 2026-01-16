package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.DistributionCenterVO;
import com.weirdfish.mylogistics.service.DistributionCenterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/center")
@RequiredArgsConstructor
public class DistributionCenterController {

    private final DistributionCenterService distributionCenterService;

    @GetMapping
    public Result<List<DistributionCenterVO>> getDistributionCenterList() {
        List<DistributionCenterVO> list = distributionCenterService.getDistributionCenterList();
        return Result.success(list);
    }

}
