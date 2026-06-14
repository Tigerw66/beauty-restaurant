package com.beauty.service;

import com.beauty.dto.UserLoginDTO;
import com.beauty.entity.User;

/**
 * 用户服务接口
 */
public interface UserService {

    User wxlogin(UserLoginDTO userLoginDTO);
}
