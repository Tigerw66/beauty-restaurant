package com.beauty.service.impl;

import com.beauty.constant.MessageConstant;
import com.beauty.constant.PasswordConstant;
import com.beauty.constant.StatusConstant;
import com.beauty.context.BaseContext;
import com.beauty.dto.EmployeeDTO;
import com.beauty.dto.EmployeeLoginDTO;
import com.beauty.dto.EmployeePageQueryDTO;
import com.beauty.entity.Employee;
import com.beauty.exception.AccountLockedException;
import com.beauty.exception.AccountNotFoundException;
import com.beauty.exception.PasswordErrorException;
import com.beauty.mapper.EmployeeMapper;
import com.beauty.result.PageResult;
import com.beauty.result.Result;
import com.beauty.service.EmployeeService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    /**
     * 员工登录
     *
     * @param employeeLoginDTO
     * @return
     */
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Employee employee = employeeMapper.getByUsername(username);

        //2、处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (employee == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        //使用MD5加密算法对密码加密
        password = DigestUtils.md5DigestAsHex(password.getBytes());

        //密码比对
        // TODO 后期需要进行md5加密，然后再进行比对
        if (!password.equals(employee.getPassword())) {
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        if (employee.getStatus() == StatusConstant.DISABLE) {
            //账号被锁定
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //3. 返回实体对象
        return employee;
    }

    /**
     * 新增员工
     *
     * @param employeeDTO
     */
    @Override
    public void save(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        //拷贝
        BeanUtils.copyProperties(employeeDTO, employee);

        //明文密码加密
        employee.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));

        //设置账号状态--默认是启用状态
        employee.setStatus(StatusConstant.ENABLE);

        //设置创建时间
        employee.setCreateTime(LocalDateTime.now());

        //设置更新时间
        employee.setUpdateTime(LocalDateTime.now());

        //JL 从线程获取当前登录用户ID
        employee.setCreateUser(BaseContext.getCurrentId());
        employee.setUpdateUser(BaseContext.getCurrentId());
        //保存员工数据
        employeeMapper.insert(employee);

    }

    /**
     * 员工分页查询
     *
     * @param employeePageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO) {
        PageHelper.startPage(employeePageQueryDTO.getPage(), employeePageQueryDTO.getPageSize());
        Page<Employee> page = employeeMapper.pageQuery(employeePageQueryDTO);

        long total = page.getTotal();
        List<Employee> records = page.getResult();

        return new PageResult(total, records);
    }

    /**
     * 修改员工信息
     *
     * @param employeeDTO
     */

    @Override
    public void updateEmployee(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        //拷贝数据
        BeanUtils.copyProperties(employeeDTO, employee);
        employee.setUpdateTime(LocalDateTime.now());
        employee.setUpdateUser(BaseContext.getCurrentId());
        employeeMapper.updateEmployee(employee);


    }

    /**
     * 启用禁用员工账号
     *
     * @param status
     * @param id
     */
    @Override
    public void startOrStop(Long id, Integer status) {
        //状态判断后修改
        status = status == 1 ? StatusConstant.DISABLE : StatusConstant.ENABLE;
        Employee employee = Employee.builder()
                .status(status)
                .id(id)
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        employeeMapper.updateEmployee(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeMapper.deleteEmployee(id);
    }

    @Override
    public Employee getUserInfo() {
        //BaseContext.getCurrentId();
        Employee employee = employeeMapper.getUserInfo(BaseContext.getCurrentId());
        return employee;
    }

    /**
     * 修改密码
     *
     * @param newPassword
     * @param id
     */
    @Override
    public void updatePassword(String newPassword, Long id) {

/*        newPassword = DigestUtils.md5DigestAsHex(newPassword.getBytes());
        employeeMapper.updatePassword(newPassword,id);*/
        Employee employee = Employee.builder()
                .password(DigestUtils.md5DigestAsHex(newPassword.getBytes()))
                .id(id)
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        employeeMapper.updateEmployee(employee);

    }

    @Override
    public void updateAvatar(String avatarUrl) {
        //employeeMapper.updateAvatar(avatarUrl,BaseContext.getCurrentId());
        Employee employee = Employee.builder()
                .userPic(avatarUrl)
                .id(BaseContext.getCurrentId())
                .updateTime(LocalDateTime.now())
                .updateUser(BaseContext.getCurrentId())
                .build();
        employeeMapper.updateEmployee(employee);


    }
}
