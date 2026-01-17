package com.weirdfish.mylogistics.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoryLogVO implements Serializable {

    private Long id;

    private String ObjectType;

    private String ObjectName;

    private String fieldName;

    private String oldValue;

    private String newValue;

    private LocalDateTime changeTime;

    private String changedBy;

}
