import { createRouter, createWebHistory } from "vue-router";
import PostList from '../components/PostList.vue'
import PostDetail from "../components/PostDetail.vue";

const router = createRouter({
    history:createWebHistory(),
    routes:[
        {
            path:'/',
            component:PostList
        },
        {
            path:'/posts/:id',
            component:PostDetail
        }
    ]
})
export default router