package com.beauty.controller.admin;

import com.beauty.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

/**
 * 店铺状态
 */
@RestController("adminShopStatusController")
@Slf4j
@RequestMapping("/admin/shop")
public class ShopStatusController {

    private static final String KEY = "SHOP_STATUS";

    @Autowired
    private RedisTemplate  redisTemplate;

    @PutMapping("/{status}")
/*    public Result shopStatus(@PathVariable String status){

        log.info("设置店铺的状态：{}",status.equals("1")?"营业中":"打烊中");
        redisTemplate.opsForValue().set(KEY,status);

        return Result.success();
    }*/
    public Result shopStatus(@PathVariable Integer status){

        log.info("设置店铺的状态：{}",status==1 ? "营业中" : "打烊中");
        redisTemplate.opsForValue().set(KEY,status);

        return Result.success();
    }

    /**
     * 获取店铺状态
     * @return
     */
    @GetMapping()
    public Result getStatus(){
        //String status = (String) redisTemplate.opsForValue().get(KEY);
        Integer status = (Integer) redisTemplate.opsForValue().get(KEY);
        return Result.success(status);
    }
}
