package com.beauty.service.impl;

import com.beauty.context.BaseContext;
import com.beauty.dto.ShoppingCartDTO;
import com.beauty.entity.Dish;
import com.beauty.entity.Setmeal;
import com.beauty.entity.ShoppingCart;
import com.beauty.mapper.DishMapper;
import com.beauty.mapper.SetmealMapper;
import com.beauty.mapper.ShoppingCartMapper;
import com.beauty.result.Result;
import com.beauty.service.ShoppingCartService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {

    @Autowired
    private ShoppingCartMapper shoppingCartMapper;
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private SetmealMapper setmealMapper;

    @Override
    /**
     * 添加购物车
     *
     * @param shoppingCartDTO
     */
    public void add(ShoppingCartDTO shoppingCartDTO) {

        //1.查询表格是否已存在
        ShoppingCart shoppingCart = new ShoppingCart();
        BeanUtils.copyProperties(shoppingCartDTO, shoppingCart);
        //获取用户 id
        Long userId = BaseContext.getCurrentId();
        shoppingCart.setUserId(userId);
        //查询是否存在
        List<ShoppingCart> list = shoppingCartMapper.list(shoppingCart);

        //2.存在，数量加1
        if (list != null && list.size() > 0) {
            ShoppingCart cart = list.get(0);
            //菜品加1后保存
            cart.setNumber(cart.getNumber() + 1);
            shoppingCartMapper.updateShoppingCart(cart);
        } else {
            //3.不存在，添加到购物车
            //判断是菜品还是套餐
            Long dishId = shoppingCartDTO.getDishId();
            //添加菜品购物车
            if (dishId != null) {
                Dish dish = dishMapper.getById(dishId);
                shoppingCart.setName(dish.getName());
                shoppingCart.setImage(dish.getImage());
                shoppingCart.setAmount(dish.getPrice());
            } else {
                //添加套餐购物车
                Long setmealId = shoppingCart.getSetmealId();
                Setmeal setmeal = setmealMapper.getById(setmealId);
                shoppingCart.setName(setmeal.getName());
                shoppingCart.setImage(setmeal.getImage());
                shoppingCart.setAmount(setmeal.getPrice());
            }
            //设置数量为1 添加创建时间
            shoppingCart.setNumber(1);
            shoppingCart.setCreateTime(LocalDateTime.now());
            shoppingCartMapper.add(shoppingCart);
        }

    }

    /**
     * 获取购物车列表
     *
     * @return
     */
    @Override
    public List<ShoppingCart> list() {
        //获取用户 id
        Long userId = BaseContext.getCurrentId();
        List<ShoppingCart> list = shoppingCartMapper.list(ShoppingCart.builder().userId(userId).build());
        return list;
    }
    /**
     * 清空购物车
     */
    @Override
    public void delete(Long userId) {
        shoppingCartMapper.delete(userId);
    }


}
