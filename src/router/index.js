import Vue from 'vue'
import VueRouter from 'vue-router'
import Layout from '../views/Layout.vue'

Vue.use(VueRouter)

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', component: () => import('../views/Login.vue') },
  { path: '/register', component: () => import('../views/Register.vue') },
  { path: '/updatePwd', component: () => import('../views/UpdatePwd.vue') },
  {
    path: '/home',
    component: Layout,
    meta: { requiresAuth: true },
    children: [
      { path: 'front', component: () => import('../views/Home.vue') },
      { path: 'user', component: () => import('../views/UserList.vue') },
      { path: 'article', component: () => import('../views/Article.vue') }
    ]
  }
]

const router = new VueRouter({ routes })

// 路由守卫：未登录时跳转到登录页
router.beforeEach((to, from, next) => {
  if (to.matched.some(record => record.meta.requiresAuth)) {
    const userInfo = localStorage.getItem('userInfo');
    if (!userInfo) {
      next('/login');
    } else {
      next();
    }
  } else {
    next();
  }
})

export default router
