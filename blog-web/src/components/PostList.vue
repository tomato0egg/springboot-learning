<script setup>
import {ref,onMounted} from 'vue'
import { getPosts } from '../api/post';
const posts = ref([])
const loading = ref(true)
const errorMsg = ref('')
async function loadPosts(){
    try{
        posts.value = await getPosts()
    }catch(error){
        errorMsg.value = '文章加载失败，请确认后端已启动'
        console.error(error)
    }finally{
        loading.value = false
    }
}
onMounted(loadPosts)
</script>
<template>
    <div v-if="loading">加载中...</div>
    <div v-else-if="errorMsg !== ''">{{ errorMsg }}</div>
    <div v-else-if="posts.length === 0">[暂无文章]</div>
    <div v-else v-for="post in posts" :key="post.id">{{ post.title  }}</div>
</template>