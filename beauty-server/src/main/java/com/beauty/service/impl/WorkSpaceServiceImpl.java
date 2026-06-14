package com.beauty.service.impl;

import com.beauty.constant.StatusConstant;
import com.beauty.entity.Orders;
import com.beauty.mapper.DishMapper;
import com.beauty.mapper.OrderMapper;
import com.beauty.mapper.SetmealMapper;
import com.beauty.mapper.UserMapper;
import com.beauty.mapper.WorkSpaceMapper;
import com.beauty.result.Result;
import com.beauty.service.WorkSpaceService;
import com.beauty.vo.BusinessDataVO;
import com.beauty.vo.DishOverViewVO;
import com.beauty.vo.OrderOverViewVO;
import com.beauty.vo.SetmealOverViewVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 工作台-营业数据
 */

@Service
public class WorkSpaceServiceImpl implements WorkSpaceService {

    @Autowired
    private WorkSpaceMapper workSpaceMapper;
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private SetmealMapper setmealMapper;

    /**
     * 营业额：当日已完成订单的总金额
     * 有效订单：当日已完成订单的数量
     * 订单完成率：有效订单数 / 总订单数
     * 平均客单价：营业额 / 有效订单数
     * 新增用户：当日新增用户的数量
     */
    @Override
    public BusinessDataVO getBusinessData(LocalDateTime begin, LocalDateTime end) {
        // 查询总订单数
        Map map = new HashMap<>();
        map.put("begin", begin);
        map.put("end", end);
        Integer totalOrderCount = orderMapper.countByMap(map);

        // 查询有效订单数
        map.put("status", Orders.COMPLETED);
        Integer validOrderCount = orderMapper.countByMap(map);

        // 营业额
        Double turnover = orderMapper.sumByMap(map);

        // 订单完成率 平均客单价
        Double orderCompletionRate = 0.0;
        Double unitPrice = 0.0;

        if (totalOrderCount != 0 && validOrderCount != 0) {
            //订单完成率
            orderCompletionRate = validOrderCount.doubleValue() / totalOrderCount;
            //平均客单价
            unitPrice = turnover / validOrderCount;

        }
        // 新增用户数
        Integer newUsers = userMapper.countByMap(map);
        // 返回
        return BusinessDataVO.builder()
                .turnover(turnover)
                .validOrderCount(validOrderCount)
                .orderCompletionRate(orderCompletionRate)
                .unitPrice(unitPrice)
                .newUsers(newUsers)
                .build();

    }
    /**
     * 工作台订单数据查询
     *
     * @return
     */

    @Override
    public OrderOverViewVO getOrderOverView() {
        HashMap map = new HashMap();
        map.put("begin", LocalDateTime.now().with(LocalTime.MIN));
        map.put("status", Orders.TO_BE_CONFIRMED);
        // 待接单
        Integer waitingOrders = orderMapper.countByMap(map);
        // 待派单
        map.put("status", Orders.CONFIRMED);
        Integer deliveredOrders = orderMapper.countByMap(map);
        // 已完成
        map.put("status", Orders.COMPLETED);
        Integer completedOrders = orderMapper.countByMap(map);
        // 已取消
        map.put("status", Orders.CANCELLED);
        Integer cancelledOrders = orderMapper.countByMap(map);
        //全部订单
        map.put("status", null);
        Integer allOrders = orderMapper.countByMap(map);
        return OrderOverViewVO.builder()
                .waitingOrders(waitingOrders)
                .deliveredOrders(deliveredOrders)
                .completedOrders(completedOrders)
                .cancelledOrders(cancelledOrders)
                .allOrders(allOrders)
                .build();

    }

    /**
     * 工作台菜品数据查询
     *
     * @return
     */
    @Override
    public DishOverViewVO getDishOverView() {
        HashMap map = new HashMap();
        // 查询待售的菜品
        map.put("status", StatusConstant.ENABLE);
        Integer sold = dishMapper.countByMap(map);
        // 查询停售的菜品
        map.put("status", StatusConstant.DISABLE);
        Integer discontinued = dishMapper.countByMap(map);
        return DishOverViewVO.builder()
                .sold(sold)
                .discontinued(discontinued)
                .build();

    }
    /**
     * 工作台套餐数据查询
     *
     * @return
     */
    @Override
    public DishOverViewVO getSetmealOverView() {
        Map map = new HashMap();
        // 查询待售的套餐
        map.put("status", StatusConstant.ENABLE);
        Integer sold = setmealMapper.countByMap(map);
        // 停售的套餐
        map.put("status", StatusConstant.DISABLE);
        Integer discontinued = setmealMapper.countByMap(map);
        return DishOverViewVO.builder()
                .sold(sold)
                .discontinued(discontinued)
                .build();

    }

}
