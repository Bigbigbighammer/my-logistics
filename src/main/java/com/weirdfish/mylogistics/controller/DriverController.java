package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.DispatcherInfoDTO;
import com.weirdfish.mylogistics.domain.dto.DriverInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.DispatcherVO;
import com.weirdfish.mylogistics.domain.vo.DriverVO;
import com.weirdfish.mylogistics.domain.vo.LoginVO;
import com.weirdfish.mylogistics.service.DriverService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public Result<LoginVO> login(@RequestBody LoginFormDTO loginFormDTO) throws Exception {
        LoginVO loginVO = driverService.login(loginFormDTO);
        return Result.success(loginVO);
    }

    @PostMapping("/register")
    public Result register(@RequestBody LoginFormDTO loginFormDTO) {
        driverService.register(loginFormDTO);
        return Result.success();
    }

    @PutMapping("/info")
    public Result updateInfo(@RequestBody DriverInfoDTO driverInfoDTO) {
        driverService.updateInfo(driverInfoDTO);
        return Result.success();
    }

    @GetMapping("/info")
    public Result<DriverVO> getInfo(@RequestParam("id") Integer id) throws Exception {
        DriverVO driverVO = driverService.getInfo(id);
        return Result.success(driverVO);
    }

    @GetMapping
    public Result<List<DriverVO>> getDriverList(Integer teamId) {
        List<DriverVO> driverVOList = driverService.getDriverList(teamId);
        return Result.success(driverVOList);
    }

}
