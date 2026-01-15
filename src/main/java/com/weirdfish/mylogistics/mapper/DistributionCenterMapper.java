package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.DistributionCenter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DistributionCenterMapper {

    @Select("select * from distribution_center")
    List<DistributionCenter> getDistributionCenters();

}
