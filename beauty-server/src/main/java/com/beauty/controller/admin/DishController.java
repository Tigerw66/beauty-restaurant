package com.beauty.controller.admin;

import com.beauty.dto.DishDTO;
import com.beauty.dto.DishPageQueryDTO;
import com.beauty.result.PageResult;
import com.beauty.result.Result;
import com.beauty.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Set;


/**
 * 菜品管理
 */
@RestController
@Slf4j
@RequestMapping("admin/dish")
public class DishController {
    @Autowired
    private DishService dishService;
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 菜品分页查询
     */
    @GetMapping("/page")
    public Result<PageResult> pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        log.info("菜品分页查询：{}", dishPageQueryDTO);
        PageResult pageResult = dishService.pageQuery(dishPageQueryDTO);

        return Result.success(pageResult);
    }

    /**
     * 新增菜品
     */
    @PostMapping
    public Result addDish(@RequestBody DishDTO dishDTO) {
        log.info("添加菜品：{}", dishDTO);
        dishService.addDish(dishDTO);
        //删除缓存数据 精准删除
        String key = "dish_" + dishDTO.getCategoryId();
        clearCache(key);
        return Result.success();
    }

    /**
     * 修改菜品
     */
    @PutMapping
    public Result updateDish(@RequestBody DishDTO dishDTO) {
        log.info("修改菜品：{}", dishDTO);
        dishService.updateDish(dishDTO);
        //删除缓存数据 模糊删除 删除所有以dish_开头的缓存

        clearCache("dish_*");
        return Result.success();
    }

    /**
     * 菜品状态修改
     */
    @PostMapping("/status/{id}/{status}")
    public Result startOrStop(@PathVariable Long id, @PathVariable Integer status) {
        log.info("菜品状态修改：{},{}", id, status);
        dishService.startOrStop(id, status);
        //删除缓存数据 模糊删除 删除所有以dish_开头的缓存
        clearCache("dish_*");
        return Result.success();
    }

    /**
     * 删除菜品
     */
    @DeleteMapping("{id}")
    public Result deleteDish(@PathVariable Long id) {
        log.info("删除菜品：{}", id);
        dishService.deleteDish(id);
        //删除缓存数据 模糊删除 删除所有以dish_开头的缓存
        clearCache("dish_*");
        return Result.success();
    }

    /**
     * 批量删除菜品
     */
    @DeleteMapping("/delete")
    public Result deleteBySelectedDishes(@RequestBody List<Long> ids) {
        log.info("批量删除菜品：{}", ids);
        //dishService.deleteBySelectedDish(ids);

        //删除缓存数据 模糊删除 删除所有以dish_开头的缓存
        clearCache("dish_*");
        return Result.success();
    }

    private void clearCache(String pattern) {
        //先查询出键值，再删除
        Set keys = redisTemplate.keys(pattern);
        redisTemplate.delete(keys);
    }


}
