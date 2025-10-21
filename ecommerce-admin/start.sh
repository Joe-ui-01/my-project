#!/bin/bash

echo "智能电商统计平台后端启动脚本"
echo "================================"

echo "检查Java环境..."
if ! command -v java &> /dev/null; then
    echo "错误：未找到Java环境，请确保已安装JDK 17+"
    exit 1
fi

java -version

echo "检查Maven环境..."
if ! command -v mvn &> /dev/null; then
    echo "错误：未找到Maven环境，请确保已安装Maven 3.6+"
    exit 1
fi

mvn -version

echo "编译项目..."
mvn clean compile
if [ $? -ne 0 ]; then
    echo "错误：项目编译失败"
    exit 1
fi

echo "启动应用..."
echo "服务将在 http://localhost:8081/api 启动"
echo "按 Ctrl+C 停止服务"
mvn spring-boot:run
