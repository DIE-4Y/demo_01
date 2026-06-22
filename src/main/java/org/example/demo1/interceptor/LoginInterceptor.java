package org.example.demo1.interceptor;


import org.example.demo1.dto.UserDTO;
import org.example.demo1.utils.UserHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-13
 * @Description: 登录拦截器
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

    /**
     * 登录拦截，查看是否登录
     * @author DIE-4Y
     * @date 2026/6/13
     **/
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        UserDTO userDTO = UserHolder.get();
        if (userDTO == null) {
            response.setStatus(401);
        }
        return true;
    }
}
