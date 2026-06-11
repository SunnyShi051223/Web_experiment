<template>
  <div class="home-container">
    <div class="home-row">
      <!-- 左侧：欢迎信息 + 头像 -->
      <div class="home-left">
        <el-card class="user-card" shadow="hover">
          <div class="user-info">
            <el-avatar :size="100" :src="avatarImg"></el-avatar>
            <h2 class="welcome-text">欢迎 {{ username }}</h2>
            <p class="user-desc">这是您的个人主页</p>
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
import avatarImg from '../assets/Asoul.jpg'

export default {
  data() {
    return {
      username: '张三',
      currentDate: new Date(),
      avatarImg
    }
  }
}
</script>

<style scoped>
.home-container {
  padding: 10px;
}

.home-row {
  display: flex;
  gap: 20px;
}

.home-left {
  width: 33.33%;
}

.home-right {
  width: 66.67%;
}

.user-card {
  text-align: center;
}

.user-info {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px 0;
}

.welcome-text {
  margin-top: 15px;
  font-size: 20px;
  color: #333;
}

.user-desc {
  color: #999;
  margin-top: 8px;
}
</style>
