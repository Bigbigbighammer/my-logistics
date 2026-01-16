package com.weirdfish.mylogistics.domain.po;

import com.weirdfish.mylogistics.constants.VehicleStatus;
import com.weirdfish.mylogistics.service.VehicleService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String licensePlate;

    private Integer teamId;

    private double maxLoad;

    private double curLoad;

    private double maxVolume;

    private double curVolume;

    private String status;

    private Integer totalOrders;
}
