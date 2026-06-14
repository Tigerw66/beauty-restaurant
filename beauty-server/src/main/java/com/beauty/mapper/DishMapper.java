package com.beauty.mapper;

import com.beauty.dto.DishPageQueryDTO;
import com.beauty.entity.Dish;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 菜品管理
 */
@Mapper
public interface DishMapper {


    Integer countByMap(Map map) ;

    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */

    Page<Dish> pageQuery(DishPageQueryDTO dishPageQueryDTO);

    void updateDish(Dish dish);
    /**
     * 菜品批量删除
     * @param id
     */
    @Delete("delete from dish where id = #{id}")
    void deleteDish(Long id);
    /**
     * 添加菜品
     * @param dish
     */
    void add(Dish dish);
    /**
     * 根据分类id查询菜品
     * @param dish
     * @return
     */
    List<Dish> list(Dish dish);

    /**
     * 根据主键id查询菜品
     * @param id
     * @return
     */
    @Select("select * from dish where id = #{id}")
    Dish getById(Long id);
}
