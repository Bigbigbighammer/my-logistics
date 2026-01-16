package com.weirdfish.mylogistics.domain.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoryLog implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String tableName;

    private String recordId;

    private String fieldName;

    private String oldValue;

    private String newValue;

    private LocalDateTime changeTime;

    private String changedBy;

}
