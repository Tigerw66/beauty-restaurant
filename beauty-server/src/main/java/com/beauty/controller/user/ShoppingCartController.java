package com.beauty.controller.user;

import com.beauty.context.BaseContext;
import com.beauty.dto.ShoppingCartDTO;
import com.beauty.entity.ShoppingCart;
import com.beauty.result.Result;
import com.beauty.service.ShoppingCartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/user/shoppingCart")
public class ShoppingCartController {
    /**
     * 购物车服务
     */
    @Autowired
    private ShoppingCartService shoppingCartService;

    @PostMapping("/add")
    public Result add(@RequestBody ShoppingCartDTO shoppingCartDTO) {
        log.info("添加购物车：{}", shoppingCartDTO);
        shoppingCartService.add(shoppingCartDTO);
        return Result.success();
    }

    /**
     * 查看购物车
     *
     * @return
     */
    @GetMapping("/list")
    public Result<List<ShoppingCart>> list() {
        return Result.success(shoppingCartService.list());
    }

    /**
     * 清空购物车
     */
    @DeleteMapping("clean")
    public Result Delete() {
        Long userId = BaseContext.getCurrentId();
        shoppingCartService.delete(userId);
        return Result.success();
    }

}
