package com.weirdfish.mylogistics.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleVO implements Serializable {

    private Integer id;

    private String licensePlate;

    private Integer teamId;

    private String teamName;

    private double maxLoad;

    private double curLoad;

    private double maxVolume;

    private double curVolume;

    private String status;

    private Integer totalOrders;
}
