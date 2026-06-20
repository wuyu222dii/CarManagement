<template>
  <div class="app-container">

    <el-form :model="queryParams" size="small" :inline="true" label-width="68px">
      <el-form-item label="姓名" prop="noticeTitle">
        <el-input v-model="queryParams.noticeTitle" placeholder="请输入姓名" clearable/>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="">搜索</el-button>
      </el-form-item>
    </el-form>

    <!-- <el-row :gutter="10" style="margin-bottom: 8px;">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd">新增</el-button>
      </el-col>
    </el-row> -->

    <el-table v-loading="listLoading" :data="showlist" element-loading-text="Loading">
      <el-table-column align="center" label="ID" width="95">
        <template slot-scope="scope">
          {{ scope.$index + 1 }}
        </template>
      </el-table-column>
      <el-table-column label="姓名">
        <template slot-scope="scope">
          {{ scope.row.name }}
        </template>
      </el-table-column>
      <el-table-column label="年龄" align="center">
        <template slot-scope="scope">
          <span>{{ scope.row.age }}</span>
        </template>
      </el-table-column>
      <el-table-column label="电话" align="center">
        <template slot-scope="scope">
          {{ scope.row.phone }}
        </template>
      </el-table-column>
      <el-table-column label="图片" align="center">
        <template slot-scope="scope">
          <el-image style="width: 20px; height: 20px" :src="scope.row.img" :fit="fit"></el-image>
        </template>
      </el-table-column>
      <el-table-column align="center" prop="created_at" label="昵称" width="200">
        <template slot-scope="scope">
          <span>{{ scope.row.username }}</span>
        </template>
      </el-table-column>
      <el-table-column fixed="right" label="操作" width="200">
        <template slot-scope="scope">
          <el-button type="success" plain icon="el-icon-edit" size="mini" @click="">修改</el-button>
          <el-button type="danger" plain icon="el-icon-delete" size="mini"
                     @click="handleDelete(scope.row.id)">删除
          </el-button>

        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-show="total > 0" :total="total" :current-page.sync="queryParams.pageNum"
                   :page-size="queryParams.pageSize" @current-change="pageNumChange"/>

    <!-- 添加或修改公告对话框 -->
    <el-dialog title="测试" :visible.sync="open" width="780px" append-to-body>
      <el-form ref="form" :model="form" label-width="80px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="公告标题" prop="noticeTitle">
              <el-input v-model="form.noticeTitle" placeholder="请输入公告标题"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="公告类型" prop="noticeType">
              <el-select v-model="form.noticeType" placeholder="请选择公告类型">
                <el-option label="123" value="123"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="内容">
              <el-input v-model="form.noticeTitle" placeholder="请输入公告标题"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="">确 定</el-button>
        <el-button @click="open = false">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {getUserList, addUser, delUser} from "@/api/user";

export default {
  filters: {
    statusFilter(status) {
      const statusMap = {
        published: "success",
        draft: "gray",
        deleted: "danger",
      };
      return statusMap[status];
    },
  },
  data() {
    return {
      open: false,
      form: {},
      // 总条数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
      },
      list: null,
      listLoading: true,
      showlist: null,
    };
  },
  created() {
    this.fetchData();
  },
  methods: {
    handleDelete(id) {
      this.$confirm('此操作将永久删除该文件, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        console.log(id);
        delUser(id).then((response) => {
          this.$message({
            type: 'success',
            message: '删除成功!'
          });
          this.fetchData();
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消删除'
        });
      });
    },
    handleAdd() {
      this.open = true;
      this.addData();
    },
    addData() {
      addUser(this.form)
    },
    pageNumChange() {
      this.showlist = this.list.slice(
        (this.queryParams.pageNum - 1) * this.queryParams.pageSize,
        this.queryParams.pageNum * this.queryParams.pageSize
      );
    },
    pageInfoInit() {
      this.queryParams.pageNum = 1;
      this.queryParams.pageSize = 10;
    },
    fetchData() {
      this.pageInfoInit();
      this.listLoading = true;
      getUserList().then((response) => {
        this.list = response.data;
        this.listLoading = false;
        this.total = this.list.length;
        this.pageNumChange();
      });
    },
  },
};
</script>
