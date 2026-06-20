<template>
  <div class="app-container">

    <el-form :model="queryParams" size="small" :inline="true" label-width="68px">
      <el-form-item label="配件名称" prop="accessoryName">
        <el-input v-model="queryParams.accessoryName" placeholder="请输入配件名称" clearable/>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" style="margin-bottom: 8px;">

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

      <el-table-column label="配件分类" prop="accessoryType" align="center"/>
      <el-table-column label="配件名称" prop="accessoryName" align="center"/>
      <el-table-column label="配件描述" prop="accessoryContent" align="center"/>
      <el-table-column label="配件价格" prop="accessoryPrice" align="center"/>


      <el-table-column label="配件图片" prop="img" align="center">
        <template slot-scope="scope">
          <el-image style="width: 100px; height: 100px" :src="scope.row.accessoryImg" fit="fit"></el-image>
        </template>
      </el-table-column>


      <el-table-column fixed="right" label="操作" width="300">
        <template slot-scope="scope">
          <el-button type="success" plain icon="el-icon-edit" size="mini" style="margin-left: 10px;"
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
    <el-dialog title="配件信息" :visible.sync="dialogFLag"  width="40%" append-to-body>
      <el-form  class="demo-form-inline" ref="ruleForm" label-width="80px">
         <el-form-item label="配件分类" prop="accessoryType">
              <el-select v-model="form.accessoryType" placeholder="请选择配件分类">
                <el-option
                  v-for="item in options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
          </el-form-item>
          <el-form-item label="配件名称" prop="accessoryName">
              <el-input placeholder="请输入配件名称" v-model="form.accessoryName"></el-input>
          </el-form-item>
          <el-form-item label="配件描述" prop="accessoryContent">
              <el-input type="textarea" placeholder="请输入配件描述" v-model="form.accessoryContent"></el-input>
          </el-form-item>
          <el-form-item label="配件价格" prop="accessoryPrice">
              <el-input-number size="medium" placeholder="请输入配件价格" v-model="form.accessoryPrice" :min="0"></el-input-number>
          </el-form-item>
          <el-form-item label="配件图片" prop="accessoryImg">
            <file-upload @imageUrlChange="getImageValue" :imageUrl="form.accessoryImg"/>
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
import {list, saveOrUpdate, del, query} from "@/api/accessory";
import FileUpload from "@/components/FileUpload/index.vue";

export default {
  name: "Accessory",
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
      options: [{
          value: '内饰',
          label: '内饰'
        }, {
          value: '轮毂',
          label: '轮毂'
        }, {
          value: '制动器',
          label: '制动器'
        }],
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
      },
    };
  },
  created() {
    this.list();
  },
  methods: {
    handleQuery() {
      query(this.queryParams).then((response) => {
        this.data = response.data;
        this.total = 0 | response.data.length;
      });
    },
    handleAdd() {
      this.form = {};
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
        saveOrUpdate(this.form).then((response) => {
          if (response.code == 200) {
            this.$message({
              type: "success",
              message: "操作成功!",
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
    },
    handleUpdate(row) {
      this.dialogFLag = true;
      this.form = structuredClone(row);
    },
    getImageValue(value) {
      this.form.accessoryImg = value;
    },
    list() {
      list().then((response) => {
        this.data = response.data;
        this.total = 0 | response.data.length;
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
      handler() {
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
