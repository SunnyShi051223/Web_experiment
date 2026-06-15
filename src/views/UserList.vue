<template>
  <div>
    <h2 style="text-align: center;">用户管理</h2>
    <el-card style="border: 2px solid #ff4d4f;">
      <div style="margin-bottom: 15px; display: flex; justify-content: space-between; flex-wrap: wrap; gap: 10px;">
        <el-button type="primary" plain icon="el-icon-plus" v-if="isAdmin">新增</el-button>
        <el-input placeholder="请输入用户名" v-model="keyword" style="width: 300px;" clearable @clear="fetchUsers" @keyup.enter.native="fetchUsers" v-if="isAdmin">
          <el-button slot="append" type="primary" @click="fetchUsers">搜索</el-button>
        </el-input>
      </div>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="index" label="序号" width="60"></el-table-column>
        <el-table-column prop="username" label="用户名" width="120"></el-table-column>
        <el-table-column prop="email" label="邮箱" min-width="180"></el-table-column>
        <el-table-column prop="birthday" label="出生日期" width="120"></el-table-column>
        <el-table-column prop="role" label="角色" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.role === 'admin' ? 'danger' : 'success'" size="small">
              {{ scope.row.role === 'admin' ? '管理员' : '用户' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="注册时间" width="180"></el-table-column>
        <el-table-column label="操作" width="150">
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color: red;" v-if="isAdmin" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div style="margin-top: 20px; text-align: center;" v-if="isAdmin">
        <el-pagination layout="total, sizes, prev, pager, next" :total="total" :page-sizes="[5, 10, 20]" :page-size="pageSize" @current-change="handlePageChange" @size-change="handleSizeChange"></el-pagination>
      </div>
    </el-card>

    <!-- 编辑用户对话框 -->
    <el-dialog title="编辑个人信息" :visible.sync="editDialogVisible" width="450px">
      <el-form :model="editForm" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="editForm.username" disabled></el-input>
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="editForm.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="出生日期">
          <el-date-picker v-model="editForm.birthday" type="date" placeholder="选择日期" value-format="yyyy-MM-dd" style="width:100%;"></el-date-picker>
        </el-form-item>
        <el-form-item label="头像">
          <el-upload
            class="avatar-uploader"
            action="/api/user/upload"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
            :before-upload="beforeAvatarUpload">
            <img v-if="editForm.avatar" :src="editForm.avatar" class="avatar-preview">
            <div v-else class="upload-placeholder"><i class="el-icon-plus"></i></div>
          </el-upload>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="editDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitEdit">保 存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getUserList, updateUserProfile, deleteUser } from '../api'

export default {
  data() {
    return {
      tableData: [],
      total: 0,
      page: 1,
      pageSize: 5,
      keyword: '',
      userInfo: {},
      isAdmin: false,
      editDialogVisible: false,
      editForm: { id: '', username: '', email: '', birthday: '', avatar: '' }
    }
  },
  created() {
    const info = localStorage.getItem('userInfo');
    if (info) {
      this.userInfo = JSON.parse(info);
      this.isAdmin = this.userInfo.role === 'admin';
    }
    this.fetchUsers();
  },
  methods: {
    async fetchUsers() {
      try {
        const res = await getUserList(this.page, this.pageSize, this.keyword, this.userInfo.id, this.userInfo.role);
        if (res.data.code === 200) {
          this.tableData = res.data.data.list;
          this.total = res.data.data.total;
        }
      } catch (e) {
        this.$message.error('获取用户列表失败');
      }
    },
    handleEdit(row) {
      this.editForm = { id: row.id, username: row.username, email: row.email, birthday: row.birthday, avatar: row.avatar };
      this.editDialogVisible = true;
    },
    handleDelete(row) {
      this.$confirm('确定删除用户 "' + row.username + '" ?', '提示', { type: 'warning' })
        .then(async () => {
          const res = await deleteUser(row.id);
          if (res.data.code === 200) { this.$message.success('删除成功'); this.fetchUsers(); }
          else { this.$message.error(res.data.message); }
        }).catch(() => {});
    },
    beforeAvatarUpload(file) {
      const isImage = file.type.startsWith('image/');
      const isLt2M = file.size / 1024 / 1024 < 2;
      if (!isImage) { this.$message.error('只能上传图片'); return false; }
      if (!isLt2M) { this.$message.error('图片不能超过2MB'); return false; }
      return true;
    },
    handleAvatarSuccess(res) {
      if (res.code === 200) {
        this.editForm.avatar = res.data;
        this.$message.success('头像上传成功');
      }
    },
    async submitEdit() {
      try {
        const res = await updateUserProfile(this.editForm.id, this.editForm.email, this.editForm.birthday, this.editForm.avatar);
        if (res.data.code === 200) {
          this.$message.success('保存成功');
          this.editDialogVisible = false;
          // 如果编辑的是自己，更新localStorage
          if (this.editForm.id === this.userInfo.id) {
            this.userInfo.email = this.editForm.email;
            this.userInfo.birthday = this.editForm.birthday;
            this.userInfo.avatar = this.editForm.avatar;
            localStorage.setItem('userInfo', JSON.stringify(this.userInfo));
          }
          this.fetchUsers();
        } else {
          this.$message.error(res.data.message);
        }
      } catch (e) {
        this.$message.error('保存失败');
      }
    },
    handlePageChange(val) { this.page = val; this.fetchUsers(); },
    handleSizeChange(val) { this.pageSize = val; this.page = 1; this.fetchUsers(); }
  }
}
</script>

<style scoped>
.avatar-uploader { display: flex; justify-content: center; }
.avatar-uploader >>> .el-upload { cursor: pointer; }
.upload-placeholder { border: 1px dashed #666; width: 100px; height: 100px; display: flex; justify-content: center; align-items: center; font-size: 24px; color: #999; }
.avatar-preview { width: 100px; height: 100px; object-fit: cover; border: 1px solid #ddd; }
@media (max-width: 800px) {
  .el-table { overflow-x: auto; }
  .el-card { overflow-x: auto; }
}
</style>
