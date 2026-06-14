package com.beauty.controller.user;

import com.beauty.entity.Category;
import com.beauty.result.Result;
import com.beauty.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 分类
 */
@RestController("userCategoryController")
@RequestMapping("/user/category")
@Slf4j
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * 分类查询
     *
     * @return
     */
    @GetMapping("/list")
    //@Cacheable(cacheNames = "categoryCache", key = "#type")
    public Result<List<Category>> getCategoryList(Integer type) {
        log.info("分类查询");
        List<Category> list = categoryService.list(type);
        return Result.success(list);

    }

}
