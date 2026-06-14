package com.beauty.controller.admin;

import com.beauty.result.PageResult;
import com.beauty.result.Result;
import com.beauty.service.WorkSpaceService;
import com.beauty.vo.BusinessDataVO;
import com.beauty.vo.DishOverViewVO;
import com.beauty.vo.OrderOverViewVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 工作台-营业数据
 */
@RestController
@Slf4j
@RequestMapping("/admin/workspace")
public class WorkSpaceController {

    @Autowired
    private WorkSpaceService workSpaceService;
    /**
     * 工作台今日数据查询
     * @return
     */
    @RequestMapping("/businessData")
    public Result<BusinessDataVO> businessData() {
        log.info("businessData");
        LocalDateTime begin = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime end = LocalDateTime.now().with(LocalTime.MAX);

        BusinessDataVO businessData = workSpaceService.getBusinessData(begin,end);

        return Result.success(businessData);

    }
    /**
     * 工作台订单数据查询
     * @return
     */

    @GetMapping("/overviewOrders")
    public Result<OrderOverViewVO> orderOverView() {
        log.info("orderOverView");
        OrderOverViewVO orderOverView = workSpaceService.getOrderOverView();

        return Result.success(orderOverView);

    }
    /**
     * 工作台菜品数据查询
     * @return
     */
    @GetMapping("/overviewDishes")
    public Result<DishOverViewVO> dishOverView() {
        log.info("dishOverView");
        DishOverViewVO dishOverView = workSpaceService.getDishOverView();

        return Result.success(dishOverView);

    }
    /**
     * 工作台套餐数据查询
     * @return
     */
    @GetMapping("/overviewSetmeals")
    public Result<DishOverViewVO> setmealOverView() {
        log.info("setmealOverView");
        DishOverViewVO setmealOverView = workSpaceService.getSetmealOverView();

        return Result.success(setmealOverView);

    }

}
