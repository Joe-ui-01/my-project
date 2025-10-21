package com.ecommerce.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.admin.entity.Order;
import com.ecommerce.admin.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 订单管理控制器
 * 
 * @author admin
 * @since 2025-01-20
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderMapper orderMapper;

    /**
     * 获取订单列表
     */
    @GetMapping("/list")
    public Map<String, Object> getOrderList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        
        Page<Order> pageParam = new Page<>(page, size);
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            queryWrapper.like("order_no", keyword);
        }
        
        if (status != null) {
            queryWrapper.eq("status", status);
        }
        
        Page<Order> orderPage = orderMapper.selectPage(pageParam, queryWrapper);
        
        Map<String, Object> result = new HashMap<>();
        result.put("records", orderPage.getRecords());
        result.put("total", orderPage.getTotal());
        result.put("current", orderPage.getCurrent());
        result.put("size", orderPage.getSize());
        result.put("pages", orderPage.getPages());
        
        return result;
    }

    /**
     * 根据ID获取订单信息
     */
    @GetMapping("/{id}")
    public Map<String, Object> getOrderById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        Order order = orderMapper.selectById(id);
        if (order != null) {
            result.put("success", true);
            result.put("data", order);
        } else {
            result.put("success", false);
            result.put("message", "订单不存在");
        }
        return result;
    }

    /**
     * 更新订单状态
     */
    @PutMapping("/{id}/status")
    public Map<String, Object> updateOrderStatus(@PathVariable Long id, @RequestParam Integer status) {
        Map<String, Object> result = new HashMap<>();
        try {
            Order order = new Order();
            order.setId(id);
            order.setStatus(status);
            orderMapper.updateById(order);
            result.put("success", true);
            result.put("message", "订单状态更新成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "订单状态更新失败：" + e.getMessage());
        }
        return result;
    }

    /**
     * 删除订单
     */
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteOrder(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            orderMapper.deleteById(id);
            result.put("success", true);
            result.put("message", "订单删除成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "订单删除失败：" + e.getMessage());
        }
        return result;
    }
}
