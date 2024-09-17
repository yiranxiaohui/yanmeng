import { createMemoryHistory, createRouter } from "vue-router";
import IndexView from "@/views/index.vue"

const routes = [
    {
        path: '',
        component: IndexView
    },
    {
        path: '/my',
        component: () => import('@/views/my/index.vue'),
    },
    {
        path: '/login',
        component: () => import('@/views/my/login/index.vue')
    }
]

export const router = createRouter({
    history: createMemoryHistory(),
    routes,
})