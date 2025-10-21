@echo off
echo 智能电商统计平台数据库初始化脚本
echo ================================

echo 正在连接MySQL数据库...
echo 请确保MySQL服务已启动，用户名：root，密码：132500

mysql -u root -p132500 -e "CREATE DATABASE IF NOT EXISTS ecommerce_stats DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

if %errorlevel% neq 0 (
    echo 错误：无法连接到MySQL数据库
    echo 请检查：
    echo 1. MySQL服务是否已启动
    echo 2. 用户名和密码是否正确
    echo 3. MySQL是否已安装
    pause
    exit /b 1
)

echo 数据库创建成功！
echo 正在导入表结构和初始数据...

mysql -u root -p132500 ecommerce_stats < src\main\resources\sql\init.sql

if %errorlevel% neq 0 (
    echo 错误：导入SQL脚本失败
    pause
    exit /b 1
)

echo 数据库初始化完成！
echo 数据库名：ecommerce_stats
echo 默认管理员账号：admin / 132500
echo.
echo 现在可以启动后端服务了
pause
