import Vue from 'vue'
import VueRouter from 'vue-router'
import Home from '@/views/Home.vue'
import MainLayout from '@/layouts/MainLayout.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/',
    component: MainLayout,
    children: [
      { path: '', name: 'Home', component: Home },
      { path: 'products', name: 'Products', component: () => import('@/views/Products.vue') },
      { path: 'orders', name: 'Orders', component: () => import('@/views/Orders.vue') },
      { path: 'users', name: 'Users', component: () => import('@/views/Users.vue') },
      { path: 'analysis', name: 'Analysis', component: () => import('@/views/Analysis.vue') },
      { path: 'about', name: 'About', component: () => import('@/views/About.vue') }
    ]
  }
]

const router = new VueRouter({
  mode: 'hash',
  base: '/',
  routes
})

router.beforeEach((to, from, next) => {
  const isAuthed = !!JSON.parse(localStorage.getItem('eui_user') || 'null')
  if (to.path !== '/login' && !isAuthed) {
    return next('/login')
  }
  next()
})

export default router
