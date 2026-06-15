<template>
  <el-container class="layout-container" :class="currentTheme">
    <el-aside :width="isDesktop ? '200px' : '0px'" class="aside-menu" v-show="isDesktop || drawerVisible">
      <el-menu :default-active="$route.path" @select="handleMenuSelect" :background-color="themeColors.asideBg" :text-color="themeColors.text" :active-text-color="themeColors.active">
        <el-menu-item index="/home/front"><i class="el-icon-document"></i> 首页</el-menu-item>
        <el-submenu index="2">
          <template slot="title"><i class="el-icon-location"></i> 功能菜单</template>
          <el-menu-item index="/home/user">用户管理</el-menu-item>
          <el-menu-item index="/home/article">文章管理</el-menu-item>
        </el-submenu>
        <el-submenu index="3">
          <template slot="title"><i class="el-icon-setting"></i> 主题切换</template>
          <el-menu-item index="theme-blue">蓝色风格</el-menu-item>
          <el-menu-item index="theme-yellow">黄色风格</el-menu-item>
        </el-submenu>
      </el-menu>
    </el-aside>

    <!-- 手机端遮罩层 -->
    <div class="drawer-mask" v-if="drawerVisible && !isDesktop" @click="drawerVisible = false"></div>

    <el-container>
      <el-header class="header-bar" :style="{ background: themeColors.headerBg }">
        <!-- 手机端汉堡按钮 -->
        <span class="hamburger" v-if="!isDesktop" @click="drawerVisible = !drawerVisible">
          <i class="el-icon-s-operation"></i>
        </span>
        <div class="header-right">
          <span>{{ userInfo.username || '游客' }}</span>
          <el-tag :type="userInfo.role === 'admin' ? 'danger' : 'success'" size="mini" style="margin-left:10px;">
            {{ userInfo.role === 'admin' ? '管理员' : '用户' }}
          </el-tag>
          <el-button type="text" style="color:#fff; margin-left:15px;" @click="handleLogout">退出</el-button>
        </div>
      </el-header>
      <el-main class="main-content">
        <router-view></router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
export default {
  data() {
    return {
      windowWidth: window.innerWidth,
      currentTheme: 'theme-blue',
      drawerVisible: false,
      userInfo: {}
    };
  },
  computed: {
    isDesktop() { return this.windowWidth >= 1000; },
    themeColors() {
      if (this.currentTheme === 'theme-blue') {
        return { asideBg: '#f0f8ff', headerBg: '#66b1ff', text: '#333', active: '#409EFF' };
      } else {
        return { asideBg: '#fdf5e6', headerBg: '#e6a23c', text: '#333', active: '#e6a23c' };
      }
    }
  },
  created() {
    const info = localStorage.getItem('userInfo');
    if (info) this.userInfo = JSON.parse(info);
  },
  mounted() {
    window.addEventListener('resize', () => { this.windowWidth = window.innerWidth; });
  },
  methods: {
    handleMenuSelect(index) {
      if (index === 'theme-blue' || index === 'theme-yellow') {
        this.currentTheme = index;
      } else {
        this.$router.push(index);
        this.drawerVisible = false;
      }
    },
    handleLogout() {
      localStorage.removeItem('userInfo');
      this.$router.push('/login');
    }
  }
};
</script>

<style scoped>
.layout-container { height: 100vh; }
.header-bar { color: white; line-height: 60px; }
.header-right { float: right; display: flex; align-items: center; }
.hamburger { float: left; font-size: 22px; cursor: pointer; line-height: 60px; }
.theme-blue .main-content { background-color: #e4efff; }
.theme-yellow .main-content { background-color: #faebd7; }

@media (max-width: 1000px) {
  .aside-menu {
    position: fixed !important;
    z-index: 1000;
    left: 0; top: 0;
    height: 100vh;
    width: 200px !important;
    box-shadow: 2px 0 8px rgba(0,0,0,0.15);
  }
}
.drawer-mask {
  position: fixed; top: 0; left: 0;
  width: 100%; height: 100%;
  background: rgba(0,0,0,0.3);
  z-index: 999;
}

.aside-menu >>> .el-menu .el-menu { background-color: #fff !important; }
.aside-menu >>> .el-menu .el-menu .el-menu-item { background-color: #fff !important; color: #333 !important; }
.aside-menu >>> .el-menu .el-menu .el-menu-item:hover { background-color: #f5f5f5 !important; }
.aside-menu >>> .el-menu .el-menu .el-menu-item.is-active { color: #409EFF !important; font-weight: bold; }
</style>
