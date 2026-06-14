package com.beauty.service.impl;


import com.beauty.constant.StatusConstant;
import com.beauty.context.BaseContext;
import com.beauty.dto.DishDTO;
import com.beauty.dto.DishPageQueryDTO;
import com.beauty.entity.Dish;
import com.beauty.entity.DishFlavor;
import com.beauty.mapper.DishFlavorMapper;
import com.beauty.mapper.DishMapper;
import com.beauty.result.PageResult;
import com.beauty.service.DishService;
import com.beauty.vo.DishVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ValueRange;
import java.util.ArrayList;
import java.util.List;

/**
 * 菜品服务实现类
 */
@Service
@Slf4j
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private DishFlavorMapper dishFlavorMapper;

    @Override
    public PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        PageHelper.startPage(dishPageQueryDTO.getPage(), dishPageQueryDTO.getPageSize());
        Page<Dish> page = dishMapper.pageQuery(dishPageQueryDTO);
        long total = page.getTotal();
        List<Dish> records = page.getResult();
        return new PageResult(total, records);
    }

    /**
     * 启售停售
     *
     * @param status
     * @param id
     */
    @Override
    public void startOrStop(Long id, Integer status) {
        Dish dish = Dish.builder()
                .status(status)
                .id(id)
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        dishMapper.updateDish(dish);

    }

    @Override
    public void deleteDish(Long id) {
        dishMapper.deleteDish(id);
    }

    /**
     * 添加菜品
     *
     * @param dishDTO
     */
    @Override
    public void addDish(DishDTO dishDTO) {
        // 数据拷贝
        BeanUtils.copyProperties(dishDTO, new Dish());
        Dish dish = Dish.builder()
                .name(dishDTO.getName())
                .price(dishDTO.getPrice())
                .image(dishDTO.getImage())
                .categoryId(dishDTO.getCategoryId())
                .status(StatusConstant.DISABLE)
                .description(dishDTO.getDescription())
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .createUser(BaseContext.getCurrentId())
                .build();
        dishMapper.add(dish);


    }

    @Override
    public void updateDish(DishDTO dishDTO) {
        // 数据拷贝
        BeanUtils.copyProperties(dishDTO, new Dish());
        Dish dish = Dish.builder()
                .id(dishDTO.getId())
                .name(dishDTO.getName())
                .price(dishDTO.getPrice())
                .image(dishDTO.getImage())
                .categoryId(dishDTO.getCategoryId())
                .status(dishDTO.getStatus())
                .description(dishDTO.getDescription())
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        dishMapper.updateDish(dish);
    }

    @Override
    public List<DishVO> listWithFlavors(Dish dish) {

        List<Dish> dishList = dishMapper.list(dish);

        List<DishVO> dishVOList = new ArrayList<>();

        for (Dish d : dishList) {
            DishVO dishVO = new DishVO();
            BeanUtils.copyProperties(d, dishVO);

            //根据菜品id查询对应的口味
            List<DishFlavor> flavors = dishFlavorMapper.getByDishId(d.getId());

            dishVO.setFlavors(flavors);
            dishVOList.add(dishVO);
        }

        return dishVOList;
    }


}
