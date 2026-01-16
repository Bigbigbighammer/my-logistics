package com.weirdfish.mylogistics.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class DriverVO implements Serializable {

    private Integer id;

    private String name;

    private String password;

    private String phone;

    private Integer age;

    private String gender;

    private Integer teamId;

    private String teamName;

    private String licenseLevel;

}
