package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.dto.LoginFormDTO;
import com.weirdfish.mylogistics.domain.dto.Result;
import org.springframework.stereotype.Service;


public interface DispatcherService {
    Result login(LoginFormDTO loginFormDTO);
}
