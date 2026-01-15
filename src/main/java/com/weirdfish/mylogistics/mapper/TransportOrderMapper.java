package com.weirdfish.mylogistics.mapper;

import com.weirdfish.mylogistics.domain.po.TransportOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TransportOrderMapper {

    @Select("select id, goods_weight, goods_volume, destination, customer_name, customer_phone, status, vehicle_id, driver_id, create_time, update_time from transport_order " +
            "where id = #{id} order by update_time")
    TransportOrder getTransportOrderById(long id);

    @Select("select id, goods_weight, goods_volume, destination, customer_name, customer_phone, status, vehicle_id, driver_id, create_time, update_time from transport_order " +
            "where vehicle_id = #{vehicleId} order by update_time")
    List<TransportOrder> getTransportOrderByVehicleId(int vehicleId);

    @Select("select id, goods_weight, goods_volume, destination, customer_name, customer_phone, status, vehicle_id, driver_id, create_time, update_time from transport_order " +
            "where driver_id = #{driverId} order by update_time")
    List<TransportOrder> getTransportOrderByDriverId(int driverId);

    void updateTransportOrder(TransportOrder transportOrder);

    @Delete("delete from transport_order where id = #{id}")
    void deleteTransportOrder(long id);

    @Insert("insert into transport_order (goods_weight, goods_volume, destination, customer_name, customer_phone, status, vehicle_id, driver_id, create_time, update_time) " +
            "values (#{goodsWeight}, #{goodsVolume}, #{destination}, #{customerName}, #{customerPhone}, #{status}, #{vehicleId}, #{driverId}, #{createTime}, #{updateTime})")
    void insertTransportOrder(TransportOrder transportOrder);

}
