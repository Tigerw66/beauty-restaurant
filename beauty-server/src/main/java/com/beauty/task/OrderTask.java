package com.beauty.task;

import com.beauty.entity.Orders;
import com.beauty.mapper.OrderMapper;
import com.beauty.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 定时任务
 */
@Component
@Slf4j
public class OrderTask {
    @Autowired
    private OrderMapper orderMapper;

    /**
     * 处理超时未支付订单
     */
    //@Scheduled(cron = "0 * * * * ? ")
    //@Scheduled(cron = "0/5 * * * * ? ")
    public void processTimeoutOrder() {
        log.info("取消超时未支付：{}", LocalDateTime.now());
        //超出15分钟没有支付的订单取消
        LocalDateTime orderTime = LocalDateTime.now().plusMinutes(-15);
        //查询超时订单
        List<Orders> ordersList = orderMapper.getByStatusAndOrderTimeLT(Orders.PENDING_PAYMENT, orderTime);
        if (ordersList != null && !ordersList.isEmpty()) {
            for (Orders orders : ordersList) {
                orders.setStatus(Orders.CANCELLED);
                orders.setCancelReason("支付超时,自动取消");
                orders.setCancelTime(LocalDateTime.now());
                orderMapper.update(orders);
            }
        }

    }

    /**
     * 处理已经完成但仍显示处于派单状态的订单
     */
    //@Scheduled(cron = "0 0 1 * * ? ")
    //@Scheduled(cron = "2/5 * * * * ? ")
    public void processDeliveryOrder() {
        log.info("处理处于待派单状态的订单：{}", LocalDateTime.now());
        //前一天派送中的订单 凌晨1点前的订单
        LocalDateTime orderTime = LocalDateTime.now().plusMinutes(-60);
        List<Orders> ordersList = orderMapper.getByStatusAndOrderTimeLT(Orders.DELIVERY_IN_PROGRESS, orderTime);
        if (ordersList != null && !ordersList.isEmpty()) {
            for (Orders orders : ordersList) {
                orders.setStatus(Orders.COMPLETED);
                //orders.setDeliveryTime(LocalDateTime.now());
                orderMapper.update(orders);
            }
        }
    }


}
