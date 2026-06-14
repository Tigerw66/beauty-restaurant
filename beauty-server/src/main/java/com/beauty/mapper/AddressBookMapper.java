package com.beauty.mapper;

import com.beauty.entity.AddressBook;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AddressBookMapper {
    // 查询地址表
    List<AddressBook> list(AddressBook addressBook);

    // 添加地址表
    void add(AddressBook addressBook);

    // 修改地址表
    void update(AddressBook addressBook);

    // 查询ID地址表
    @Select("select * from address_book where id = #{id}")
    AddressBook getById(Long id);

    //根据userId修改默认地址
    @Update("update address_book set is_default =#{isDefault} where user_id = #{userId}")
    void updateIsDefaultByUserId(AddressBook addressBook);

    // 根据id删除地址表
    @Delete("delete from address_book where id = #{id}")
    void deleteById(Long id);
}
