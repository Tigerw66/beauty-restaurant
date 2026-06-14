package com.beauty.mapper;

import com.beauty.dto.GoodsSalesDTO;
import com.beauty.dto.OrdersPageQueryDTO;
import com.beauty.entity.Orders;
import com.beauty.vo.SalesTop10ReportVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface OrderMapper {
    /**
     * 添加订单
     *
     * @param orders
     */
    void insert(Orders orders);

    /**
     * 根据订单号更新订单信息
     *
     * @param orders
     */
    void update(Orders orders);

    /**
     * 根据订单号查询订单信息
     *
     * @param outTradeNo
     * @return
     */
    @Select("select * from orders where number = #{outTradeNo}")
    Orders getByNumber(String outTradeNo);

    /**
     * 查询待支付订单
     *
     * @param status
     * @param orderTime
     * @return
     */
    @Select("select * from orders where status = #{status} and order_time < #{orderTime}")
    List<Orders> getByStatusAndOrderTimeLT(Integer status, LocalDateTime orderTime);

    /**
     * 根据id查询订单信息
     *
     * @param id
     * @return
     */
    @Select("select * from orders where id = #{id}")
    Orders getById(Long id);

    /**
     * 订单分页查询
     *
     * @param ordersPageQueryDTO
     * @return
     */
    Page<Orders> pageQuery(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 根据状态统计订单数量
     *
     * @param map)
     * @return
     */
    Double sumByMap(Map<String, Object> map);

    /**
     * 用户统计
     *
     * @param map
     * @return
     */

    Integer countByMap(Map<String, Object> map);

    /**
     * 指定时间段内销量排名TOP10
     *
     * @param begin
     * @param end
     * @return
     */
    List<GoodsSalesDTO> getSalesTop10(LocalDateTime begin, LocalDateTime end);
}