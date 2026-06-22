package org.example.demo1.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.demo1.dto.LoginFormDTO;
import org.example.demo1.dto.Result;
import org.example.demo1.po.User;

/**
 * 用户服务类
 * @author DIE-4Y
 * @date 2026/6/10
 **/
public interface IUserService extends IService<User> {
    Result login(LoginFormDTO loginForm);

    Result sendCode(String phone);
}
