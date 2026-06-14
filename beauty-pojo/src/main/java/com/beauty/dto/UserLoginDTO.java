package com.beauty.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 微信登录参数
 */
@Data
public class UserLoginDTO implements Serializable {
     private String code;
}
