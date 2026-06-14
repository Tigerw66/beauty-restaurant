package com.beauty.mapper;

import com.beauty.dto.EmployeeDTO;
import com.beauty.dto.EmployeePageQueryDTO;
import com.beauty.entity.Employee;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;

@Mapper
public interface EmployeeMapper {

    /**
     * 根据用户名查询员工
     * @param username
     * @return
     */
    @Select("select * from employee where username = #{username}")
    Employee getByUsername(String username);
    /**
     * 保存员工信息
     * @param employee
     */
    @Insert("insert into employee (username,name,password,phone,sex,id_number,status,create_time,update_time,create_user,update_user) " +
            "values " +
            "(#{username},#{name},#{password},#{phone},#{sex},#{idNumber},#{status},#{createTime},#{updateTime},#{createUser},#{updateUser})")

    void insert(Employee employee);

    Page<Employee> pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    void updateEmployee(Employee employee);

    @Delete("delete from employee where id = #{id}")
    void deleteEmployee(Long id);

    @Select("select * from employee where id = #{id}")
    Employee getUserInfo(Long id);

}