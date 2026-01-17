package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.dto.Result;
import com.weirdfish.mylogistics.domain.vo.HistoryLogVO;
import com.weirdfish.mylogistics.service.HistoryLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/history-log")
@RequiredArgsConstructor
public class HistoryLogController {

    private final HistoryLogService historyLogService;

    @GetMapping
    public Result<List<HistoryLogVO>> getHistoryLog(Integer teamId) {
        List<HistoryLogVO> historyLogVOList = historyLogService.getHistoryLog(teamId);
        return Result.success(historyLogVOList);
    }


}
