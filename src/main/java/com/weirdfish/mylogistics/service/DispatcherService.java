package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.DispatcherInfoDTO;
import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.DispatcherVO;
import com.weirdfish.mylogistics.domain.vo.LoginVO;
import org.springframework.stereotype.Service;


public interface DispatcherService {
    LoginVO login(LoginFormDTO loginFormDTO) throws Exception;

    void register(LoginFormDTO loginFormDTO);

    void updateInfo(DispatcherInfoDTO dispatcherInfoDTO);

    DispatcherVO getInfo(Integer id) throws Exception;
}
