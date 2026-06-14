package com.beauty.controller.user;

import com.beauty.constant.StatusConstant;
import com.beauty.entity.Dish;
import com.beauty.result.Result;
import com.beauty.service.DishService;
import com.beauty.vo.DishVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 用户端-用户菜品接口
 */
@RestController("userDishController")
@RequestMapping("/user/dish")
@Slf4j
public class DishController {
    @Autowired
    private DishService dishService;
    @Autowired
    private RedisTemplate redisTemplate;
    @GetMapping("/list")
    public Result<List<DishVO>> list(Long categoryId){
        log.info("查询菜品列表，分类id为：{}",categoryId);
        //创建查询键
        String key = "dish_" + categoryId;
        //查询缓存
        List<DishVO> list = (List<DishVO>)redisTemplate.opsForValue().get(key);
        if(list != null && list.size() > 0){
            //缓存中有数据直接返回
            return Result.success(list);
        }
        //缓存中没有数据，查询数据库
        Dish dish = new Dish();
        dish.setCategoryId(categoryId);
        dish.setStatus(StatusConstant.ENABLE);//查询起售中的菜品
        list = dishService.listWithFlavors(dish);
        //缓存数据
        redisTemplate.opsForValue().set(key,list);
        return Result.success(list);

    }


}
