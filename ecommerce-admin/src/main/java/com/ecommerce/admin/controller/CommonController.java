package com.ecommerce.admin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 通用接口控制器
 * 
 * @author admin
 * @since 2025-01-20
 */
@RestController
@RequestMapping("/common")
public class CommonController {

    /**
     * 获取首页统计数据
     */
    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardData() {
        Map<String, Object> result = new HashMap<>();
        
        // 模拟数据，实际应该从数据库查询
        result.put("totalUsers", 8942);
        result.put("newUsers", 89);
        result.put("totalOrders", 1284);
        result.put("newOrders", 45);
        result.put("totalSales", 238900.00);
        result.put("dailySales", 12345.00);
        result.put("totalProducts", 1256);
        result.put("activeProducts", 1233);
        
        return result;
    }

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("message", "智能电商统计平台运行正常");
        result.put("timestamp", System.currentTimeMillis());
        return result;
    }
}
