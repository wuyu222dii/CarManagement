<template>
  <div class="app-container">

    <el-form :model="queryParams"
             size="small"
             :inline="true"
             label-width="68px">
      <el-form-item label="姓名"
                    prop="noticeTitle">
        <el-input v-model="queryParams.username"
                  placeholder="请输入姓名"
                  clearable/>
      </el-form-item>

      <el-form-item>
        <el-button type="primary"
                   icon="el-icon-search"
                   size="mini"
                   @click="queryByUserName">搜索
        </el-button>
      </el-form-item>
    </el-form>

    <!-- <el-row :gutter="10" style="margin-bottom: 8px;">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd">新增</el-button>
      </el-col>
    </el-row> -->

    <el-table v-loading="listLoading"
              :data="showlist"
              element-loading-text="Loading">
      <el-table-column align="center"
                       label="ID"
                       width="95">
        <template slot-scope="scope">
          {{ scope.$index + 1 }}
        </template>
      </el-table-column>
      <el-table-column align="center"
                       prop="username"
                       label="昵称"/>
      <el-table-column label="姓名"
                       prop="name"/>
      <el-table-column label="年龄"
                       prop="age"
                       align="center"/>

      <el-table-column label="电话"
                       prop="phone"
                       align="center"/>

      <el-table-column label="头像"
                       prop="img"
                       align="center">
        <template slot-scope="scope">
          <el-image style="width: 20px; height: 20px"
                    :src="scope.row.img"
                    fit="fit"></el-image>
        </template>
      </el-table-column>

      <el-table-column fixed="right"
                       label="操作"
                       width="200">
        <template slot-scope="scope">
          <el-button type="success"
                     plain
                     icon="el-icon-edit"
                     size="mini"
                     @click="handleUpdate(scope.row)">修改
          </el-button>
          <el-button type="danger"
                     plain
                     icon="el-icon-delete"
                     size="mini"
                     @click="handleDelete(scope.row.id)">删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-show="total > 0"
                   :total="total"
                   :current-page.sync="queryParams.pageNum"
                   :page-size="queryParams.pageSize"
                   @current-change="pageNumChange"/>

    <!-- 添加或修改公告对话框 -->
    <el-dialog title="测试"
               :visible.sync="open"
               width="40%"
               append-to-body>
      <el-form ref="form"
               :model="form"
               label-width="100px">
        <el-form-item label="姓名"
                      prop="name">
          <el-input v-model="form.name"
                    placeholder="请输入姓名"/>
        </el-form-item>
        <el-form-item label="年龄"
                      prop="age">
          <el-input v-model.number="form.age"
                    placeholder="请输入年龄"></el-input>
        </el-form-item>
        <el-form-item label="电话"
                      prop="phone">
          <el-input v-model="form.phone"
                    placeholder="请输入电话"/>
        </el-form-item>

        <el-form-item label="头像"
                      prop="imageUrl">
          <file-upload @imageUrlChange="getImageValue"/>
        </el-form-item>

        <el-form-item label="昵称"
                      prop="username">
          <el-input v-model="form.username"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer"
           class="dialog-footer">
        <el-button type="primary"
                   @click="updateSubmit">确 定
        </el-button>
        <el-button @click="open = false">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {
  getUserList,
  addUser,
  delUser,
  updateUser,
  queryByUserName,
} from "@/api/user";
import FileUpload from "@/components/FileUpload/index.vue";

export default {
  name: "User",
  components: {
    "file-upload": FileUpload,
  },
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
      headers: {
        Authorization: "",
      },
      imageUrl: "",
      open: false,
      form: {},
      // 总条数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        username: "",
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
    queryByUserName() {
      this.pageInfoInit();
      this.listLoading = true;
      queryByUserName(this.queryParams).then((response) => {
        this.list = response.data;
        this.listLoading = false;
        this.total = this.list.length;
        this.pageNumChange();
      });
    },
    updateSubmit() {
      updateUser(this.form).then((response) => {
        if (response.code == 200) {
          this.$message({
            type: "success",
            message: "修改成功!",
          });
          this.open = false;
        } else {
          this.$message({
            type: "wran",
            message: response.msg,
          });
        }
      });
    },
    getImageValue(value) {
      console.log(value);
      this.form.img = value;
    },
    handleUpdate(row) {
      this.open = true;
      var data = row;
      this.form = data;
      this.imageUrl = row.imageUrl;
    },
    handleDelete(id) {
      this.$confirm("此操作将永久删除该文件, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          console.log(id);
          delUser(id).then((response) => {
            this.$message({
              type: "success",
              message: "删除成功!",
            });
            this.fetchData();
          });
        })
        .catch(() => {
          this.$message({
            type: "info",
            message: "已取消删除",
          });
        });
    },
    handleAdd() {
      this.open = true;
      this.addData();
    },
    addData() {
      addUser(this.form);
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

    handleAvatarSuccess(res, file) {
      this.imageUrl = URL.createObjectURL(file.raw);
    },
    beforeAvatarUpload(file) {
      const isLt2M = file.size / 1024 / 1024 < 5;

      if (!isLt2M) {
        this.$message.error("上传头像图片大小不能超过5MB!");
      }
      return isJPG && isLt2M;
    },
  },
};
</script>
<style>
.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}

.avatar-uploader .el-upload:hover {
  border-color: #409eff;
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  line-height: 178px;
  text-align: center;
}

.avatar {
  width: 178px;
  height: 178px;
  display: block;
}
</style>
