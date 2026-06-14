package com.beauty.service;

import com.beauty.dto.CategoryDTO;
import com.beauty.dto.CategoryPageQueryDTO;
import com.beauty.entity.Category;
import com.beauty.result.PageResult;

import java.util.List;

/**
 * 分类业务接口
 */
public interface CategoryService {
    /**
     * 新增分类
     * @param categoryPageQueryDTO
     */
    PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);
    /**
     * 新增分类
     * @param categoryDTO
     */
    void add(CategoryDTO categoryDTO);
    /**
     * 删除分类
     * @param id
     */
    void delete(Long id);
    /**
     * 启用或禁用分类
     */
    void startOrStop(Integer status, Long id);
    /**
     * 修改分类
     * @param categoryDTO
     */
    void updateCategory(CategoryDTO categoryDTO);
    /**
     * 根据类型查询分类
     * @param type
     * @return
     */
    List<Category> list(Integer type);
    /**
     * 查询所有分类
     * @return
     */
    List<Category> categoryList();
}
