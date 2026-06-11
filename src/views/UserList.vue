<template>
  <div>
    <h2 style="text-align: center;">用户管理</h2>
    <el-card style="border: 2px solid #ff4d4f;">
      <div style="margin-bottom: 15px; display: flex; justify-content: space-between;">
        <el-button type="primary" plain icon="el-icon-plus">新增</el-button>
        <el-input placeholder="请输入昵称" style="width: 300px;">
          <el-button slot="append" type="primary">搜索</el-button>
        </el-input>
      </div>

      <el-table :data="tableData" border style="width: 100%">
        <el-table-column type="index" label="序号" width="50"></el-table-column>
        <el-table-column prop="date" label="日期" width="180"></el-table-column>
        <el-table-column prop="name" label="姓名" width="120"></el-table-column>
        <el-table-column prop="province" label="省份" width="120"></el-table-column>
        <el-table-column prop="city" label="市区" width="120"></el-table-column>
        <el-table-column prop="address" label="地址"></el-table-column>
        <el-table-column prop="zip" label="邮编" width="120"></el-table-column>
        <el-table-column label="操作" width="150">
          <template slot-scope="scope">
            <el-button type="text" size="small">编辑</el-button>
            <el-button type="text" size="small" style="color: red;">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div style="margin-top: 20px; text-align: center;">
        <el-pagination layout="total, sizes, prev, pager, next" :total="14" :page-sizes="[5, 10, 20]" :page-size="5"></el-pagination>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  data() {
    return {
      tableData: Array(5).fill({
        date: '2016-05-03 08:00:00',
        name: '王小虎',
        province: '上海',
        city: '普陀区',
        address: '上海市普陀区金沙江路 1518 弄',
        zip: 200333
      })
    }
  }
}
</script>