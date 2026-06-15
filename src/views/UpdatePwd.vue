<template>
  <div class="login-bg">
    <div class="login-box">
      <h2 style="text-align: center; padding: 20px 0;">修改密码</h2>
      <el-form :model="pwdForm" :rules="rules" ref="pwdForm" class="responsive-flex">
        <div class="left-section">
            <el-form-item prop="username"><el-input v-model="pwdForm.username" placeholder="用户名"></el-input></el-form-item>
            <el-form-item prop="oldPwd"><el-input type="password" v-model="pwdForm.oldPwd" placeholder="旧密码"></el-input></el-form-item>
        </div>
        <div class="divider"></div>
        <div class="right-section">
            <el-form-item prop="newPwd"><el-input type="password" v-model="pwdForm.newPwd" placeholder="新密码"></el-input></el-form-item>
            <el-form-item prop="confirmPwd"><el-input type="password" v-model="pwdForm.confirmPwd" placeholder="确认新密码"></el-input></el-form-item>
        </div>
      </el-form>
      <div class="login-footer">
        <span class="footer-link" style="cursor:pointer" @click="submitForm">修改密码</span>
        <router-link to="/login" class="footer-link">返回登录</router-link>
      </div>
    </div>
  </div>
</template>

<script>
import { updatePassword } from '../api'

export default {
  data() {
    var validatePass2 = (rule, value, callback) => {
      if (value === '') { callback(new Error('请再次输入密码')); }
      else if (value !== this.pwdForm.newPwd) { callback(new Error('两次输入密码不一致!')); }
      else { callback(); }
    };
    return {
      pwdForm: { username: '', oldPwd: '', newPwd: '', confirmPwd: '' },
      rules: {
        newPwd: [{ required: true, message: '请输入新密码', trigger: 'blur' }],
        confirmPwd: [{ validator: validatePass2, trigger: 'blur' }]
      }
    };
  },
  methods: {
    submitForm() {
      this.$refs.pwdForm.validate(async (valid) => {
        if (!valid) return;
        try {
          const res = await updatePassword(this.pwdForm.username, this.pwdForm.oldPwd, this.pwdForm.newPwd);
          if (res.data.code === 200) {
            this.$message.success('密码修改成功');
            this.$router.push('/login');
          } else {
            this.$message.error(res.data.message);
          }
        } catch (e) {
          this.$message.error('网络错误，请检查后端是否启动');
        }
      });
    }
  }
};
</script>
<style scoped>
/* 引入前文的通用样式 */
@import '../assets/login-style.css';
</style>
