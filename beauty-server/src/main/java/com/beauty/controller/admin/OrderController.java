package com.beauty.controller.admin;

import com.beauty.dto.OrdersCancelDTO;
import com.beauty.dto.OrdersConfirmDTO;
import com.beauty.dto.OrdersPageQueryDTO;
import com.beauty.dto.OrdersRejectionDTO;
import com.beauty.entity.OrderDetail;
import com.beauty.result.PageResult;
import com.beauty.result.Result;
import com.beauty.service.OrderService;
import com.beauty.vo.OrderVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController("adminOrderController")
@Slf4j
@RequestMapping("/admin/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @RequestMapping("/conditionSearch")
    public Result<PageResult> conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO) {
        // 打印日志
        log.info("分页查询:{}", ordersPageQueryDTO);

        PageResult pageResult = orderService.conditionSearch(ordersPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 订单确认---接单
     */
    //JL TODO :接收参数为空，前端未排查出，后续需排障
    @PutMapping("/confirm")
    public Result confirm(@RequestBody OrdersConfirmDTO ordersConfirmDTO) {
        log.info("订单确认:{}", ordersConfirmDTO);
        orderService.confirm(ordersConfirmDTO);
        return Result.success();
    }

    /**
     * 订单拒绝
     */
    //JL TODO :接收参数为空，前端未排查出，后续需排障
    @PutMapping("/rejection")
    public Result rejection(@RequestBody OrdersRejectionDTO ordersRejectionDTO) throws Exception {
        log.info("订单拒绝:{}", ordersRejectionDTO);
        orderService.rejection(ordersRejectionDTO);
        return Result.success();
    }

    /**
     * 订单取消
     */
    @PutMapping("/cancel")
    public Result cancel(@RequestBody OrdersCancelDTO ordersCancelDTO) throws Exception {
        log.info("取消订单:{}", ordersCancelDTO);
        orderService.cancel(ordersCancelDTO);
        return Result.success();
    }
    /**
     * 订单派送
     */
    @PutMapping("/delivery/{id}")
    public Result delivery(@PathVariable Long id) {
        log.info("已接单的订单id:{}", id);
        orderService.delivery(id);
        return Result.success();
    }

    /**
     * 订单完成
     */
    @PutMapping("/complete/{id}")
    public Result complete(@PathVariable Long id) {
        log.info("派送中订单id:{}", id);
        orderService.complete(id);
        return Result.success();

    }

    /**
     * 退单(已完成-退款)
     */
    @PutMapping("/refund/{id}")
    public Result refund(@PathVariable Long id) throws Exception {
        log.info("退单id:{}", id);
        orderService.refund(id);
        return Result.success();
    }

    /**
     * 根据id查询订单菜品详细信息
     */
    @GetMapping("/details/{id}")
    public Result<List<OrderDetail>> orderDetails(@PathVariable Long id) {
        log.info("订单id:{}", id);
        List<OrderDetail>  OrderDetaillist = orderService.orderDetails(id);
        return Result.success(OrderDetaillist);
    }

}
