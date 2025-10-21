package com.ecommerce.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecommerce.admin.entity.Order;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单Mapper接口
 * 
 * @author admin
 * @since 2025-01-20
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

}
