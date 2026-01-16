package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.DispatcherInfoDTO;
import com.weirdfish.mylogistics.domain.dto.DriverInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.DispatcherVO;
import com.weirdfish.mylogistics.domain.vo.DriverVO;
import com.weirdfish.mylogistics.domain.vo.LoginVO;

import java.util.List;

public interface DriverService {

    LoginVO login(LoginFormDTO loginFormDTO) throws Exception;

    void register(LoginFormDTO loginFormDTO);

    void updateInfo(DriverInfoDTO driverInfoDTO);

    DriverVO getInfo(Integer id) throws Exception;

    List<DriverVO> getDriverList(Integer teamId);
}
