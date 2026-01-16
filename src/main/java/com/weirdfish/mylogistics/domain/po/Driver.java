package com.weirdfish.mylogistics.domain.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Driver implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String name;

    private String password;

    private String phone;

    private Integer age;

    private String gender;

    private Integer teamId;

    private String licenseLevel;

}
