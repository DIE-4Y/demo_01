package org.example.demo1.utils;

import org.example.demo1.dto.UserDTO;

/**
 * 详细描述
 * @author DIE-4Y
 * @date 2026/6/10
 **/

public class UserHolder {
    private static final ThreadLocal<UserDTO> holder = new ThreadLocal<>();

    /**
     * 设置用户
     * @param user
     * @return void
     * @author DIE-4Y
     * @date 2026/6/11
     **/
    public static void set(UserDTO user) {
        holder.set(user);
    }

    /**
     * 获取用户
     * @param
     * @return org.example.demo1.entity.po.User
     * @author DIE-4Y
     * @date 2026/6/11
     **/
    public static UserDTO get() {
        return holder.get();
    }

    /**
     * 移除用户
     * @param
     * @return void
     * @author DIE-4Y
     * @date 2026/6/11
     **/
    public static void remove() {
        holder.remove();
    }
}
