package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.TransportOrder;
import com.weirdfish.mylogistics.domain.vo.TransportOrderVO;
import org.apache.ibatis.annotations.*;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface TransportOrderMapper {

    TransportOrderVO getTransportOrderById(Long id);

    List<TransportOrderVO> getTransportOrder(Integer driverId, Integer vehicleId, String status, LocalDateTime beginTime, LocalDateTime endTime);

    void updateTransportOrder(TransportOrder transportOrder);

    @Delete("delete from transport_order where id = #{id}")
    void deleteTransportOrder(Long id);

    @Insert("insert into transport_order (goods_weight, goods_volume, destination, customer_name, customer_phone, status, vehicle_id, driver_id, create_time, update_time) " +
            "values (#{goodsWeight}, #{goodsVolume}, #{destination}, #{customerName}, #{customerPhone}, #{status}, #{vehicleId}, #{driverId}, #{createTime}, #{updateTime})")
    void insertTransportOrder(TransportOrder transportOrder);

    List<TransportOrderVO> getTransportOrderByTeamId(Integer teamId);
}
