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
    <section class="post-list">
        <header class="hero">
            <div class="hero-text">
                <p class="hero-eyebrow">All Posts</p>
                <h1 class="hero-title">最新文章</h1>
                <p class="hero-desc">记录学习与实践中的思考</p>
            </div>
            <div v-if="!loading && errorMsg === ''" class="hero-count">
                <span class="count-num">{{ posts.length }}</span>
                <span class="count-label">篇文章</span>
            </div>
        </header>

        <div v-if="loading" class="state">加载中...</div>
        <div v-else-if="errorMsg !== ''" class="state state-error">{{ errorMsg }}</div>
        <div v-else-if="posts.length === 0" class="state">暂无文章</div>

        <ul v-else class="cards">
            <li v-for="post in posts" :key="post.id" class="card">
                <RouterLink class="card-link" :to="`/posts/${post.id}`">
                    <span class="card-top">
                        <span class="card-index">#{{ post.id }}</span>
                        <span class="card-arrow">→</span>
                    </span>
                    <h2 class="card-title">{{ post.title }}</h2>
                </RouterLink>
            </li>
        </ul>
    </section>
</template>

<style scoped>
.hero {
    display: flex;
    align-items: flex-end;
    justify-content: space-between;
    gap: 24px;
    padding: 32px 32px 28px;
    margin-bottom: 28px;
    border: 1px solid var(--border);
    border-radius: 16px;
    background: linear-gradient(135deg, var(--accent-bg), transparent 62%);
}

.hero-eyebrow {
    margin-bottom: 10px;
    font-family: var(--mono);
    font-size: 12px;
    letter-spacing: 1.6px;
    text-transform: uppercase;
    color: var(--accent);
}

.hero-title {
    margin: 0 0 10px;
    font-size: 40px;
    line-height: 1.15;
    letter-spacing: -1.4px;
}

.hero-desc {
    font-size: 15px;
    color: var(--text);
}

.hero-count {
    flex-shrink: 0;
    display: flex;
    flex-direction: column;
    align-items: flex-end;
    line-height: 1;
}

.count-num {
    font-size: 38px;
    font-weight: 600;
    letter-spacing: -1px;
    color: var(--accent);
}

.count-label {
    margin-top: 6px;
    font-size: 13px;
    color: var(--text);
}

.state {
    padding: 48px 20px;
    border: 1px dashed var(--border);
    border-radius: 14px;
    text-align: center;
    font-size: 15px;
    color: var(--text);
}

.state-error {
    color: #d33;
    border-color: rgba(221, 51, 51, 0.35);
    background: rgba(221, 51, 51, 0.06);
}

.cards {
    list-style: none;
    margin: 0;
    padding: 0;
    display: grid;
    grid-template-columns: repeat(2, minmax(0, 1fr));
    gap: 16px;
}

.card {
    border: 1px solid var(--border);
    border-radius: 14px;
    background: var(--bg);
    transition: border-color 0.2s, box-shadow 0.2s, transform 0.2s;
}

.card:hover {
    border-color: var(--accent-border);
    box-shadow: var(--shadow);
    transform: translateY(-3px);
}

.card-link {
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    gap: 22px;
    min-height: 116px;
    padding: 20px;
    text-decoration: none;
    color: inherit;
    box-sizing: border-box;
}

.card-top {
    display: flex;
    align-items: center;
    justify-content: space-between;
    gap: 10px;
}

.card-index {
    font-family: var(--mono);
    font-size: 12px;
    color: var(--accent);
    background: var(--accent-bg);
    border-radius: 6px;
    padding: 3px 8px;
}

.card-arrow {
    font-size: 15px;
    color: var(--accent);
    opacity: 0;
    transform: translateX(-6px);
    transition: opacity 0.2s, transform 0.2s;
}

.card:hover .card-arrow {
    opacity: 1;
    transform: translateX(0);
}

.card-title {
    margin: 0;
    font-size: 18px;
    font-weight: 500;
    line-height: 1.45;
    letter-spacing: -0.2px;
    color: var(--text-h);
    transition: color 0.2s;
    display: -webkit-box;
    -webkit-line-clamp: 2;
    line-clamp: 2;
    -webkit-box-orient: vertical;
    overflow: hidden;
}

.card:hover .card-title {
    color: var(--accent);
}

@media (max-width: 860px) {
    .cards {
        grid-template-columns: minmax(0, 1fr);
    }
}

@media (max-width: 1024px) {
    .hero {
        padding: 24px 22px 22px;
        gap: 16px;
    }

    .hero-title {
        font-size: 30px;
        letter-spacing: -1px;
    }

    .count-num {
        font-size: 30px;
    }

    .card-link {
        min-height: 0;
        gap: 14px;
        padding: 16px;
    }

    .card-title {
        font-size: 16px;
    }
}
</style>