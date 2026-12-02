<template>
  <div class="site-wrapper site-page--not-found not-found-page">
    <div class="not-found-page__glow"></div>
    <div class="not-found-page__wrap">
      <div class="not-found-card">
        <div class="not-found-card__hero">
          <span class="nf-page-hero__badge">404</span>
          <h1 class="nf-page-hero__title">页面未找到</h1>
          <p class="nf-page-hero__desc">抱歉！您访问的页面<em>失联</em>啦 ...</p>
          <div class="nf-page-hero__bar"></div>
        </div>
        <div class="not-found-card__code" aria-hidden="true">404</div>
        <div class="not-found-card__actions">
          <el-button @click="$router.go(-1)">返回上一页</el-button>
          <el-button type="primary" @click="$router.push({ name: 'home' })">进入首页</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
  }
</script>

<style lang="scss">
/* 404 页皮肤 · yanglao-admin-v1 · Brand #02c87d（锁定配方 · 简易 hero） */
.site-wrapper.site-page--not-found.not-found-page {
  position: fixed;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--nf-page-bg, #f4f6fa);
  overflow: auto;
  min-width: auto;
}

.not-found-page__glow {
  position: fixed;
  top: -15%;
  left: 50%;
  transform: translateX(-50%);
  width: 70%;
  height: 50%;
  background: radial-gradient(circle, rgba(2, 200, 125, 0.06) 0%, transparent 70%);
  pointer-events: none;
  z-index: 0;
}

.not-found-page__wrap {
  position: relative;
  z-index: 1;
  width: 100%;
  max-width: 520px;
  padding: var(--nf-space-md, 16px);
}

.not-found-card {
  background: var(--nf-card-bg, #fff);
  border: 1px solid var(--nf-border, #e8eaed);
  border-radius: var(--nf-radius-lg, 10px);
  box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
  overflow: hidden;
}

.not-found-card__hero {
  padding: var(--nf-space-lg, 20px) var(--nf-space-lg, 20px) var(--nf-space-md, 16px);
  border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.not-found-card__hero .nf-page-hero__desc > em {
  font-style: normal;
  color: var(--nf-brand, #02c87d);
  font-weight: 500;
}

.not-found-card__code {
  padding: var(--nf-space-md, 16px) var(--nf-space-lg, 20px);
  font-size: 72px;
  font-weight: 700;
  line-height: 1;
  text-align: center;
  letter-spacing: 4px;
  color: var(--nf-brand, #02c87d);
  background: var(--nf-brand-lite, #e1f8ef);
}

.not-found-card__actions {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: var(--nf-space-sm, 12px);
  padding: var(--nf-space-lg, 20px);
}

.not-found-card__actions .el-button {
  min-width: 120px;
}

@media (max-width: 768px) {
  .not-found-page__wrap {
    padding: var(--nf-space-sm, 12px);
  }

  .not-found-card__code {
    font-size: 56px;
  }

  .not-found-card__actions {
    flex-direction: column;
    align-items: stretch;
  }

  .not-found-card__actions .el-button {
    width: 100%;
    margin-left: 0 !important;
  }
}
</style>
