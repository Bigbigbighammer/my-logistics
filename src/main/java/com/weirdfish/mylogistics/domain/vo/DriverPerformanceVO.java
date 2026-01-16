package com.weirdfish.mylogistics.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DriverPerformanceVO implements Serializable {

    private Integer driverId;

    private String driverName;

    private String licenseLevel;

    private String teamName;

    private Integer year;

    private Integer month;

    private Integer totalOrders;

    private Integer completedOrders;

    private Double totalWeight;

    private Integer incidentCount;

    private Integer completionRatePercent;
}
