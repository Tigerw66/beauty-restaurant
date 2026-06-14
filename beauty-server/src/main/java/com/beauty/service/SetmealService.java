package com.beauty.service;

import com.beauty.dto.SetmealDTO;
import com.beauty.dto.SetmealPageQueryDTO;
import com.beauty.entity.Setmeal;
import com.beauty.result.PageResult;
import com.beauty.vo.DishItemVO;

import java.util.List;

public interface SetmealService {
    PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);
    /**
     * 新增套餐
     * @param setmealDTO
     */
    void addSetmeal(SetmealDTO setmealDTO);
    /**
     * 修改套餐
     * @param setmealDTO
     */
    void updateSetmeal(SetmealDTO setmealDTO);
    /**
     * 删除套餐
     * @param id
     */
    void deleteById(Long id);
    /**
     * 套餐起售停售
     * @param id
     * @param status
     */
    void startOrStop(Long id, Integer status);

    /**
     * 根据条件查询套餐列表
     * @param setmeal 查询条件
     * @return 套餐列表
     */
    List<Setmeal> list(Setmeal setmeal);

    List<DishItemVO> getDishItemById(Long id);
}
