<script setup>
import { RouterView } from 'vue-router';
</script>

<template>
  <div class="layout">
    <header class="site-header">
      <RouterLink class="brand" to="/">
        <span class="brand-dot"></span>
        <span class="brand-text">My Blog</span>
      </RouterLink>
      <nav class="site-nav">
        <RouterLink to="/">首页</RouterLink>
      </nav>
    </header>

    <main class="site-main">
      <RouterView />
    </main>

    <footer class="site-footer">博客前端 · Vue 3 + Vite</footer>
  </div>
</template>

<style scoped>
.layout {
  display: flex;
  flex-direction: column;
  flex-grow: 1;
  min-height: 100svh;
  text-align: left;
}

.site-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 18px 32px;
  border-bottom: 1px solid var(--border);
}

.brand {
  display: inline-flex;
  align-items: center;
  gap: 10px;
  font-size: 18px;
  font-weight: 600;
  color: var(--text-h);
  text-decoration: none;
  letter-spacing: -0.2px;
}

.brand-dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  background: var(--accent);
  box-shadow: 0 0 0 4px var(--accent-bg);
}

.site-nav {
  display: flex;
  gap: 4px;
}

.site-nav a {
  padding: 6px 14px;
  border-radius: 999px;
  font-size: 15px;
  color: var(--text);
  text-decoration: none;
  transition: color 0.2s, background-color 0.2s;
}

.site-nav a:hover,
.site-nav a.router-link-active {
  color: var(--accent);
  background: var(--accent-bg);
}

.site-main {
  flex-grow: 1;
  width: 100%;
  max-width: 1040px;
  margin: 0 auto;
  padding: 40px 40px 64px;
  box-sizing: border-box;
}

.site-footer {
  padding: 20px 32px;
  border-top: 1px solid var(--border);
  font-size: 14px;
  color: var(--text);
  text-align: center;
}

@media (max-width: 1024px) {
  .site-header {
    padding: 14px 20px;
  }

  .site-main {
    padding: 28px 20px 40px;
  }
}
</style>
