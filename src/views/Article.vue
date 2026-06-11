<template>
  <div>
    <h2 style="text-align: center;">文章管理</h2>
    <el-card style="border: 2px solid #409EFF;">
      <div style="margin-bottom: 15px; display: flex; justify-content: space-between;">
        <el-button type="primary" plain icon="el-icon-plus">新增文章</el-button>
        <el-input placeholder="请输入文章标题" style="width: 300px;">
          <el-button slot="append" type="primary">搜索</el-button>
        </el-input>
      </div>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="index" label="序号" width="60"></el-table-column>
        <el-table-column prop="title" label="文章标题"></el-table-column>
        <el-table-column prop="author" label="作者" width="100"></el-table-column>
        <el-table-column prop="date" label="发布日期" width="180"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === '已发布' ? 'success' : 'info'">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template slot-scope="scope">
            <el-button type="text" size="small">编辑</el-button>
            <el-button type="text" size="small" style="color: red;">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div style="margin-top: 20px; text-align: center;">
        <el-pagination layout="total, sizes, prev, pager, next" :total="10" :page-sizes="[5, 10, 20]" :page-size="5"></el-pagination>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  data() {
    return {
      tableData: [
        { title: 'Vue入门教程', author: '张三', date: '2026-05-01 10:00:00', status: '已发布' },
        { title: 'Element UI使用指南', author: '李四', date: '2026-05-02 14:30:00', status: '已发布' },
        { title: 'JavaScript基础', author: '王五', date: '2026-05-03 09:00:00', status: '草稿' },
        { title: 'CSS响应式布局', author: '赵六', date: '2026-05-04 16:00:00', status: '已发布' },
        { title: 'HTML5新特性', author: '孙七', date: '2026-05-05 11:00:00', status: '草稿' }
      ]
    }
  }
}
</script>
