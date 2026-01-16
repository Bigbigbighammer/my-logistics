package com.weirdfish.mylogistics.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DistributionCenterVO implements Serializable {

    private Integer id;

    private String name;

    private String address;

}
