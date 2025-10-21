<template>
  <el-container class="main-layout">
    <el-aside width="236px" class="aside">
      <div class="brand" @click="$router.push('/')">
        <img class="logo" :src="logoSrc" alt="logo" />
        <div class="title">智能电商统计平台</div>
      </div>
      <el-menu :default-active="activeMenu" class="el-menu-vertical-demo" router>
        <el-menu-item index="/">
          <i class="el-icon-s-home"></i>
          <span slot="title">首页</span>
        </el-menu-item>
        <el-menu-item index="/products">
          <i class="el-icon-goods"></i>
          <span slot="title">商品管理</span>
        </el-menu-item>
        <el-menu-item index="/orders">
          <i class="el-icon-s-order"></i>
          <span slot="title">订单管理</span>
        </el-menu-item>
        <el-menu-item index="/users">
          <i class="el-icon-user"></i>
          <span slot="title">用户管理</span>
        </el-menu-item>
        <el-menu-item index="/analysis">
          <i class="el-icon-data-analysis"></i>
          <span slot="title">分析面板</span>
        </el-menu-item>
        <el-menu-item index="/about">
          <i class="el-icon-info"></i>
          <span slot="title">关于</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header class="header">
        <div class="sys-menu">
          <el-breadcrumb separator="/" class="breadcrumb">
            <el-breadcrumb-item to="/">首页</el-breadcrumb-item>
            <el-breadcrumb-item v-if="$route.name && $route.name !== 'Home'">{{$route.name}}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <div class="actions">
          <el-dropdown>
            <span class="el-dropdown-link user">
              <el-avatar size="small" icon="el-icon-user" />
              <span class="nickname">{{ user?.nickname || '我' }}</span>
              <i class="el-icon-arrow-down el-icon--right"></i>
            </span>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item @click.native="goProfile">个人中心</el-dropdown-item>
              <el-dropdown-item divided @click.native="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </el-header>

      <el-main class="content">
        <router-view />
      </el-main>

      <el-footer height="44px" class="footer">
        <span>© 2025 智能电商统计平台 · 版权所有</span>
      </el-footer>
    </el-container>

  </el-container>
</template>

<script>
import { mapState, mapActions } from 'vuex'
import logoSvg from '@/assets/logo.svg'

export default {
  name: 'MainLayout',
  data() {
    return {
      collapsed: false,
    }
  },
  computed: {
    ...mapState(['user']),
    activeMenu() {
      return this.$route.path
    },
    logoSrc() {
      return logoSvg
    }
  },
  methods: {
    ...mapActions(['logoutAction']),
    toggleCollapse() {
      this.collapsed = !this.collapsed
    },
    goProfile() {
      this.$message.info('个人中心开发中')
    },
    logout() {
      this.logoutAction()
      localStorage.removeItem('eui_user')
      this.$router.replace('/login')
    }
  }
}
</script>

<style lang="scss" scoped>
.main-layout {
  height: 100vh;
}
.aside {
  background: var(--aside-bg, #e3f2fd);
  color: #1976d2;
  border-right: 1px solid #bbdefb;
  .brand {
    display: flex;
    align-items: center;
    gap: 10px;
    height: 56px;
    padding: 12px 12px;
    cursor: pointer;
    border-bottom: 1px solid #bbdefb;
    .logo { width: 28px; height: 28px; }
    .title { font-weight: 600; color: #1976d2; white-space: nowrap; }
  }
  .el-menu { border-right: none; background: transparent; color: #1976d2; }
  .el-menu .el-menu-item { 
    height: 46px; 
    line-height: 46px; 
    border-radius: 8px; 
    margin: 4px 8px; 
    color: #1976d2;
    font-weight: 500;
    &:hover { 
      background: rgba(25,118,210,0.1); 
      color: #0d47a1; 
      font-weight: 600;
    }
  }
  .el-menu .el-menu-item.is-active { 
    background: rgba(25,118,210,0.2); 
    color: #0d47a1; 
    font-weight: 600;
    box-shadow: 0 2px 8px rgba(25,118,210,0.3);
  }
}
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: #fff;
  padding: 0 12px;
  border-bottom: 1px solid var(--border-color);
  .breadcrumb { 
    margin-left: 8px; 
    :deep(.el-breadcrumb__item) {
      .el-breadcrumb__inner { 
        color: #000 !important; 
        font-weight: 700; 
        font-size: 15px;
      }
      .el-breadcrumb__inner:hover { 
        color: var(--primary-color, #409EFF) !important; 
        font-weight: 800;
      }
    }
  }
  .actions { display: flex; align-items: center; gap: 10px; margin-left: auto; }
  .user { 
    display: inline-flex; 
    align-items: center; 
    gap: 8px; 
    color: #000 !important; 
    font-weight: 700;
  }
  .nickname { 
    margin: 0; 
    line-height: 1; 
    font-weight: 700; 
    color: #000 !important; 
    font-size: 15px;
  }
}
.content { background: #f5f7fa; padding: 16px; flex: 1; }
.footer { text-align: center; color: #999; background: #fff; }

/* 让内部容器充满高度，以保证 footer 贴底 */
:deep(.el-container) { height: 100%; display: flex; flex-direction: column; }

/* 主题主色覆盖常见组件 */
:deep(.el-button--primary) { background-color: var(--primary-color, #409EFF); border-color: var(--primary-color, #409EFF); }
:deep(.el-tag--primary) { background-color: var(--primary-color, #409EFF); border-color: var(--primary-color, #409EFF); }

</style>


