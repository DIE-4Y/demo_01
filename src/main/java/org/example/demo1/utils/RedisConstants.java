package org.example.demo1.utils;


/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-10
 * @Description: Redis常量
 */

public class RedisConstants {
    public static final String LOGIN_CODE_KEY = "login:code:";
    public static final Long LOGIN_CODE_TTL = 5L;
    public static final Long LOGIN_USER_TTL = 10L;
    public static final String USER_TOKEN = "user:token:";
    public static final String PRODUCT_STOCK_NUM = "product:stock:";
    public static final String ORDER_LOCKED = "lock:order:";
}
