package com.weirdfish.mylogistics.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransportOrderVO implements Serializable {

    private Long id;

    private Double goodsWeight;

    private Double goodsVolume;

    private String destination;

    private String customerName;

    private String customerPhone;

    private Integer vehicleId;

    private String licensePlate;

    private Integer driverId;

    private String driverName;

    private String status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}
