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
    children: [
      { path: 'front', component: () => import('../views/Home.vue') },
      { path: 'user', component: () => import('../views/UserList.vue') },
      { path: 'article', component: () => import('../views/Article.vue') }
    ]
  }
]

const router = new VueRouter({ routes })
export default router