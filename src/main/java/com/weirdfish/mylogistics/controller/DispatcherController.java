package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.DispatcherInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.service.DispatcherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 调度主管相关接口
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/dispatcher")
public class DispatcherController {

    private final DispatcherService dispatcherService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginFormDTO loginFormDTO) {
        return dispatcherService.login(loginFormDTO);
    }

    @PostMapping("/register")
    public Result register(@RequestBody LoginFormDTO loginFormDTO) { return dispatcherService.register(loginFormDTO); }

    @PostMapping("/info")
    public Result updateInfo(@RequestBody DispatcherInfoDTO dispatcherInfoDTO) {
        return dispatcherService.updateInfo(dispatcherInfoDTO);
    }

}
