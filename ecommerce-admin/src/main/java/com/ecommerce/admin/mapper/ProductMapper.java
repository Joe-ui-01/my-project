package com.ecommerce.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecommerce.admin.entity.Product;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品Mapper接口
 * 
 * @author admin
 * @since 2025-01-20
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {

}
