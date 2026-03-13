import Vue from 'vue'
import VueRouter from 'vue-router'

import Login from '../components/LoginIn.vue'
import TheIndex from '../components/TheIndex.vue'
import TheMain from '../components/TheMain.vue'
import TheHome from '../components/TheHome.vue'

Vue.use(VueRouter)

const routes = [
    { path: '/', redirect: '/login' },
    { path: '/login', component: Login },
    {
        path: '/index',
        component: TheIndex,
        children: [
            { path: '', component: TheMain },      // 首页内容
            { path: 'home', component: TheHome }   // 个人中心
        ]
    }
]

const router = new VueRouter({
    mode: 'history',
    routes
})

export default router