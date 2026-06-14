package com.beauty.mapper;

import com.beauty.entity.OrderDetail;
import com.beauty.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OrderDetailMapper {
    /**
     * 批量添加订单详情
     *
     * @param orderDetailList
     */

    void insertBatch(List<OrderDetail> orderDetailList);
    /**
     * 查询订单详情
     *
     * @param orderId
     * @return
     */
    @Select("select * from order_detail where order_id = #{orderId}")
    List<OrderDetail> list(Long orderId);
}
