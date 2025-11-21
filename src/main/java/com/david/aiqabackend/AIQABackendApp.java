package com.david.aiqabackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 主類（項目啓動入口）
 *


 */
// todo 如需開啓 Redis，須移除 exclude 中的內容
@SpringBootApplication(exclude = {RedisAutoConfiguration.class})
@MapperScan("com.david.springbootinit.mapper")
@EnableScheduling
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
public class AIQABackendApp {

    public static void main(String[] args) {
        SpringApplication.run(AIQABackendApp.class, args);
    }

}
