package com.beauty.service;

import com.beauty.vo.BusinessDataVO;
import com.beauty.vo.DishOverViewVO;
import com.beauty.vo.OrderOverViewVO;

import java.time.LocalDateTime;

public interface WorkSpaceService {
     /**
     * 工作台今日数据查询
     * @return
     */
    BusinessDataVO getBusinessData(LocalDateTime begin, LocalDateTime end);
    /**
     * 工作台订单数据查询
     * @return
     */
    OrderOverViewVO getOrderOverView();
    /**
     * 工作台菜品数据查询
     * @return
     */
    DishOverViewVO getDishOverView();
     /**
     * 工作台套餐数据查询
     * @return
     */
    DishOverViewVO getSetmealOverView();
}
