<template>
  <el-container class="layout-container" :class="currentTheme">
    <el-aside width="200px" class="aside-menu" v-show="isDesktop">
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

    <el-container>
      <el-header class="header-bar" :style="{ background: themeColors.headerBg }">
        <div style="float: right;">登录用户 <i class="el-icon-arrow-down"></i></div>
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
      currentTheme: 'theme-blue'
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
  mounted() {
    window.addEventListener('resize', () => { this.windowWidth = window.innerWidth; });
  },
  methods: {
    handleMenuSelect(index) {
      if (index === 'theme-blue') {
        this.currentTheme = 'theme-blue';
      } else if (index === 'theme-yellow') {
        this.currentTheme = 'theme-yellow';
      } else {
        this.$router.push(index);
      }
    }
  }
};
</script>

<style scoped>
.layout-container { height: 100vh; }
.header-bar { color: white; line-height: 60px; text-align: right; }
.theme-blue .main-content { background-color: #e4efff; }
.theme-yellow .main-content { background-color: #faebd7; }

/* 二级菜单始终白色 */
.aside-menu >>> .el-menu .el-menu {
  background-color: #fff !important;
}
.aside-menu >>> .el-menu .el-menu .el-menu-item {
  background-color: #fff !important;
  color: #333 !important;
}
.aside-menu >>> .el-menu .el-menu .el-menu-item:hover {
  background-color: #f5f5f5 !important;
}
.aside-menu >>> .el-menu .el-menu .el-menu-item.is-active {
  color: #409EFF !important;
  font-weight: bold;
}
</style>
