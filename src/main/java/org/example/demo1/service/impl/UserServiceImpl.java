package org.example.demo1.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.demo1.dto.LoginFormDTO;
import org.example.demo1.dto.Result;
import org.example.demo1.dto.UserDTO;
import org.example.demo1.mapper.UserMapper;
import org.example.demo1.po.User;
import org.example.demo1.service.IUserService;
import org.example.demo1.utils.RedisConstants;
import org.example.demo1.utils.UserConstants;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-10
 * @Description: 用户服务类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
    private final UserMapper userMapper;
    private final StringRedisTemplate redisTemplate;

    /**
     * 详细描述
     * @param loginForm 登录信息表单
     * @return org.example.demo1.dto.Result
     * @author DIE-4Y
     * @date 2026/6/10
     **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result login(LoginFormDTO loginForm) {
        String phone = loginForm.getPhone();
        String code = loginForm.getCode();

        // redis验证码
        String s = redisTemplate.opsForValue().get(RedisConstants.LOGIN_CODE_KEY + phone);
        if (s == null || !s.equals(code)) {
            return Result.fail("验证码错误");
        }

        User user = query().eq("phone", phone).one();

        // 首次登录创建用户
        if (user == null) {
            user = new User().setPhone(phone).setNickName(UserConstants.UserNickName + phone);
            userMapper.create(user);
        }

        UserDTO userDTO = BeanUtil.toBean(user, UserDTO.class);

        String token = UUID.randomUUID().toString(true);
        String tokenName = RedisConstants.USER_TOKEN + token;

        // 由于缓存的key和value都是字符串，所以需要将userDTO转为map
        Map<String, Object> map = BeanUtil.beanToMap(userDTO, new HashMap<>(), CopyOptions.create()
                .setIgnoreNullValue(true)
                .setFieldValueEditor((key, value) -> value.toString()));
        redisTemplate.opsForHash().putAll(tokenName, map);
        redisTemplate.expire(tokenName, RedisConstants.LOGIN_USER_TTL, TimeUnit.HOURS);

        return Result.ok(token);
    }

    /**
     * 发送验证码
     * @param phone
     * @return org.example.demo1.dto.Result
     * @author DIE-4Y
     * @date 2026/6/13
     **/
    @Override
    public Result sendCode(String phone) {
        String code = RandomUtil.randomString(4);
        log.info("{}正在接受验证码:{}", phone, code);
        redisTemplate.opsForValue().set(RedisConstants.LOGIN_CODE_KEY + phone, code,
                RedisConstants.LOGIN_CODE_TTL, TimeUnit.MINUTES);
        return Result.ok(code);
    }
}
