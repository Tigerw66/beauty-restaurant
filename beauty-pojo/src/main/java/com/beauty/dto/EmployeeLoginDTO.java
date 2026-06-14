package com.beauty.dto;



import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "用户登录信息")
public class EmployeeLoginDTO implements Serializable {

    @Schema(description = "用户账号", example = "笑呵呵", required = true)
    private String username;

    @Schema(description = "用户密码", example = "123456", required = true)
    private String password;

}
