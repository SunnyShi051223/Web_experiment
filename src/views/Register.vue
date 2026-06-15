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
              <el-date-picker v-model="regForm.birthday" type="date" placeholder="年 / 月 / 日" style="width: 100%;" value-format="yyyy-MM-dd"></el-date-picker>
            </el-form-item>
        </div>

        <div class="divider"></div>

        <div class="right-section upload-section">
          <p style="text-align:center; margin:0 0 10px 0;">请上传头像</p>
          <el-upload
            class="avatar-uploader"
            action="/api/user/upload"
            :show-file-list="false"
            :on-success="handleUploadSuccess"
            :on-error="handleUploadError"
            :before-upload="beforeUpload">
            <img v-if="avatarUrl" :src="avatarUrl" class="avatar-preview">
            <div v-else class="upload-placeholder"><i class="el-icon-plus"></i></div>
          </el-upload>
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
import { register } from '../api'

export default {
  data() {
    return {
      regForm: { username: '', password: '', email: '', birthday: '', avatar: '' },
      avatarUrl: '',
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
    // 上传前校验
    beforeUpload(file) {
      const isImage = file.type.startsWith('image/');
      const isLt2M = file.size / 1024 / 1024 < 2;
      if (!isImage) { this.$message.error('只能上传图片文件'); return false; }
      if (!isLt2M) { this.$message.error('图片大小不能超过 2MB'); return false; }
      return true;
    },
    // 上传成功回调
    handleUploadSuccess(res) {
      if (res.code === 200) {
        this.regForm.avatar = res.data;
        this.avatarUrl = res.data;
        this.$message.success('头像上传成功');
      } else {
        this.$message.error(res.message || '上传失败');
      }
    },
    // 上传失败回调
    handleUploadError() {
      this.$message.error('头像上传失败，请检查后端是否启动');
    },
    // 提交注册
    submitForm() {
      this.$refs.regForm.validate(async (valid) => {
        if (!valid) return;
        try {
          const res = await register(
            this.regForm.username, this.regForm.password,
            this.regForm.email, this.regForm.birthday,
            this.regForm.avatar
          );
          if (res.data.code === 200) {
            this.$message.success('注册成功！');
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
.login-bg { height: 100vh; background: url('https://api.dujin.org/bing/1920.php') no-repeat center center; background-size: cover; display: flex; justify-content: center; align-items: center; }
.login-box { background: #f5f5f5; width: 90%; max-width: 700px; border-radius: 4px; overflow: hidden;}
.responsive-flex { display: flex; padding: 0 40px 20px 40px; justify-content: space-between; }
.left-section, .right-section { flex: 1; display: flex; flex-direction: column; justify-content: center;}
.divider { width: 1px; background: #ccc; margin: 0 30px; }
.login-footer { background: #555; display: flex; justify-content: space-around; padding: 15px 0; }
.footer-link { color: white; text-decoration: none; }

/* 上传区域 */
.avatar-uploader { display: flex; justify-content: center; }
.avatar-uploader >>> .el-upload { cursor: pointer; position: relative; overflow: hidden; }
.upload-placeholder {
  border: 1px dashed #666;
  width: 150px; height: 150px;
  display: flex; justify-content: center; align-items: center;
  font-size: 30px; color: #999;
}
.upload-placeholder:hover { border-color: #409EFF; color: #409EFF; }
.avatar-preview {
  width: 150px; height: 150px;
  object-fit: cover;
  border: 1px solid #ddd;
}

@media (max-width: 800px) {
  .responsive-flex { flex-direction: column; padding: 0 20px 20px 20px; }
  .divider { display: none; }
  .upload-section { margin-top: 20px; }
}
</style>
