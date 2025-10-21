import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'

// 引入 Element UI
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'

// 引入全局样式
import './assets/styles/index.scss'

Vue.config.productionTip = false

Vue.use(ElementUI)

// 初始化主题到 DOM
import { applyThemeToDom, loadTheme } from '@/utils/theme'
const theme = loadTheme()
applyThemeToDom(theme)

// 恢复登录用户（简单模拟：从 localStorage 读取）
const savedUser = JSON.parse(localStorage.getItem('eui_user') || 'null')
if (savedUser) {
  store.commit('SET_USER', savedUser)
}

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')
