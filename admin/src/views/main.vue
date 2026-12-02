<template>
  <div
    class="site-wrapper main-layout"
    :class="{ 'site-sidebar--fold': sidebarFold }"
    v-loading.fullscreen.lock="loading"
    element-loading-text="拼命加载中">
    <template v-if="!loading">
      <main-navbar />
      <main-sidebar />
      <div
        class="site-content__wrapper main-layout__content"
        :style="{ 'min-height': documentClientHeight + 'px' }">
        <main-content v-if="!$store.state.common.contentIsNeedRefresh" />
      </div>
    </template>
  </div>
</template>

<script>
  import MainNavbar from './main-navbar'
  import MainSidebar from './main-sidebar'
  import MainContent from './main-content'
  export default {
    provide () {
      return {
        // 刷新
        refresh () {
          this.$store.commit('common/updateContentIsNeedRefresh', true)
          this.$nextTick(() => {
            this.$store.commit('common/updateContentIsNeedRefresh', false)
          })
        }
      }
    },
    data () {
      return {
        loading: true
      }
    },
    components: {
      MainNavbar,
      MainSidebar,
      MainContent
    },
    computed: {
      documentClientHeight: {
        get () { return this.$store.state.common.documentClientHeight },
        set (val) { this.$store.commit('common/updateDocumentClientHeight', val) }
      },
      sidebarFold: {
        get () { return this.$store.state.common.sidebarFold }
      },
      userId: {
        get () { return this.$store.state.user.id },
        set (val) { this.$store.commit('user/updateId', val) }
      },
      userName: {
        get () { return this.$store.state.user.name },
        set (val) { this.$store.commit('user/updateName', val) }
      }
    },
    created () {
      this.getUserInfo()
    },
    mounted () {
      this.resetDocumentClientHeight()
    },
    methods: {
      // 重置窗口可视高度
      resetDocumentClientHeight () {
        this.documentClientHeight = document.documentElement['clientHeight']
        window.onresize = () => {
          this.documentClientHeight = document.documentElement['clientHeight']
        }
      },
      // 获取当前管理员信息
      getUserInfo () {
        this.$http({
          url: this.$http.adornUrl('/sys/user/info'),
          method: 'get',
          params: this.$http.adornParams()
        }).then(({data}) => {
          if (data && data.code === 0) {
            this.loading = false
            this.userId = data.user.userId
            this.userName = data.user.username
          }
        })
      }
    }
  }
</script>

<style lang="scss">
.main-layout {
  position: relative;
  min-width: 1180px;
  overflow-x: hidden;
  background: var(--nf-page-bg, #f4f6fa);
}

.main-layout__content {
  position: relative;
  padding-top: var(--nf-navbar-height, 56px);
  margin-left: var(--nf-sidebar-width, 230px);
  min-height: 100vh;
  background: var(--nf-page-bg, #f4f6fa);
  transition: margin-left 0.3s;
}

.main-layout.site-sidebar--fold .main-layout__content {
  margin-left: var(--nf-sidebar-fold-width, 64px);
}

.main-layout .site-content {
  padding: var(--nf-space-sm, 12px) var(--nf-space-md, 16px);
}

.main-layout .site-content--tabs {
  padding: calc(var(--nf-navbar-height, 56px) + var(--nf-space-xs, 8px)) 0 0;
}

.main-layout .site-content--tabs > .el-tabs > .el-tabs__content {
  padding: 0 var(--nf-space-md, 16px) var(--nf-space-md, 16px);
}

.main-layout .site-content > .el-card {
  border: 1px solid var(--nf-border, #e8eaed);
  border-radius: var(--nf-radius-md, 8px);
  box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
  background: var(--nf-card-bg, #ffffff);
}

.main-layout .site-content > .el-card > .el-card__body {
  padding: var(--nf-space-md, 16px);
}

.main-layout .site-content--tabs > .el-tabs > .el-tabs__header {
  margin-bottom: 0;
  border-bottom: 1px solid var(--nf-border, #e8eaed);
  box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
}

.main-layout .site-content--tabs > .el-tabs > .el-tabs__header .el-tabs__item.is-active {
  color: var(--nf-brand, #02c87d);
}

.main-layout .site-content--tabs > .el-tabs > .el-tabs__header .el-tabs__active-bar {
  background-color: var(--nf-brand, #02c87d);
}

.main-layout.el-loading-parent--relative > .el-loading-mask {
  background-color: rgba(244, 246, 250, 0.85);
}

.main-layout.el-loading-parent--relative > .el-loading-mask .el-loading-spinner .path {
  stroke: var(--nf-brand, #02c87d);
}

.main-layout.el-loading-parent--relative > .el-loading-mask .el-loading-text {
  color: var(--nf-text-secondary, #909399);
  font-size: 14px;
}
</style>
