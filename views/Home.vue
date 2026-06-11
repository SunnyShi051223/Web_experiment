<template>
  <div class="home-container responsive-home">
    <div class="welcome-section">
      <h2 style="text-align: center;">欢迎 张三</h2>
      <el-card shadow="always">
        <img src="https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png" class="avatar-img">
      </el-card>
      <p style="text-align: center; color: red;">头像展示</p>
    </div>
    
    <div class="calendar-section">
      <el-calendar v-model="value"></el-calendar>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return { value: new Date() };
  }
};
</script>

<style scoped>
.home-container { display: flex; gap: 20px; }
.welcome-section { flex: 1; }
.calendar-section { flex: 2; border: 2px solid #ff4d4f; padding: 10px; background: white;}
.avatar-img { width: 100%; height: auto; }

@media (max-width: 1000px) {
  .responsive-home { flex-direction: column; }
}
</style>