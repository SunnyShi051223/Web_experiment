<template>
  <div class="home-container">
    <div class="home-row">
      <!-- 左侧：欢迎信息 + 头像 -->
      <div class="home-left">
        <el-card class="user-card" shadow="hover">
          <div class="user-info">
            <el-avatar :size="100" :src="userInfo.avatar || defaultAvatar"></el-avatar>
            <h2 class="welcome-text">欢迎 {{ userInfo.username || '游客' }}</h2>
            <p class="user-desc">{{ userInfo.email || '暂无邮箱' }}</p>
            <el-tag :type="userInfo.role === 'admin' ? 'danger' : 'success'" size="small" style="margin-top:10px;">
              {{ userInfo.role === 'admin' ? '管理员' : '普通用户' }}
            </el-tag>
          </div>
        </el-card>
      </div>

      <!-- 右侧：日历 -->
      <div class="home-right">
        <el-card shadow="hover">
          <div slot="header"><i class="el-icon-date"></i> 日历</div>
          <el-calendar v-model="currentDate"></el-calendar>
        </el-card>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      userInfo: {},
      currentDate: new Date(),
      defaultAvatar: 'https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png'
    }
  },
  created() {
    const info = localStorage.getItem('userInfo');
    if (info) {
      this.userInfo = JSON.parse(info);
    }
  }
}
</script>

<style scoped>
.home-container { padding: 10px; }
.home-row { display: flex; gap: 20px; }
.home-left { width: 33.33%; }
.home-right { width: 66.67%; }
.user-card { text-align: center; }
.user-info { display: flex; flex-direction: column; align-items: center; padding: 20px 0; }
.welcome-text { margin-top: 15px; font-size: 20px; color: #333; }
.user-desc { color: #999; margin-top: 8px; }

@media (max-width: 1000px) {
  .home-row { flex-direction: column; }
  .home-left, .home-right { width: 100%; }
}
</style>
