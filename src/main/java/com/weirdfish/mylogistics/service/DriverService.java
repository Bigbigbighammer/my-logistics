package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.DriverInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;

public interface DriverService {

    Result login(LoginFormDTO loginFormDTO);

    Result register(LoginFormDTO loginFormDTO);

    Result updateInfo(DriverInfoDTO driverInfoDTO);
}
