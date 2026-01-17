package com.weirdfish.mylogistics.service;

import com.weirdfish.mylogistics.domain.vo.HistoryLogVO;

import java.util.List;

public interface HistoryLogService {
    List<HistoryLogVO> getHistoryLog(Integer teamId);
}
