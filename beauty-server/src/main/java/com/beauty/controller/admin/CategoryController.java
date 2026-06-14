package com.beauty.controller.admin;

import com.beauty.dto.CategoryDTO;
import com.beauty.dto.CategoryPageQueryDTO;
import com.beauty.result.PageResult;
import com.beauty.result.Result;
import com.beauty.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 分类管理
 */
@RestController("adminCategoryController")
@Slf4j
@RequestMapping("/admin/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    /**
     * 分类分页查询
     */

    @GetMapping("/page")
    public Result<PageResult> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO){

        log.info("分页查询：{}", categoryPageQueryDTO);
        PageResult pageResult = categoryService.pageQuery(categoryPageQueryDTO);
        return Result.success(pageResult);
    }
    /**
     * 添加分类
     */
    @PostMapping
    public Result add(@RequestBody CategoryDTO categoryDTO){
        log.info("添加分类：{}", categoryDTO);
        categoryService.add(categoryDTO);
        return Result.success();
    }
    /**
     * 修改分类
     */
    @PutMapping
    public Result<CategoryDTO> updateCategory(@RequestBody  CategoryDTO categoryDTO){
        log.info("修改分类：{}", categoryDTO);
        categoryService.updateCategory(categoryDTO);
        return Result.success();
    }
    /**
     * 删除分类
     */
    @DeleteMapping("/{id}")
    public Result deleteCategory(@PathVariable Long id){
        log.info("删除分类：{}", id);
        categoryService.delete(id);
        return Result.success();
    }
    /**
     * 启用或禁用分类
     */
    @PostMapping("/status/{id}/{status}")
    public Result startOrStop(@PathVariable Long id, @PathVariable Integer  status){
        log.info("启用或禁用分类：{},{}", status,id);
        categoryService.startOrStop(status, id);
        return Result.success();
    }
    /**
     * 菜品和套餐查询分类
     */
    @GetMapping("/list")
    public Result<List> categoryList(){

        List list = categoryService.categoryList();
        return Result.success(list);
    }

}
