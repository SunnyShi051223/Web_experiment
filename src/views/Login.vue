<template>
  <div class="login-bg">
    <div class="login-box">
      <h2 style="text-align: center; padding: 20px 0;">登录</h2>
      <div class="responsive-flex">
        <div class="left-section">
          <el-button type="primary" class="oauth-btn"><i class="fab fa-qq"></i> QQ登录</el-button>
          <el-button type="success" class="oauth-btn"><i class="fab fa-weixin"></i> 微信登录</el-button>
          <el-button type="info" class="oauth-btn" plain><i class="fab fa-alipay"></i> 支付宝登录</el-button>
        </div>

        <div class="divider"></div>

        <div class="right-section">
          <el-form :model="loginForm">
            <el-form-item>
              <el-input v-model="loginForm.username" placeholder="用户名"></el-input>
            </el-form-item>
            <el-form-item>
              <el-input type="password" v-model="loginForm.password" placeholder="密码"></el-input>
            </el-form-item>
            <el-button type="success" style="width: 100%;" @click="handleLogin">登录</el-button>
          </el-form>
        </div>
      </div>

      <div class="login-footer">
        <router-link to="/register" class="footer-link">注册用户</router-link>
        <router-link to="/updatePwd" class="footer-link">修改密码</router-link>
      </div>
    </div>
  </div>
</template>

<script>
import { login } from '../api'

export default {
  data() {
    return {
      loginForm: { username: '', password: '' }
    };
  },
  methods: {
    async handleLogin() {
      try {
        const res = await login(this.loginForm.username, this.loginForm.password);
        if (res.data.code === 200) {
          localStorage.setItem('userInfo', JSON.stringify(res.data.data));
          this.$message.success('登录成功');
          this.$router.push('/home/front');
        } else {
          this.$message.error(res.data.message);
        }
      } catch (e) {
        this.$message.error('网络错误，请检查后端是否启动');
      }
    }
  }
};
</script>

<style scoped>
.login-bg {
  height: 100vh;
  background: url('https://api.dujin.org/bing/1920.php') no-repeat center center;
  background-size: cover;
  display: flex;
  justify-content: center;
  align-items: center;
}
.login-box {
  background: #f5f5f5;
  width: 90%;
  max-width: 600px;
  border-radius: 4px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0,0,0,0.15);
}
.responsive-flex {
  display: flex;
  padding: 0 40px 20px 40px;
  justify-content: space-between;
}
.left-section, .right-section { flex: 1; display: flex; flex-direction: column; justify-content: center;}
.oauth-btn { margin-bottom: 15px; margin-left: 0 !important; width: 100%; }
.oauth-btn i { margin-right: 8px; }
.divider { width: 1px; background: #ccc; margin: 0 30px; }
.login-footer {
  background: #555;
  display: flex;
  justify-content: space-around;
  padding: 15px 0;
}
.footer-link { color: white; text-decoration: none; }

/* 响应式：小于等于800px时，变为纵向排列 */
@media (max-width: 800px) {
  .responsive-flex { flex-direction: column; padding: 0 20px 20px 20px; }
  .divider { display: none; }
  .left-section { margin-bottom: 20px; }
}
</style>
