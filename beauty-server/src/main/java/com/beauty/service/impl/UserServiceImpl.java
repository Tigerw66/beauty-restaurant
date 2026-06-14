package com.beauty.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.beauty.constant.MessageConstant;
import com.beauty.dto.UserLoginDTO;
import com.beauty.entity.User;
import com.beauty.exception.LoginFailedException;
import com.beauty.mapper.UserMapper;
import com.beauty.properties.WeChatProperties;
import com.beauty.service.UserService;
import com.beauty.utils.HttpClientUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {
    //微信服务接口地址
    public static final String WX_LOGIN = "https://api.weixin.qq.com/sns/jscode2session";

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private WeChatProperties weChatProperties;


    /**
     * 微信登录
     *
     * @param userLoginDTO
     * @return
     */
    @Override
    public User wxlogin(UserLoginDTO userLoginDTO) {
        //获取openid
        String openid = getOpenId(userLoginDTO.getCode());

        //判断openid是否为空
        if (openid == null) {
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }
        //查询是否存在此用户
        User user = userMapper.getByOpenId(openid);
        if (user == null) {
            //自动注册新用户到数据库
            User newUser = User.builder()
                    .openid(openid)
                    .createTime(LocalDateTime.now())
                    .build();
            userMapper.insert(newUser);
        }
        //返回用户信息
        return user;

    }

    /**
     * 获取微信openid
     *
     * @param code
     * @return
     */
    private String getOpenId(String code) {
        //获取微信openid
        HashMap<String, String> map = new HashMap<>();
        //微信公众号的登陆参数封装
        map.put("appid", weChatProperties.getAppid());
        map.put("secret", weChatProperties.getSecret());
        map.put("js_code", code);
        map.put("grant_type", "authorization_code");
        //发送请求
        String json = HttpClientUtil.doGet(WX_LOGIN, map);
        //解析结果
        JSONObject jsonObject = JSON.parseObject(json);
        //获取openid
        return jsonObject.getString("openid");
    }
}
