package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.DispatcherInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.DispatcherVO;
import com.weirdfish.mylogistics.domain.vo.LoginVO;
import com.weirdfish.mylogistics.service.DispatcherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    public Result<LoginVO> login(@RequestBody LoginFormDTO loginFormDTO) throws Exception {
        LoginVO loginVO = dispatcherService.login(loginFormDTO);
        return Result.success(loginVO);
    }

    @PostMapping("/register")
    public Result register(@RequestBody LoginFormDTO loginFormDTO) {
        dispatcherService.register(loginFormDTO);
        return Result.success();
    }

    @PutMapping("/info")
    public Result updateInfo(@RequestBody DispatcherInfoDTO dispatcherInfoDTO) {
        dispatcherService.updateInfo(dispatcherInfoDTO);
        return Result.success();
    }

    @GetMapping("/info")
    public Result<DispatcherVO> getInfo(@RequestParam("id") Integer id) throws Exception {
        DispatcherVO dispatcherVO = dispatcherService.getInfo(id);
        return Result.success(dispatcherVO);
    }

}
