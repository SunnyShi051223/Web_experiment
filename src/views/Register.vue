<template>
  <div class="login-bg">
    <div class="login-box">
      <h2 style="text-align: center; padding: 20px 0;">注册新用户</h2>
      <el-form :model="regForm" :rules="rules" ref="regForm" class="responsive-flex">
        <div class="left-section">
            <el-form-item prop="username">
              <el-input v-model="regForm.username" placeholder="用户名"></el-input>
            </el-form-item>
            <el-form-item prop="password">
              <el-input type="password" v-model="regForm.password" placeholder="密码"></el-input>
            </el-form-item>
            <el-form-item prop="email">
              <el-input v-model="regForm.email" placeholder="邮箱"></el-input>
            </el-form-item>
            <el-form-item prop="birthday">
              <el-date-picker v-model="regForm.birthday" type="date" placeholder="年 / 月 / 日" style="width: 100%;"></el-date-picker>
            </el-form-item>
        </div>
        
        <div class="divider"></div>

        <div class="right-section upload-section">
          <p style="text-align:center; margin:0 0 10px 0;">请上传头像</p>
          <div class="upload-placeholder"><i class="el-icon-plus"></i></div>
        </div>
      </el-form>
      
      <div class="login-footer">
        <span class="footer-link" style="cursor:pointer" @click="submitForm">注册用户</span>
        <router-link to="/login" class="footer-link">返回登录</router-link>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      regForm: { username: '', password: '', email: '', birthday: '' },
      rules: {
        username: [{ required: true, message: '用户名不能为空', trigger: 'blur' }],
        password: [{ required: true, message: '密码不能为空', trigger: 'blur' }],
        email: [
          { required: true, message: '请输入邮箱地址', trigger: 'blur' },
          { type: 'email', message: '请输入正确的邮箱地址', trigger: ['blur', 'change'] }
        ],
        birthday: [{ required: true, message: '请选择出生年月', trigger: 'change' }]
      }
    };
  },
  methods: {
    submitForm() {
      this.$refs.regForm.validate((valid) => {
        if (valid) { this.$message.success('注册成功！'); } 
        else { return false; }
      });
    }
  }
};
</script>

<style scoped>
/* 这里的样式与 Login.vue 基本一致，复用即可 */
.login-bg { height: 100vh; background: url('https://api.dujin.org/bing/1920.php') no-repeat center center; background-size: cover; display: flex; justify-content: center; align-items: center; }
.login-box { background: #f5f5f5; width: 90%; max-width: 700px; border-radius: 4px; overflow: hidden;}
.responsive-flex { display: flex; padding: 0 40px 20px 40px; justify-content: space-between; }
.left-section, .right-section { flex: 1; display: flex; flex-direction: column; justify-content: center;}
.divider { width: 1px; background: #ccc; margin: 0 30px; }
.login-footer { background: #555; display: flex; justify-content: space-around; padding: 15px 0; }
.footer-link { color: white; text-decoration: none; }
.upload-placeholder { border: 1px dashed #666; height: 150px; display: flex; justify-content: center; align-items: center; font-size: 30px; color: #999;}
@media (max-width: 800px) {
  .responsive-flex { flex-direction: column; padding: 0 20px 20px 20px; }
  .divider { display: none; }
  .upload-section { margin-top: 20px; }
}
</style>