package com.weirdfish.mylogistics.domain.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DistributionCenter {

    private static final long serialVersionUID = 1L;

    private Integer id;

    private String name;

    private String address;

}
