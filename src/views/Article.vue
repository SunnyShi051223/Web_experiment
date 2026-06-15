<template>
  <div>
    <h2 style="text-align: center;">文章管理</h2>
    <el-card style="border: 2px solid #409EFF;">
      <div style="margin-bottom: 15px; display: flex; justify-content: space-between; flex-wrap: wrap; gap: 10px;">
        <el-button type="primary" plain icon="el-icon-plus" @click="showAddDialog">新增文章</el-button>
        <el-input placeholder="请输入文章标题" v-model="keyword" style="width: 300px;" clearable @clear="fetchArticles" @keyup.enter.native="fetchArticles">
          <el-button slot="append" type="primary" @click="fetchArticles">搜索</el-button>
        </el-input>
      </div>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="index" label="序号" width="60"></el-table-column>
        <el-table-column prop="title" label="文章标题" min-width="200">
          <template slot-scope="scope">
            <span class="article-title" @click="showDetail(scope.row)">{{ scope.row.title }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="author" label="作者" width="100"></el-table-column>
        <el-table-column prop="date" label="发布日期" width="180"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '已发布' ? 'success' : 'info'">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="showEditDialog(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color: red;" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div style="margin-top: 20px; text-align: center;">
        <el-pagination layout="total, sizes, prev, pager, next" :total="total" :page-sizes="[5, 10, 20]" :page-size="pageSize" @current-change="handlePageChange" @size-change="handleSizeChange"></el-pagination>
      </div>
    </el-card>

    <!-- 新增/编辑文章对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="articleForm" :rules="articleRules" ref="articleForm" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="articleForm.title" placeholder="请输入文章标题"></el-input>
        </el-form-item>
        <el-form-item label="作者" prop="author">
          <el-input v-model="articleForm.author" placeholder="请输入作者"></el-input>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input type="textarea" v-model="articleForm.content" :rows="6" placeholder="请输入文章内容"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="articleForm.status" style="width:100%;">
            <el-option label="草稿" value="草稿"></el-option>
            <el-option label="已发布" value="已发布"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitArticle">确 定</el-button>
      </div>
    </el-dialog>

    <!-- 文章详情对话框 -->
    <el-dialog title="文章详情" :visible.sync="detailVisible" width="600px">
      <h3 style="margin:0 0 10px 0;">{{ detailData.title }}</h3>
      <div style="color:#999; font-size:13px; margin-bottom:15px;">
        <span>作者：{{ detailData.author }}</span>
        <span style="margin-left:20px;">日期：{{ detailData.date }}</span>
        <el-tag :type="detailData.status === '已发布' ? 'success' : 'info'" size="mini" style="margin-left:20px;">{{ detailData.status }}</el-tag>
      </div>
      <el-divider></el-divider>
      <div style="line-height:1.8; color:#333; white-space:pre-wrap;">{{ detailData.content }}</div>
    </el-dialog>
  </div>
</template>

<script>
import { getArticleList, addArticle, updateArticle, deleteArticle } from '../api'

export default {
  data() {
    return {
      tableData: [],
      total: 0,
      page: 1,
      pageSize: 5,
      keyword: '',
      userInfo: {},
      dialogVisible: false,
      dialogTitle: '新增文章',
      isEdit: false,
      articleForm: { id: '', title: '', author: '', content: '', status: '草稿' },
      articleRules: {
        title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
        author: [{ required: true, message: '请输入作者', trigger: 'blur' }]
      },
      detailVisible: false,
      detailData: { title: '', author: '', date: '', status: '', content: '' }
    }
  },
  created() {
    const info = localStorage.getItem('userInfo');
    if (info) this.userInfo = JSON.parse(info);
    this.fetchArticles();
  },
  methods: {
    async fetchArticles() {
      try {
        const res = await getArticleList(this.page, this.pageSize, this.keyword, this.userInfo.id, this.userInfo.role);
        if (res.data.code === 200) {
          this.tableData = res.data.data.list.map(a => ({
            id: a.id,
            title: a.title || '',
            author: a.author || '',
            date: a.createTime || '',
            status: a.status || '草稿',
            content: a.content || ''
          }));
          this.total = res.data.data.total;
        }
      } catch (e) {
        this.$message.error('获取文章列表失败');
      }
    },
    showAddDialog() {
      this.dialogTitle = '新增文章';
      this.isEdit = false;
      this.articleForm = { id: '', title: '', author: this.userInfo.username || '', content: '', status: '草稿' };
      this.dialogVisible = true;
    },
    showEditDialog(row) {
      this.dialogTitle = '编辑文章';
      this.isEdit = true;
      this.articleForm = { id: row.id, title: row.title, author: row.author, content: row.content, status: row.status };
      this.dialogVisible = true;
    },
    showDetail(row) {
      this.detailData = { title: row.title, author: row.author, date: row.date, status: row.status, content: row.content };
      this.detailVisible = true;
    },
    submitArticle() {
      this.$refs.articleForm.validate(async (valid) => {
        if (!valid) return;
        try {
          let res;
          if (this.isEdit) {
            res = await updateArticle({
              id: this.articleForm.id,
              title: this.articleForm.title,
              content: this.articleForm.content,
              status: this.articleForm.status
            });
          } else {
            res = await addArticle({
              title: this.articleForm.title,
              author: this.articleForm.author,
              content: this.articleForm.content,
              status: this.articleForm.status,
              userId: this.userInfo.id
            });
          }
          if (res.data.code === 200) {
            this.$message.success(this.isEdit ? '更新成功' : '新增成功');
            this.dialogVisible = false;
            this.fetchArticles();
          } else {
            this.$message.error(res.data.message);
          }
        } catch (e) {
          this.$message.error('操作失败');
        }
      });
    },
    handleDelete(row) {
      this.$confirm('确定删除文章 "' + row.title + '" ?', '提示', { type: 'warning' })
        .then(async () => {
          const res = await deleteArticle(row.id);
          if (res.data.code === 200) { this.$message.success('删除成功'); this.fetchArticles(); }
          else { this.$message.error(res.data.message); }
        }).catch(() => {});
    },
    handlePageChange(val) { this.page = val; this.fetchArticles(); },
    handleSizeChange(val) { this.pageSize = val; this.page = 1; this.fetchArticles(); }
  }
}
</script>

<style scoped>
.article-title { color: #409EFF; cursor: pointer; }
.article-title:hover { text-decoration: underline; }
@media (max-width: 800px) {
  .el-table { overflow-x: auto; }
  .el-card { overflow-x: auto; }
}
</style>
