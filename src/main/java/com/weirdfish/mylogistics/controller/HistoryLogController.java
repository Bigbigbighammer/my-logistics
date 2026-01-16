package com.weirdfish.mylogistics.controller;

import com.weirdfish.mylogistics.domain.po.HistoryLog;
import com.weirdfish.mylogistics.service.HistoryLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/history-log")
@RequiredArgsConstructor
public class HistoryLogController {

    private HistoryLogService historyLogService;

    @GetMapping
    public HistoryLogVO

}
