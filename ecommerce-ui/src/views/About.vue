<template>
  <div class="about">
    <el-container class="layout">
      <el-header class="header">
        <div class="logo">
          <h2>电商管理系统</h2>
        </div>
        <el-menu
          mode="horizontal"
          :default-active="'1'"
          class="menu"
        >
          <el-menu-item index="1" @click="$router.push('/')">首页</el-menu-item>
          <el-menu-item index="2">商品管理</el-menu-item>
          <el-menu-item index="3">订单管理</el-menu-item>
          <el-menu-item index="4">用户管理</el-menu-item>
        </el-menu>
      </el-header>
      
      <el-main class="content">
        <el-card title="关于项目" :bordered="false">
          <el-descriptions :column="1" border>
            <el-descriptions-item label="项目名称">智能电商统计平台</el-descriptions-item>
            <el-descriptions-item label="技术栈">Vue 2 + Element UI + Vite</el-descriptions-item>
            <el-descriptions-item label="包管理工具">pnpm</el-descriptions-item>
            <el-descriptions-item label="构建工具">Vite 5.1.5</el-descriptions-item>
            <el-descriptions-item label="UI框架">Element UI</el-descriptions-item>
            <el-descriptions-item label="开发环境">Windows 11 中文系统</el-descriptions-item>
          </el-descriptions>
          
          <div style="margin-top: 24px;">
            <el-button type="primary" @click="$router.push('/')">返回首页</el-button>
          </div>
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'About'
}
</script>

<style lang="scss" scoped>
.about {
  height: 100vh;
}

.layout {
  height: 100%;
}

.header {
  display: flex;
  align-items: center;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 0 24px;
  
  .logo {
    margin-right: 40px;
    
    h2 {
      color: #409eff;
      margin: 0;
    }
  }
  
  .menu {
    flex: 1;
    border-bottom: none;
  }
}

.content {
  padding: 24px;
  background: #f0f2f5;
}
</style>
