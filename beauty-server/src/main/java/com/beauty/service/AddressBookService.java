package com.beauty.service;

import com.beauty.entity.AddressBook;

import java.util.List;
/**
 * 地址簿服务接口
 */
public interface AddressBookService {
    /**
     * 查询地址簿
     *
     * @param addressBook
     * @return
     */
    List<AddressBook> list(AddressBook addressBook);
    /**
     * 新增地址簿
     *
     * @param addressBook
     */
    void add(AddressBook addressBook);
    /**
     * 修改地址簿
     *
     * @param addressBook
     */
    void update(AddressBook addressBook);

    /**
     * 根据id查询地址簿
     *
     * @param id
     * @return
     */
    AddressBook getById(Long id);

    /**
     * 设置默认地址簿
     *
     * @param addressBook
     */
    void setDefault(AddressBook addressBook);

    /**
     * 删除地址簿
     *
     * @param id
     */
    void deleteById(Long id);
}
