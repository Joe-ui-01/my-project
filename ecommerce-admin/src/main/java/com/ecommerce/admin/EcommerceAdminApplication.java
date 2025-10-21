package com.ecommerce.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 智能电商统计平台启动类
 * 
 * @author admin
 * @since 2025-01-20
 */
@SpringBootApplication
@MapperScan("com.ecommerce.admin.mapper")
public class EcommerceAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceAdminApplication.class, args);
        System.out.println("智能电商统计平台启动成功！");
    }
}
