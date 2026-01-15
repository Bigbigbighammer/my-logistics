package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.DriverInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.service.DriverService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 司机相关接口
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/driver")
public class DriverController {

    private final DriverService driverService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginFormDTO loginFormDTO) {
        return driverService.login(loginFormDTO);
    }

    @PostMapping("/register")
    public Result register(@RequestBody LoginFormDTO loginFormDTO) { return driverService.register(loginFormDTO); }

    @PostMapping("/info")
    public Result updateInfo(@RequestBody DriverInfoDTO driverInfoDTO) {
        return driverService.updateInfo(driverInfoDTO);
    }

}
