package com.beauty.controller.admin;


import com.beauty.dto.SetmealDTO;
import com.beauty.dto.SetmealPageQueryDTO;
import com.beauty.result.PageResult;
import com.beauty.result.Result;
import com.beauty.service.SetmealService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

/**
 * 套餐管理
 */
@RestController
@Slf4j
@RequestMapping("/admin/setmeal")
public class SetmealController {

    @Autowired
    private SetmealService setmealService;

    /**
     * 套餐分页查询
     */
    @GetMapping("/page")
    public Result<PageResult> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO) {
        log.info("分页查询：{}", setmealPageQueryDTO);
        PageResult pageResult = setmealService.pageQuery(setmealPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 新增套餐
     */
    @PostMapping()
    //精准清理缓存数据
    @CacheEvict(value = "setmealCache", key = "#setmealDTO.categoryId")
    public Result addSetmeal(@RequestBody SetmealDTO setmealDTO) {
        log.info("新增套餐：{}", setmealDTO);
        setmealService.addSetmeal(setmealDTO);
        return Result.success();

    }

    /**
     * 修改套餐
     */
    @PutMapping()
    //缓存清空
    @CacheEvict(value = "setmealCache", allEntries = true)
    public Result updateSetmeal(@RequestBody SetmealDTO setmealDTO) {
        log.info("修改套餐：{}", setmealDTO);
        setmealService.updateSetmeal(setmealDTO);
        return Result.success();
    }

    /**
     * 根据Iid删除套餐
     */
    @DeleteMapping("{id}")
    //缓存清空
    @CacheEvict(value = "setmealCache", allEntries = true)
    public Result deleteById(@PathVariable Long id) {
        log.info("删除套餐：{}", id);
        setmealService.deleteById(id);
        return Result.success();
    }

    /**
     * 启用或禁用套餐
     */
    @PostMapping("/status/{id}/{status}")
    //缓存清空
    @CacheEvict(value = "setmealCache", allEntries = true)
    public Result startOrStop(@PathVariable Long id, @PathVariable Integer status) {
        log.info("启用或禁用套餐：{}", id);
        setmealService.startOrStop(id, status);
        return Result.success();
    }


}
