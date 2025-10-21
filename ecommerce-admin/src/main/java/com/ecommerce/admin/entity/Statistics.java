package com.ecommerce.admin.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 统计数据实体类
 * 
 * @author admin
 * @since 2025-01-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("statistics")
public class Statistics extends BaseEntity {

    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 统计类型（daily-日统计，monthly-月统计，yearly-年统计）
     */
    private String statType;

    /**
     * 总用户数
     */
    private Integer totalUsers;

    /**
     * 新增用户数
     */
    private Integer newUsers;

    /**
     * 总订单数
     */
    private Integer totalOrders;

    /**
     * 新增订单数
     */
    private Integer newOrders;

    /**
     * 总销售额
     */
    private BigDecimal totalSales;

    /**
     * 日销售额
     */
    private BigDecimal dailySales;

    /**
     * 总商品数
     */
    private Integer totalProducts;

    /**
     * 活跃商品数
     */
    private Integer activeProducts;
}
