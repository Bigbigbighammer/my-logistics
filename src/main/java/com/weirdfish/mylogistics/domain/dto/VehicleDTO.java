package com.weirdfish.mylogistics.domain.dto;

import lombok.Data;

@Data
public class VehicleDTO {

    private int id;

    private String licensePlate;

    private int teamId;

    private double maxLoad;

    private double maxVolume;

}
