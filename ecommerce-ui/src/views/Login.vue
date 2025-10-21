<template>
  <div class="login-page">
    <div class="bg-anim">
      <div class="circle c1"></div>
      <div class="circle c2"></div>
      <div class="circle c3"></div>
    </div>
    <div class="panel">
      <div class="logo-box">
        <div class="pulse">
          <img class="logo" :src="logoSrc" alt="logo" />
        </div>
        <div class="name">智能电商统计平台</div>
      </div>
      <el-form ref="form" :model="form" :rules="rules" label-position="top" @keyup.enter.native="onSubmit">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名" prefix-icon="el-icon-user" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" prefix-icon="el-icon-lock" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width: 100%" :loading="loading" @click="onSubmit">登录</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script>
import { mapActions, mapState } from 'vuex'
import logoSvg from '@/assets/logo.svg'

export default {
  name: 'Login',
  data() {
    return {
      loading: false,
      form: { username: '', password: '' },
      rules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
      }
    }
  },
  computed: {
    ...mapState(['primaryColor']),
    logoSrc() { return logoSvg }
  },
  methods: {
    ...mapActions(['loginAction']),
    onSubmit() {
      this.$refs.form.validate(async valid => {
        if (!valid) return
        this.loading = true
        try {
          await this.loginAction({ username: this.form.username })
          localStorage.setItem('eui_user', JSON.stringify({ username: this.form.username, nickname: '我' }))
          this.$message.success('登录成功')
          this.$router.replace('/')
        } finally {
          this.loading = false
        }
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.login-page {
  position: relative;
  height: 100vh;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, #111827, #1f2937);
  overflow: hidden;
}
.bg-anim .circle { position: absolute; border-radius: 50%; filter: blur(40px); opacity: .35; animation: float 12s ease-in-out infinite; }
.bg-anim .c1 { width: 380px; height: 380px; background: #409EFF; left: -120px; top: -80px; }
.bg-anim .c2 { width: 300px; height: 300px; background: #10b981; right: -120px; bottom: -80px; animation-delay: .6s; }
.bg-anim .c3 { width: 260px; height: 260px; background: #f59e0b; left: 40%; bottom: -120px; animation-delay: 1.1s; }
@keyframes float { 0%,100% { transform: translateY(0) } 50% { transform: translateY(-30px) } }

.panel {
  width: 380px;
  padding: 28px;
  border-radius: 12px;
  background: rgba(255,255,255,0.06);
  backdrop-filter: blur(8px);
  box-shadow: 0 8px 32px rgba(0,0,0,0.35);
  color: #e5e7eb;
}
.logo-box { text-align: center; margin-bottom: 16px; }
.pulse { display:inline-grid; place-items:center; width:86px; height:86px; border-radius:50%; background: rgba(255,255,255,0.15); animation: pulse 2s infinite; }
@keyframes pulse { 0% { box-shadow: 0 0 0 0 rgba(64,158,255,.5)} 100% { box-shadow: 0 0 0 22px rgba(64,158,255,0) } }
.logo { width: 48px; height: 48px; }
.name { margin-top: 10px; font-size: 18px; font-weight: 600; }
</style>


