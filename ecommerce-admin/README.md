# 智能电商统计平台后端

基于 Spring Boot 2.7.18 + MyBatis Plus + MySQL 8.0 构建的智能电商统计平台后端服务。

## 技术栈

- **框架**: Spring Boot 2.7.18
- **数据库**: MySQL 8.0.43
- **ORM**: MyBatis Plus 3.5.3.1
- **连接池**: Druid 1.2.20
- **工具类**: Hutool 5.8.22
- **JSON**: FastJSON 2.0.43
- **Java版本**: 17.0.16

## 项目结构

```
ecommerce-admin/
├── src/main/java/com/ecommerce/admin/
│   ├── config/                 # 配置类
│   │   ├── MybatisPlusConfig.java
│   │   └── WebConfig.java
│   ├── controller/             # 控制器层
│   │   ├── CommonController.java
│   │   ├── UserController.java
│   │   ├── ProductController.java
│   │   └── OrderController.java
│   ├── entity/                 # 实体类
│   │   ├── BaseEntity.java
│   │   ├── SysUser.java
│   │   ├── Product.java
│   │   ├── Order.java
│   │   └── Statistics.java
│   ├── mapper/                 # Mapper接口
│   │   ├── SysUserMapper.java
│   │   ├── ProductMapper.java
│   │   ├── OrderMapper.java
│   │   └── StatisticsMapper.java
│   └── EcommerceAdminApplication.java  # 启动类
├── src/main/resources/
│   ├── application.yml         # 配置文件
│   └── sql/
│       └── init.sql           # 数据库初始化脚本
├── pom.xml                    # Maven配置
└── README.md                  # 项目说明
```

## 数据库配置

### 1. 创建数据库

```sql
-- 执行 src/main/resources/sql/init.sql 脚本
-- 或手动创建数据库
CREATE DATABASE ecommerce_stats DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 数据库连接信息

- **数据库**: ecommerce_stats
- **主机**: localhost:3306
- **用户名**: root
- **密码**: 132500

## 快速开始

### 1. 环境要求

- JDK 17.0.16+
- Maven 3.6+
- MySQL 8.0.43+

### 2. 启动步骤

1. **导入数据库**:
   ```bash
   mysql -u root -p132500 < src/main/resources/sql/init.sql
   ```

2. **编译项目**:
   ```bash
   mvn clean compile
   ```

3. **启动应用**:
   ```bash
   mvn spring-boot:run
   ```

4. **访问应用**:
   - 服务地址: http://localhost:8081/api
   - 健康检查: http://localhost:8081/api/common/health
   - Druid监控: http://localhost:8081/api/druid/ (admin/admin123)

## API接口

### 通用接口

- `GET /api/common/health` - 健康检查
- `GET /api/common/dashboard` - 获取首页统计数据

### 用户管理

- `GET /api/user/list` - 获取用户列表
- `GET /api/user/{id}` - 获取用户详情
- `POST /api/user` - 创建用户
- `PUT /api/user/{id}` - 更新用户
- `DELETE /api/user/{id}` - 删除用户

### 商品管理

- `GET /api/product/list` - 获取商品列表
- `GET /api/product/{id}` - 获取商品详情
- `POST /api/product` - 创建商品
- `PUT /api/product/{id}` - 更新商品
- `DELETE /api/product/{id}` - 删除商品

### 订单管理

- `GET /api/order/list` - 获取订单列表
- `GET /api/order/{id}` - 获取订单详情
- `PUT /api/order/{id}/status` - 更新订单状态
- `DELETE /api/order/{id}` - 删除订单

## 数据库表结构

### 主要表

- `sys_user` - 用户表
- `product` - 商品表
- `product_category` - 商品分类表
- `order` - 订单表
- `order_item` - 订单商品表
- `statistics` - 统计数据表

## 开发说明

1. **实体类**: 继承 `BaseEntity` 获得通用字段
2. **Mapper**: 继承 `BaseMapper<T>` 获得基础CRUD操作
3. **分页**: 使用 MyBatis Plus 分页插件
4. **跨域**: 已配置允许前端跨域访问
5. **监控**: 集成 Druid 数据库连接池监控

## 注意事项

- 确保 MySQL 服务已启动
- 确保数据库用户权限正确
- 首次启动会自动创建表结构
- 默认管理员账号: admin/132500
