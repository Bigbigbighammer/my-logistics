package com.weirdfish.mylogistics.service.impl;

import ch.qos.logback.core.util.StringUtil;
import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.DispatcherInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.po.Dispatcher;
import com.weirdfish.mylogistics.mapper.DispatcherMapper;
import com.weirdfish.mylogistics.service.DispatcherService;
import com.weirdfish.mylogistics.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DispatcherServiceImpl implements DispatcherService {

    private final DispatcherMapper dispatcherMapper;

    @Override
    public Result login(LoginFormDTO loginFormDTO) {
        String phone = loginFormDTO.getPhone();
        String password = loginFormDTO.getPassword();
        Dispatcher dispatcher = dispatcherMapper.getDispatcherByPhone(phone);
        if (Objects.isNull(dispatcher)) {
            return Result.fail("用户不存在！");
        }
        if (!password.equals(dispatcher.getPassword())) {
            return Result.fail("密码错误！");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", dispatcher.getId());
        claims.put("name", dispatcher.getName());
        String jwtToken = JwtUtils.generateJwt(claims);
        return Result.ok(jwtToken);
    }

    @Override
    public Result register(LoginFormDTO loginFormDTO) {
        dispatcherMapper.addDispatcher(loginFormDTO.getPhone(), loginFormDTO.getPassword());
        return Result.ok();
    }

    @Override
    public Result updateInfo(DispatcherInfoDTO dispatcherInfoDTO) {
        Dispatcher dispatcher = BeanUtil.copyProperties(dispatcherInfoDTO, Dispatcher.class);
        dispatcherMapper.updateDispatcher(dispatcher);
        return Result.ok();
    }
}
