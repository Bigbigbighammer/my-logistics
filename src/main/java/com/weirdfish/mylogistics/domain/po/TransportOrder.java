package com.weirdfish.mylogistics.domain.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransportOrder implements Serializable {

    private static final long serialVersionUID = 1L;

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
