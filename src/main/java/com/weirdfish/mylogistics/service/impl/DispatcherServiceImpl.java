package com.weirdfish.mylogistics.service.impl;

import ch.qos.logback.core.util.StringUtil;
import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.DispatcherInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.po.Dispatcher;
import com.weirdfish.mylogistics.domain.po.TransportTeam;
import com.weirdfish.mylogistics.domain.vo.DispatcherVO;
import com.weirdfish.mylogistics.domain.vo.LoginVO;
import com.weirdfish.mylogistics.mapper.DispatcherMapper;
import com.weirdfish.mylogistics.mapper.TransportTeamMapper;
import com.weirdfish.mylogistics.service.DispatcherService;
import com.weirdfish.mylogistics.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DispatcherServiceImpl implements DispatcherService {

    private final DispatcherMapper dispatcherMapper;

    private final TransportTeamMapper transportTeamMapper;

    @Override
    public LoginVO login(LoginFormDTO loginFormDTO) throws Exception {
        LoginVO loginVO = new LoginVO();
        String phone = loginFormDTO.getPhone();
        String password = loginFormDTO.getPassword();
        Dispatcher dispatcher = dispatcherMapper.getDispatcherByPhone(phone);
        if (Objects.isNull(dispatcher)) {
            throw new Exception("用户不存在！");
        }
        if (!password.equals(dispatcher.getPassword())) {
            throw new Exception("密码错误！");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", dispatcher.getId());
        claims.put("name", dispatcher.getName());
        String jwtToken = JwtUtils.generateJwt(claims);
        loginVO.setId(dispatcher.getId());
        loginVO.setToken(jwtToken);
        loginVO.setTeamId(dispatcher.getTeamId());
        loginVO.setName(dispatcher.getName());
        return loginVO;
    }

    @Override
    public void register(LoginFormDTO loginFormDTO) {
        dispatcherMapper.addDispatcher(loginFormDTO.getPhone(), loginFormDTO.getPassword());
    }

    @Override
    public void updateInfo(DispatcherInfoDTO dispatcherInfoDTO) {
        Dispatcher dispatcher = BeanUtil.copyProperties(dispatcherInfoDTO, Dispatcher.class);
        dispatcherMapper.updateDispatcher(dispatcher);
    }

    @Override
    public DispatcherVO getInfo(Integer id) throws Exception {
        Dispatcher dispatcher = dispatcherMapper.getDispatcherById(id);
        if (Objects.isNull(dispatcher)) {
            throw new Exception("该用户不存在！");
        }
        DispatcherVO dispatcherVO = BeanUtil.copyProperties(dispatcher, DispatcherVO.class);
        Integer teamId = dispatcher.getTeamId();
        TransportTeam transportTeam = transportTeamMapper.getTransportTeamById(teamId);
        if (Objects.isNull(transportTeam)) {
            return dispatcherVO;
        }
        dispatcherVO.setTeamName(transportTeam.getName());
        return dispatcherVO;
    }
}
