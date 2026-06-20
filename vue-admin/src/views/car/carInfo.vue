<template>
  <div class="app-container">

    <el-form :model="queryParams" size="small" :inline="true" label-width="68px">
      <el-form-item label="车辆名称" prop="name">
        <el-input v-model="queryParams.name" placeholder="请输入车辆名称" clearable/>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" style="margin-bottom: 8px;">
      <el-col :span="1.5">
        <router-link to="car">
          <el-button type="info" size="mini">返回</el-button>
        </router-link>
      </el-col>
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd">新增</el-button>
      </el-col>
    </el-row>

    <el-table v-loading="listLoading" :data="showlist" element-loading-text="Loading">
      <el-table-column align="center" label="ID" width="95">
        <template slot-scope="scope">
          {{ scope.$index + 1 }}
        </template>
      </el-table-column>
      <el-table-column label="车辆名称" prop="name" align="center"/>
      <el-table-column label="颜色" prop="color" align="center"/>

      <el-table-column label="图片" prop="img" align="center">
        <template slot-scope="scope">
          <el-image style="width: 20px; height: 20px" :src="scope.row.img" fit="fit"></el-image>
        </template>
      </el-table-column>
      <el-table-column label="品牌名称" prop="brandName" align="center"/>
      <el-table-column label="描述" prop="descript" align="center"/>
      <el-table-column label="数量" prop="count" align="center"/>
      <el-table-column label="价格" prop="price" align="center"/>

      <el-table-column fixed="right" label="操作" width="200">
        <template slot-scope="scope">
          <el-button type="success" plain icon="el-icon-edit" size="mini"
                     @click="handleUpdate(scope.row)">修改
          </el-button>
          <el-button type="danger" plain icon="el-icon-delete" size="mini"
                     @click="handleDelete(scope.row.id)">删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination v-show="total > 0" :total="total" :current-page.sync="queryParams.pageNum"
                   :page-size="queryParams.pageSize"/>

    <!-- 添加或修改公告对话框 -->
    <el-dialog title="车系" :visible.sync="dialogFLag" width="40%" append-to-body>
      <el-form ref="form" :model="form" label-width="100px">
        <el-form-item label="车辆名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入系列名称"/>
        </el-form-item>
        <el-form-item label="颜色" prop="color">
          <el-input v-model="form.color" placeholder="请输入颜色"/>
        </el-form-item>
        <el-form-item label="图片" prop="imageUrl">
          <file-upload @imageUrlChange="getImageValue"/>
        </el-form-item>
        <el-form-item label="品牌名称" prop="brandName">
          <el-input v-model="form.brandName" placeholder="请输入品牌名称"/>
        </el-form-item>
        <el-form-item label="描述" prop="descript">
          <el-input type="textarea" :rows="2" v-model="form.descript" placeholder="请输入车辆描述"/>
        </el-form-item>
        <el-form-item label="数量" prop="count">
          <el-input-number v-model="form.count" :min="1" :max="1000" label="数量"></el-input-number>
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number v-model="form.price" :precision="2" :step="0.1"></el-input-number>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="handleEdit">确 定</el-button>
        <el-button @click="dialogFLag = false">取 消</el-button>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import {list, update, del, add, query} from "@/api/carInfo";
import FileUpload from "@/components/FileUpload/index.vue";

export default {
  name: "CarInfo",
  components: {
    "file-upload": FileUpload,
  },
  computed: {
    // 组合需要监听的变量
    pageData() {
      return [this.queryParams.pageNum, this.queryParams.pageSize, this.data];
    },
  },
  data() {
    return {
      carId: 0,
      imageUrl: "",
      dialogFLag: false,
      form: {},
      listLoading: false,
      total: 0,
      data: [],
      showlist: [],
      queryParams: {
        pageSize: 10,
        pageNum: 1,
        carId: 0
      },
    };
  },
  created() {
    this.carId = this.$route.query.id;
    this.list();
  },
  methods: {
    handleQuery() {
      query(this.queryParams).then((response) => {
        this.data = response.data;
        this.total = response.data.length;
      });
    },
    handleAdd() {
      this.form = {};
      this.form.carId = this.carId;
      this.dialogFLag = true;
    },
    handleDelete(id) {
      this.$confirm("此操作将永久删除该文件, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          console.log(id);
          del(id).then((response) => {
            this.$message({
              type: "success",
              message: "删除成功!",
            });
            this.list();
          });
        })
        .catch(() => {
          this.$message({
            type: "info",
            message: "已取消删除",
          });
        });
    },
    handleEdit() {
      if (this.form.id == null) {
        add(this.form).then((response) => {
          if (response.code == 200) {
            this.$message({
              type: "success",
              message: "修改成功!",
            });
            this.dialogFLag = false;
            this.list();
          } else {
            this.$message({
              type: "wran",
              message: response.msg,
            });
          }
        });
      } else {
        update(this.form).then((response) => {
          if (response.code == 200) {
            this.$message({
              type: "success",
              message: "修改成功!",
            });
            this.dialogFLag = false;
            this.list();
          } else {
            this.$message({
              type: "wran",
              message: response.msg,
            });
          }
        });
      }
    },
    handleUpdate(row) {
      this.dialogFLag = true;
      this.form = structuredClone(row);
    },
    getImageValue(value) {
      console.log(value);
      this.form.img = value;
    },
    list() {
      this.queryParams.carId = this.carId;
      query(this.queryParams).then((response) => {
        this.data = response.data;
        this.total = response.data.length;
      });
    },
  },
  watch: {
    pageData: {
      handler(
        [newPageNum, newPageSize, newData],
        [oldPageNum, oldPageSize, oldData]
      ) {
        this.showlist = this.data.slice(
          (this.queryParams.pageNum - 1) * this.queryParams.pageSize,
          this.queryParams.pageNum * this.queryParams.pageSize
        );
      },
    },
    total: {
      handler([newTotal], [oldTotal]) {
        this.queryParams.pageNum = 1;
        this.queryParams.pageSize = 10;
      },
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
