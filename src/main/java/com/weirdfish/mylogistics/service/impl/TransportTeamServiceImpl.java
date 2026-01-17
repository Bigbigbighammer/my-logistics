package com.weirdfish.mylogistics.service.impl;

import com.weirdfish.mylogistics.domain.po.TransportTeam;
import com.weirdfish.mylogistics.domain.vo.TransportTeamVO;
import com.weirdfish.mylogistics.mapper.TransportTeamMapper;
import com.weirdfish.mylogistics.service.TransportTeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransportTeamServiceImpl implements TransportTeamService {

    private final TransportTeamMapper transportTeamMapper;

    @Override
    public List<TransportTeamVO> getTransportTeamList() {
        return transportTeamMapper.getTransportTeams();
    }
}
