package org.example.demo1.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.demo1.dto.LoginFormDTO;
import org.example.demo1.dto.Result;
import org.example.demo1.service.IUserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 详细描述
 * @author DIE-4Y
 * @date 2026/6/10
 **/
@RestController
@Slf4j
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final IUserService IUserService;

    /**
     * 详细描述
     * @param loginForm 用户登录表单
     * @return org.example.demo1.dto.Result
     * @author DIE-4Y
     * @date 2026/6/12
     **/
    @PostMapping("/login")
    public Result login(@RequestBody LoginFormDTO loginForm) {
        return IUserService.login(loginForm);
    }

    /**
     * 发送验证码
     * @param phone
     * @return org.example.demo1.dto.Result
     * @author DIE-4Y
     * @date 2026/6/13
     **/
    @PostMapping("/sendCode")
    public Result sendCode(@RequestParam("phone") String phone) {
        return IUserService.sendCode(phone);
    }
}
