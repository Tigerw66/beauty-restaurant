package com.beauty.service;

import com.beauty.dto.EmployeeDTO;
import com.beauty.dto.EmployeeLoginDTO;
import com.beauty.dto.EmployeePageQueryDTO;
import com.beauty.entity.Employee;
import com.beauty.result.PageResult;
import com.beauty.result.Result;

public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    void save(EmployeeDTO employeeDTO);

    /**
     * 分页查询
     * @param employeePageQueryDTO
     * @return
     */
    PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * 修改员工信息
     * @param employeeDTO
     *
     */
    void updateEmployee(EmployeeDTO employeeDTO);
    /**
     * 启用禁用员工账号
     * @param status
     * @param id
     */

    void startOrStop(Long id,Integer status);

   /**
     * 删除员工
     * @param id
     */
    void deleteEmployee(Long id);


    Employee getUserInfo();
    /**
     * 修改密码
     * @param
     */

    void updatePassword(String newPassword, Long id);

    void updateAvatar(String avatarUrl);
}
