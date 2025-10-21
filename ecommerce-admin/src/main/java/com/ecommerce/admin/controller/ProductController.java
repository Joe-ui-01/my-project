package com.ecommerce.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.admin.entity.Product;
import com.ecommerce.admin.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 商品管理控制器
 */
@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductMapper productMapper;

    /**
     * 获取商品列表
     */
    @GetMapping("/list")
    public Map<String, Object> getProductList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword) {
        
        Page<Product> pageParam = new Page<>(page, size);
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            queryWrapper.like("name", keyword)
                       .or()
                       .like("description", keyword);
        }
        
        Page<Product> productPage = productMapper.selectPage(pageParam, queryWrapper);
        
        Map<String, Object> result = new HashMap<>();
        result.put("records", productPage.getRecords());
        result.put("total", productPage.getTotal());
        result.put("current", productPage.getCurrent());
        result.put("size", productPage.getSize());
        result.put("pages", productPage.getPages());
        
        return result;
    }

    /**
     * 根据ID获取商品信息
     */
    @GetMapping("/{id}")
    public Map<String, Object> getProductById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        Product product = productMapper.selectById(id);
        if (product != null) {
            result.put("success", true);
            result.put("data", product);
        } else {
            result.put("success", false);
            result.put("message", "商品不存在");
        }
        return result;
    }

    /**
     * 创建商品
     */
    @PostMapping
    public Map<String, Object> createProduct(@RequestBody Product product) {
        Map<String, Object> result = new HashMap<>();
        try {
            productMapper.insert(product);
            result.put("success", true);
            result.put("message", "商品创建成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "商品创建失败：" + e.getMessage());
        }
        return result;
    }

    /**
     * 更新商品
     */
    @PutMapping("/{id}")
    public Map<String, Object> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Map<String, Object> result = new HashMap<>();
        try {
            product.setId(id);
            productMapper.updateById(product);
            result.put("success", true);
            result.put("message", "商品更新成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "商品更新失败：" + e.getMessage());
        }
        return result;
    }

    /**
     * 删除商品
     */
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteProduct(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            productMapper.deleteById(id);
            result.put("success", true);
            result.put("message", "商品删除成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "商品删除失败：" + e.getMessage());
        }
        return result;
    }
}
