package com.beauty.service;

import com.beauty.dto.ShoppingCartDTO;
import com.beauty.entity.ShoppingCart;

import java.util.List;

public interface ShoppingCartService {
    /**
     * 添加购物车
     *
     * @param shoppingCartDTO
     */
    void add(ShoppingCartDTO shoppingCartDTO);
    /**
     * 查看购物车
     *
     * @return
     */
    List<ShoppingCart> list();
    /**
     * 清空购物车
     *
     * @param userId
     */
    void delete(Long userId);
}
