package com.weirdfish.mylogistics.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class IncidentDTO implements Serializable {

    private Long id;

    private String type;

    private Long orderId;

    private Integer vehicleId;

    private Integer driverId;

    private Integer handlerId;

    private Integer teamId;

    private LocalDateTime occurTime;

    private String description;

    private String handleStatus;

    private Double penaltyAmount;

    private LocalDateTime handleTime;

}
