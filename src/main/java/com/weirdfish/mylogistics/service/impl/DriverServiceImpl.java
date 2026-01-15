package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.DriverInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.po.Driver;
import com.weirdfish.mylogistics.mapper.DriverMapper;
import com.weirdfish.mylogistics.service.DriverService;
import com.weirdfish.mylogistics.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final DriverMapper driverMapper;

    @Override
    public Result login(LoginFormDTO loginFormDTO) {
        String phone = loginFormDTO.getPhone();
        String password = loginFormDTO.getPassword();
        Driver driver = driverMapper.getDriverByPhone(phone);
        if (Objects.isNull(driver)) {
            return Result.fail("用户不存在！");
        }
        if (!password.equals(driver.getPassword())) {
            return Result.fail("密码错误！");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", driver.getId());
        claims.put("name", driver.getName());
        String jwtToken = JwtUtils.generateJwt(claims);
        return Result.ok(jwtToken);
    }

    @Override
    public Result register(LoginFormDTO loginFormDTO) {
        driverMapper.addDriver(loginFormDTO.getPhone(), loginFormDTO.getPassword());
        return Result.ok();
    }

    @Override
    public Result updateInfo(DriverInfoDTO driverInfoDTO) {
        Driver driver = BeanUtil.copyProperties(driverInfoDTO, Driver.class);
        driverMapper.updateDriver(driver);
        return Result.ok();
    }
}
