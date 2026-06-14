package com.beauty.service.impl;

import com.beauty.constant.StatusConstant;
import com.beauty.context.BaseContext;
import com.beauty.dto.SetmealDTO;
import com.beauty.dto.SetmealPageQueryDTO;
import com.beauty.entity.Setmeal;
import com.beauty.mapper.SetmealMapper;
import com.beauty.result.PageResult;
import com.beauty.service.SetmealService;
import com.beauty.vo.DishItemVO;
import com.github.pagehelper.Constant;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SetmealServicerImpl implements SetmealService {

    @Autowired
    private SetmealMapper setmealMapper;

    @Override
    public PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO) {
        PageHelper.startPage(setmealPageQueryDTO.getPage(), setmealPageQueryDTO.getPageSize());
        Page<Setmeal> page = setmealMapper.pageQuery(setmealPageQueryDTO);
        long total = page.getTotal();
        List<Setmeal> records = page.getResult();
        return new PageResult(total, records);

    }

    /**
     * 添加套餐
     *
     * @param setmealDTO
     */
    @Override
    public void addSetmeal(SetmealDTO setmealDTO) {
        Setmeal setmeal = Setmeal.builder()
                .name(setmealDTO.getName())
                .categoryId(setmealDTO.getCategoryId())
                .price(setmealDTO.getPrice())
                .image(setmealDTO.getImage())
                .status(StatusConstant.DISABLE)
                .description(setmealDTO.getDescription())
                .updateTime(LocalDateTime.now())
                .createTime(LocalDateTime.now())
                .createUser(BaseContext.getCurrentId())
                .updateUser(BaseContext.getCurrentId())
                .build();
        setmealMapper.add(setmeal);

    }

    /**
     * 修改套餐
     *
     * @param setmealDTO
     */
    @Override
    public void updateSetmeal(SetmealDTO setmealDTO) {
        Setmeal setmeal = Setmeal.builder()
                .id(setmealDTO.getId())
                .name(setmealDTO.getName())
                .categoryId(setmealDTO.getCategoryId())
                .price(setmealDTO.getPrice())
                .image(setmealDTO.getImage())
                .status(StatusConstant.DISABLE)
                .description(setmealDTO.getDescription())
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        setmealMapper.updateSetmeal(setmeal);

    }

    /**
     * 删除套餐
     *
     * @param id
     */
    @Override
    public void deleteById(Long id) {
        setmealMapper.deleteById(id);
    }

    @Override
    public void startOrStop(Long id, Integer status) {
        Setmeal setmeal = Setmeal.builder()
                .id(id)
                .status(status)
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        setmealMapper.updateSetmeal(setmeal);
    }

    @Override
    public List<Setmeal> list(Setmeal setmeal) {
        // 查询
        List<Setmeal> list = setmealMapper.list(setmeal);

        return list;
    }

    /**
     * 根据id查询菜品选项
     *
     * @param id
     * @return
     */
    @Override
    public List<DishItemVO> getDishItemById(Long id) {
        return setmealMapper.getDishItemBySetmealId(id);
    }


}
