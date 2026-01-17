package com.weirdfish.mylogistics.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class TransportOrderDTO implements Serializable {

    private Long id;

    private Double goodsWeight;

    private Double goodsVolume;

    private String destination;

    private String customerName;

    private String customerPhone;

    private Integer vehicleId;

    private Integer driverId;

    private String status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}
