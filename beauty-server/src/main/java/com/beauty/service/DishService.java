package com.beauty.service;

import com.beauty.dto.DishDTO;
import com.beauty.dto.DishPageQueryDTO;
import com.beauty.entity.Dish;
import com.beauty.result.PageResult;
import com.beauty.vo.DishVO;

import java.util.List;

public interface DishService {
    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);
    /**
     * 菜品售卖状态修改
     * @param status
     */
    void startOrStop(Long id,Integer status);
    /**
     * 删除菜品
     * @param id
     */
    void deleteDish(Long id);
    /**
     * 添加菜品
     * @param dishDTO
     */
    void addDish(DishDTO dishDTO);
    /**
     * 修改菜品
     * @param dishDTO
     */
    void updateDish(DishDTO dishDTO);
    /**
     * 根据分类id查询菜品选项
     * @param dish
     * @return
     */
    List<DishVO> listWithFlavors(Dish dish);
}
