package com.weirdfish.mylogistics.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IncidentVO implements Serializable {

    private Long id;

    private String type;

    private Long orderId;

    private Integer vehicleId;

    private String licensePlate;

    private Integer driverId;

    private String driverName;

    private Integer handlerId;

    private String handlerName;

    private Integer teamId;

    private String teamName;

    private LocalDateTime occurTime;

    private String description;

    private String handleStatus;

    private Double penaltyAmount;

    private LocalDateTime handleTime;

}
