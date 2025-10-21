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

echo 正在启动Spring Boot应用...
echo 服务将在 http://localhost:8081/api 启动
echo 按 Ctrl+C 停止服务
echo.

REM 设置JAVA_HOME（如果未设置）
if "%JAVA_HOME%"=="" (
    echo 警告：JAVA_HOME未设置，尝试自动检测...
    for /f "tokens=2*" %%i in ('reg query "HKEY_LOCAL_MACHINE\SOFTWARE\JavaSoft\JDK" /s /v "JavaHome" 2^>nul ^| findstr "JavaHome"') do (
        set JAVA_HOME=%%j
        goto :found_java
    )
    echo 错误：无法自动检测JAVA_HOME，请手动设置
    pause
    exit /b 1
    :found_java
    echo 检测到JAVA_HOME: %JAVA_HOME%
)

REM 尝试使用Maven wrapper启动
if exist "mvnw.cmd" (
    echo 使用Maven wrapper启动...
    call mvnw.cmd spring-boot:run
) else (
    echo Maven wrapper不存在，尝试直接运行...
    echo 请确保已安装Maven或使用IDE运行应用
    echo.
    echo 您可以使用以下方式启动应用：
    echo 1. 安装Maven后运行: mvn spring-boot:run
    echo 2. 使用IDE（如IntelliJ IDEA）直接运行EcommerceAdminApplication类
    echo 3. 打包后运行: mvn package && java -jar target/ecommerce-admin-1.0.0.jar
    pause
)

pause
