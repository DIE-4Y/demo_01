package org.example.demo1.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-10
 * @Description: 登录信息表单
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginFormDTO {
    private String phone;
    private String code;
}

