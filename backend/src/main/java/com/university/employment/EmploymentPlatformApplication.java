package com.university.employment;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 高校智慧就业大数据分析服务平台启动类
 */
@SpringBootApplication
@MapperScan("com.university.employment.mapper")
public class EmploymentPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmploymentPlatformApplication.class, args);
    }
}

