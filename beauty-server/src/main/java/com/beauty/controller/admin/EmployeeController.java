package com.beauty.controller.admin;

import com.aliyuncs.exceptions.ClientException;
import com.beauty.constant.JwtClaimsConstant;
import com.beauty.context.BaseContext;
import com.beauty.dto.EmployeeDTO;
import com.beauty.dto.EmployeeLoginDTO;
import com.beauty.dto.EmployeePageQueryDTO;
import com.beauty.entity.Employee;
import com.beauty.properties.AliOssProperties;
import com.beauty.properties.JwtProperties;
import com.beauty.result.PageResult;
import com.beauty.result.Result;
import com.beauty.service.EmployeeService;
import com.beauty.utils.ALIOSSUtils;
import com.beauty.utils.JwtUtil;
import com.beauty.vo.EmployeeLoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.plugin.Plugin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
//@Api(tags = "员工登录相关接口")
@RestController
@RequestMapping("/admin/employee")
@Slf4j
@Tag(name = "用户登录相关接口管理", description = "用户登录相关接口管理")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;


    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
    @PostMapping("/login")
    @Operation(summary = "员工登录")
    @ApiResponse(responseCode = "200", description = "登录成功")
    @ApiResponse(responseCode = "400", description = "登录失败")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);
        log.info("登录id：{}", employee.getId());

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        claims.put(JwtClaimsConstant.USERNAME, employee.getUsername());

        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();
        log.info("生成jwt令牌：{}", token);

        return Result.success(employeeLoginVO);
    }

    /**
     * 退出
     *
     * @return
     */
    @PostMapping("/logout")
    @Operation(summary = "员工退出")
    public Result<String> logout() {
        return Result.success();
    }

    /**
     * 新增员工
     *
     * @param employeeDTO
     * @return
     */

    @PostMapping

    public Result save(@RequestBody EmployeeDTO employeeDTO) {
        log.info("新增员工：{}", employeeDTO);
        //调用service保存员工数据
        employeeService.save(employeeDTO);
        return Result.success();
    }

    /**
     * 分页查询
     *
     * @param employeePageQueryDTO
     * @return
     */
    @GetMapping("/page")
    public Result pageQuery(EmployeePageQueryDTO employeePageQueryDTO) {
        log.info("分页查询：{}", employeePageQueryDTO);
        PageResult pageResult = employeeService.pageQuery(employeePageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 修改员工信息
     *
     * @param employeeDTO
     * @return
     */
    @PutMapping()
    public Result updateEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("员工修改：{}", employeeDTO);
        employeeService.updateEmployee(employeeDTO);
        return Result.success();
    }

    /**
     * 启用禁用员工账号
     *
     * @param status
     * @param id
     * @return
     */
    //JL TODO :调整传参方式后已解决
    @PostMapping("/status/{id}/{status}")
    public Result startOrStop(@PathVariable Long id, @PathVariable Integer status) {
        log.info("员工状态：{}，员工id：{}", status, id);
        employeeService.startOrStop(id, status);
        return Result.success();
    }

    /**
     * 删除员工
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public Result deleteEmployee(@PathVariable Long id) {
        log.info("员工id：{}", id);
        employeeService.deleteEmployee(id);
        return Result.success();
    }

    /**
     * 获取用户信息
     *
     * @return
     */
    @GetMapping("/userInfo")
    public Result getUserInfo() {
        log.info("获取用户信息");
        Employee employee = employeeService.getUserInfo();
        return Result.success(employee);
    }

    /**
     * 修改密码
     *
     * @param map
     * @return
     */
    @PutMapping("editPassword")
    public Result updatePasswored(@RequestBody Map<String, String> map) {
        log.info("修改密码");
        log.info("接收到的参数: {}", map);
        //校验参数
        String oldPassword = map.get("oldPassword");
        String newPassword = map.get("newPassword");
        String rePassword = map.get("rePassword");
        //是否为空验证
        if (!StringUtils.hasLength(oldPassword) || !StringUtils.hasLength(newPassword) || !StringUtils.hasLength(rePassword)) {
            return Result.error("缺少必要的参数");
        }
        //原密码是否正确
        Employee employee = employeeService.getUserInfo();

        if (!DigestUtils.md5DigestAsHex(oldPassword.getBytes()).equals(employee.getPassword())) {
            return Result.error("原密码错误");
        }
        //新密码是否一致
        if (!newPassword.equals(rePassword)) {
            return Result.error("两次填写的密码不一致");
        }
        //修改密码
        employeeService.updatePassword(newPassword, employee.getId());

        return Result.success();
    }

    /**
     * 修改头像
     *
     * @param avatarUrl
     * @return
     */
    @PatchMapping("/updateAvatar")
    public Result updateAvatar(@RequestParam String avatarUrl) {
        log.info("修改头像");
        log.info("接收到的参数: {}", avatarUrl);

        employeeService.updateAvatar(avatarUrl);

        return Result.success();
    }


}