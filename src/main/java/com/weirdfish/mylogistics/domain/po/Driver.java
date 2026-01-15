package com.weirdfish.mylogistics.domain.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Driver {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String name;

    private String password;

    private String phone;

    private Integer age;

    private String gender;

    private Long teamId;

}
