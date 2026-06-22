package org.example.demo1.interceptor;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;
import org.example.demo1.dto.UserDTO;
import org.example.demo1.utils.RedisConstants;
import org.example.demo1.utils.UserHolder;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-13
 * @Description: 用户登录token刷新拦截器
 */

@Component
@RequiredArgsConstructor
public class RefreshTokenInterceptor implements HandlerInterceptor {
    private final StringRedisTemplate redisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("authorization");
        if (StrUtil.isBlank(token)) {
            return true;
        }

        Map<Object, Object> map = redisTemplate.opsForHash().entries(RedisConstants.USER_TOKEN + token);
        if (map.isEmpty()) {
            return true;
        }

        UserDTO userDTO = BeanUtil.mapToBean(map, UserDTO.class, false);
        UserHolder.set(userDTO);
        redisTemplate.expire(RedisConstants.USER_TOKEN, RedisConstants.LOGIN_USER_TTL, TimeUnit.HOURS);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        UserHolder.remove();
    }
}
