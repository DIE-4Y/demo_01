package org.example.demo1.config;


import cn.hutool.core.lang.Snowflake;
import lombok.RequiredArgsConstructor;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: DIE-4Y
 * @CreateTime: 2026-06-14
 * @Description: redisson配置类
 */

@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(RedisProperties.class)
public class RedissonConfig {

    private final RedisProperties redisProperties;

    @Bean
    public RedissonClient redissonClient() {
        Config config = new Config();
        String redisAddress = "redis://" + redisProperties.getHost() + ":" + redisProperties.getPort();
        config.useSingleServer().setAddress(redisAddress).setPassword(redisProperties.getPassword());

        return Redisson.create(config);
    }

    @Bean
    public Snowflake snowflake() {
        return new Snowflake(1, 1);
    }

}
