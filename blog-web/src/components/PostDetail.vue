<script setup>
import { onMounted, ref } from 'vue';
import { getPostById } from '../api/post';
import { useRoute } from 'vue-router';

const post = ref(null)
const loading = ref(true)
const errorMsg = ref('')
const route = useRoute()
async function loadPost(){
    try{
        post.value = await getPostById(route.params.id)
    }catch(e){
        errorMsg.value = '文章不存在或加载失败'
        console.error(errorMsg)
    }finally{
        loading.value = false
    }
}
onMounted(loadPost)
</script>
<template>
    <article class="post-detail">
        <RouterLink class="back-link" to="/">← 返回列表</RouterLink>

        <div v-if="loading" class="state">加载中...</div>
        <div v-else-if="errorMsg !== ''" class="state state-error">{{ errorMsg }}</div>

        <template v-else-if="post">
            <header class="detail-head">
                <span class="detail-index">#{{ post.id }}</span>
                <h1 class="detail-title">{{ post.title }}</h1>
            </header>
            <div class="detail-content">{{ post.content }}</div>
        </template>

        <div v-else class="state">文章不存在</div>
    </article>
</template>

<style scoped>
.post-detail {
    max-width: 720px;
    margin: 0 auto;
}

.back-link {
    display: inline-block;
    margin-bottom: 24px;
    font-size: 14px;
    color: var(--text);
    text-decoration: none;
    transition: color 0.2s;
}

.back-link:hover {
    color: var(--accent);
}

.state {
    padding: 40px 20px;
    border: 1px dashed var(--border);
    border-radius: 12px;
    text-align: center;
    font-size: 15px;
    color: var(--text);
}

.state-error {
    color: #d33;
    border-color: rgba(221, 51, 51, 0.35);
    background: rgba(221, 51, 51, 0.06);
}

.detail-head {
    padding-bottom: 20px;
    margin-bottom: 24px;
    border-bottom: 1px solid var(--border);
}

.detail-index {
    display: inline-block;
    margin-bottom: 12px;
    font-family: var(--mono);
    font-size: 13px;
    color: var(--accent);
    background: var(--accent-bg);
    border-radius: 6px;
    padding: 3px 8px;
}

.detail-title {
    margin: 0;
    font-size: 34px;
    line-height: 1.25;
    letter-spacing: -1px;
}

.detail-content {
    font-size: 17px;
    line-height: 1.8;
    color: var(--text);
    white-space: pre-line;
    overflow-wrap: break-word;
}

@media (max-width: 1024px) {
    .detail-title {
        font-size: 26px;
        letter-spacing: -0.5px;
    }

    .detail-content {
        font-size: 16px;
        line-height: 1.75;
    }
}
</style>