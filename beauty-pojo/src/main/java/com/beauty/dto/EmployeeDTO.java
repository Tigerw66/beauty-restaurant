package com.beauty.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "添加员工时传递的数据模型")
public class EmployeeDTO implements Serializable {

    @Schema(description = "主键值")
    private Long id;

    @Schema(description = "用户账号")
    private String username;

    @Schema(description = "用户姓名")
    private String name;

    @Schema(description = "用户手机号码")
    private String phone;

    @Schema(description = "用户性别")
    private String sex;

    @Schema(description = "用户身份证号码")
    private String idNumber;

}