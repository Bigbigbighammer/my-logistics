package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.po.DistributionCenter;
import com.weirdfish.mylogistics.domain.vo.DistributionCenterVO;
import com.weirdfish.mylogistics.mapper.DistributionCenterMapper;
import com.weirdfish.mylogistics.service.DistributionCenterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DistributionCenterServiceImpl implements DistributionCenterService {

    private final DistributionCenterMapper distributionCenterMapper;

    @Override
    public List<DistributionCenterVO> getDistributionCenterList() {
        List<DistributionCenter> distributionCentersList = distributionCenterMapper.getDistributionCenters();
        return distributionCentersList.stream()
                .map(center -> BeanUtil.copyProperties(center, DistributionCenterVO.class))
                .toList();
    }
}
