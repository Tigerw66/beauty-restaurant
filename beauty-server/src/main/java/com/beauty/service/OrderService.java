package com.beauty.service;

import com.beauty.dto.*;
import com.beauty.entity.OrderDetail;
import com.beauty.result.PageResult;
import com.beauty.vo.OrderPaymentVO;
import com.beauty.vo.OrderSubmitVO;
import com.beauty.vo.OrderVO;

import java.util.List;

public interface OrderService {
    /**
     * 提交订单
     * @return
     */
    OrderSubmitVO submit(OrdersSubmitDTO orderSubmitDTO);

    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     */
    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO)throws Exception;

    /**
     * 支付成功，修改订单状态
     * @param outTradeNo 商户订单号
     */
    void paySuccess(String outTradeNo);
    /**
     * 用户订单催单
     * @param id
     */
    void reminder(Long id);
    /**
     * 条件查询
     * @param ordersPageQueryDTO
     * @return
     */
    PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO);
    /**
     * 确认订单
     * @param ordersConfirmDTO
     */
    void confirm(OrdersConfirmDTO ordersConfirmDTO);
    /**
     * 拒单
     * @param ordersRejectionDTO
     */
    void rejection(OrdersRejectionDTO ordersRejectionDTO) throws Exception;
    /**
     * 取消订单
     * @param ordersCancelDTO
     */
    void cancel(OrdersCancelDTO ordersCancelDTO) throws Exception;

    /**
     * 派单
     * @param id
     */
    void delivery(Long id);

    /**
     * 完成订单
     * @param id
     */
    void complete(Long id);
    /**
     * 退款 退单
     * @param id
     */
    void refund(Long id) throws Exception;

    /**
     * 订单详情
     * @param id
     * @return
     */
    List<OrderDetail> orderDetails(Long id);
}
