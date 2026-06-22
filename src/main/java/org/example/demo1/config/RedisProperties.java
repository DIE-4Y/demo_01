package org.example.demo1.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-14
 * @Description: rediss配置读取类
 */

@Data
@ConfigurationProperties(prefix = "spring.redis")
public class RedisProperties {
    private String host;
    private Integer port;
    private String password;
    private Integer database;
    private Duration timeout;
}
