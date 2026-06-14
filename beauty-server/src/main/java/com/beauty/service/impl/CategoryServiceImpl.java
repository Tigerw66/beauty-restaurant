package com.beauty.service.impl;

import com.beauty.constant.StatusConstant;
import com.beauty.context.BaseContext;
import com.beauty.dto.CategoryDTO;
import com.beauty.dto.CategoryPageQueryDTO;
import com.beauty.entity.Category;
import com.beauty.entity.Employee;
import com.beauty.mapper.CategoryMapper;
import com.beauty.result.PageResult;
import com.beauty.service.CategoryService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.beauty.service.CategoryService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
/**
 * 分类服务实现类
 */
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;
    /**
     * 分类分页查询
     * @param categoryPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO) {
        PageHelper.startPage(categoryPageQueryDTO.getPage(), categoryPageQueryDTO.getPageSize());
        Page<Category> page = categoryMapper.pageQuery(categoryPageQueryDTO);

        long total = page.getTotal();
        List<Category> records = page.getResult();

        return new PageResult(total, records);

    }
    /**
     * 新增分类
     * @param categoryDTO
     */
    @Override
    public void add(CategoryDTO categoryDTO) {
        //判断当前添加的分类是否为套餐并赋值 类型
        if (categoryDTO.getName().contains("套餐")){
            categoryDTO.setType(2);
        }else {
            categoryDTO.setType(1);
        }
        //创建对象
        Category category = Category.builder()
                .type(categoryDTO.getType())
                .name(categoryDTO.getName())
                .sort(categoryDTO.getSort())
                .status(StatusConstant.DISABLE)
                .createUser(BaseContext.getCurrentId())
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        categoryMapper.add(category);
    }
    /**
     * 删除分类
     * @param id
     */

    @Override
    public void delete(Long id) {
        categoryMapper.delete(id);

    }
    /**
     * 启用或禁用分类
     */
    @Override
    public void startOrStop(Integer status, Long id) {
        //判断状态
        status = status == 1 ? StatusConstant.DISABLE : StatusConstant.ENABLE;
        Category category = Category.builder()
                .id(id)
                .status(status)
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        categoryMapper.updateCategory( category);

    }

    @Override
    public void updateCategory(CategoryDTO categoryDTO) {

        Category category = Category.builder()
                .id(categoryDTO.getId())
                .type(categoryDTO.getType())
                .name(categoryDTO.getName())
                .sort(categoryDTO.getSort())
                //.status(categoryDTO.getStatus())
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        categoryMapper.updateCategory(category);

    }
    /**
     * 分类列表
     *
     * @param type
     * @return
     */
    @Override
    public List<Category> list(Integer type) {
        return categoryMapper.list(type);

    }
    /**
     * 查询分类数据
     *
     * @return
     */
    @Override
    public List<Category> categoryList() {
        return categoryMapper.categoryList();

    }

}
