@echo off
echo 智能电商统计平台后端启动脚本
echo ================================

echo 检查Java环境...
java -version
if %errorlevel% neq 0 (
    echo 错误：未找到Java环境，请确保已安装JDK 17+
    pause
    exit /b 1
)

echo 检查Maven环境...
mvn -version
if %errorlevel% neq 0 (
    echo 错误：未找到Maven环境，请确保已安装Maven 3.6+
    pause
    exit /b 1
)

echo 编译项目...
mvn clean compile
if %errorlevel% neq 0 (
    echo 错误：项目编译失败
    pause
    exit /b 1
)

echo 启动应用...
echo 服务将在 http://localhost:8081/api 启动
echo 按 Ctrl+C 停止服务
mvn spring-boot:run

pause
