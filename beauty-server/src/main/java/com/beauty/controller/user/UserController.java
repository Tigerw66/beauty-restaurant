package com.beauty.controller.user;

import com.beauty.constant.JwtClaimsConstant;
import com.beauty.dto.UserLoginDTO;
import com.beauty.entity.User;
import com.beauty.properties.JwtProperties;
import com.beauty.result.Result;
import com.beauty.service.UserService;
import com.beauty.utils.JwtUtil;
import com.beauty.vo.UserLoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController()
@Slf4j
@RequestMapping("/user/user")
public class UserController {
    private static final String KEY = "SHOP_STATUS";
    @Autowired
    private UserService userService;
    @Autowired
    private JwtProperties jwtProperties;


    @Autowired
    private RedisTemplate redisTemplate;


    @PostMapping("/login")
    public Result<UserLoginVO> Login(@RequestBody UserLoginDTO userLoginDTO) {

        log.info("用户登录：{}", userLoginDTO);
        //微信登录
        User user = userService.wxlogin(userLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.USER_ID, user.getId());
        claims.put(JwtClaimsConstant.OPEN_ID, user.getOpenid());

        String token = JwtUtil.createJWT(
                jwtProperties.getUserSecretKey(),
                jwtProperties.getUserTtl(),
                claims);

        UserLoginVO employeeLoginVO = UserLoginVO.builder()
                .id(user.getId())
                .openid(user.getOpenid())
                .token(token)
                .build();
        log.info("生成jwt令牌：{}", token);

        return Result.success(employeeLoginVO);
    }

    /**
     * 获取店铺状态
     *
     * @return
     */
    //JL TODO : 获取店铺状态未测试成功，故障未定位到 后续需要继续排查
    @GetMapping("/user/shop/status")
    public Result<Integer> getStatus() {
        //String status = (String) redisTemplate.opsForValue().get(KEY);
        log.info("获取店铺状态");
        Integer status = (Integer) redisTemplate.opsForValue().get(KEY);
        return Result.success(status);
    }
}
