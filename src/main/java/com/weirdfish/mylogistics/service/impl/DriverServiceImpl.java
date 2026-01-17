package com.weirdfish.mylogistics.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.weirdfish.mylogistics.domain.dto.DriverInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.po.Dispatcher;
import com.weirdfish.mylogistics.domain.po.Driver;
import com.weirdfish.mylogistics.domain.po.TransportTeam;
import com.weirdfish.mylogistics.domain.vo.DispatcherVO;
import com.weirdfish.mylogistics.domain.vo.DriverVO;
import com.weirdfish.mylogistics.domain.vo.LoginVO;
import com.weirdfish.mylogistics.mapper.DriverMapper;
import com.weirdfish.mylogistics.mapper.TransportTeamMapper;
import com.weirdfish.mylogistics.service.DriverService;
import com.weirdfish.mylogistics.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final DriverMapper driverMapper;

    private final TransportTeamMapper transportTeamMapper;

    @Override
    public LoginVO login(LoginFormDTO loginFormDTO) throws Exception {
        LoginVO loginVO = new LoginVO();
        String phone = loginFormDTO.getPhone();
        String password = loginFormDTO.getPassword();
        Driver driver = driverMapper.getDriverByPhone(phone);
        if (Objects.isNull(driver)) {
            throw new Exception("用户不存在！");
        }
        if (!password.equals(driver.getPassword())) {
            throw new Exception("密码错误！");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", driver.getId());
        claims.put("name", driver.getName());
        String jwtToken = JwtUtils.generateJwt(claims);
        loginVO.setId(driver.getId());
        loginVO.setToken(jwtToken);
        loginVO.setTeamId(driver.getTeamId());
        loginVO.setName(driver.getName());
        return loginVO;
    }

    @Override
    public void register(LoginFormDTO loginFormDTO) {
        driverMapper.addDriver(loginFormDTO.getPhone(), loginFormDTO.getPassword());
    }

    @Override
    public void updateInfo(DriverInfoDTO driverInfoDTO) {
        Driver driver = BeanUtil.copyProperties(driverInfoDTO, Driver.class);
        driverMapper.updateDriver(driver);
    }

    @Override
    public DriverVO getInfo(Integer id) throws Exception {
        Driver driver = driverMapper.getDriverById(id);
        if (Objects.isNull(driver)) {
            throw new Exception("该用户不存在！");
        }
        DriverVO driverVO = BeanUtil.copyProperties(driver, DriverVO.class);
        Integer teamId = driver.getTeamId();
        TransportTeam transportTeam = transportTeamMapper.getTransportTeamById(teamId);
        if (Objects.isNull(transportTeam)) {
            return driverVO;
        }
        driverVO.setTeamName(transportTeam.getName());
        return driverVO;
    }

    @Override
    public List<DriverVO> getDriverList(Integer teamId) {
        return driverMapper.getDriversByTeamId(teamId).stream()
                .map(driver -> BeanUtil.copyProperties(driver, DriverVO.class))
                .toList();
    }

}
