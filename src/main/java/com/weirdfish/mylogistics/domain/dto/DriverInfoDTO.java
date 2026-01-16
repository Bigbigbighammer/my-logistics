package com.weirdfish.mylogistics.domain.dto;

import lombok.Data;

@Data
public class DriverInfoDTO {

    private String id;

    private String name;

    private String password;

    private String phone;

    private int age;

    private String gender;

    private Long teamId;

    private String licenseLevel;

}
