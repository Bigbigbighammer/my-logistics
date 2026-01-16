package com.weirdfish.mylogistics.domain.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Incident implements Serializable {

    private static final long serialVersionUID = 1L;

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
