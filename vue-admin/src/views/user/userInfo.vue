<template>
  <div style="width: 100%;height: 60vh;padding: 100px">
    <el-row>
      <el-col :span="6" style="text-align: center">
        <el-image
          style="width: 100%;height: 300px;"
          :src="userInfo.img"
          fit="fill"></el-image>
        <el-upload class="avatar-uploader"
                   action="/api/common/upload"
                   :headers="headers"
                   :show-file-list="false"
                   :on-success="handleAvatarSuccess">
          <el-button type="success">修改头像</el-button>
        </el-upload>
      </el-col>
      <el-divider direction="vertical" style="height: 330px"></el-divider>
      <el-col :span="18">
        <h2 style="text-align: center">用户信息修改</h2>
        <el-form ref="form" :model="form" label-width="80px" style="text-align: center;width: 60%;margin: auto">
          <el-form-item label="用户名">
            <el-input v-model="form.username" disabled></el-input>
          </el-form-item>
          <el-form-item label="手机号">
            <el-input v-model="form.phone"></el-input>
          </el-form-item>
          <div>
            <el-button type="success" @click="updateSubmit">修改</el-button>
            <el-button type="primary" @click="dialogVisible = true">修改密码</el-button>
          </div>
        </el-form>
      </el-col>
    </el-row>

    <el-dialog
      title="修改密码"
      :visible.sync="dialogVisible"
      width="30%"
    >
      <el-form ref="form" :model="form" label-width="80px">
        <el-form-item label="旧密码">
          <el-input v-model="pwdObj.oldPwd" type="password"></el-input>
        </el-form-item>
        <el-form-item label="新密码">
          <el-input v-model="pwdObj.newPwd" type="password"></el-input>
        </el-form-item>
        <el-form-item label="确认密码">
          <el-input v-model="pwdObj.confirmPwd" type="password"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="updatePwd">确 定</el-button>
      </span>
    </el-dialog>

  </div>

</template>

<script>
import {getInfo, updateAdmin, changePwd} from '@/api/admin'
import FileUpload from "@/components/FileUpload/index.vue";
import {getToken} from '@/utils/auth'

export default {
  name: 'UserInfo',
  components: {
    'file-upload': FileUpload,
  },
  data() {
    return {
      dialogVisible: false,
      headers: {
        Authorization: getToken(),
      },
      form: {},
      userInfo: {},
      pwdObj: {
        oldPwd: '',
        newPwd: '',
        confirmPwd: ''
      }
    }
  },
  methods: {
    updatePwd() {
      if (this.pwdObj.confirmPwd !== this.pwdObj.newPwd) {
        this.$message({
          message: '两次密码不一致',
          type: 'error'
        });
      }
      changePwd(this.pwdObj).then((response) => {
        if (response.code == 200) {
          this.$message({
            message: '修改成功',
            type: 'success'
          });
        }
      })
    },
    handleAvatarSuccess(res, file) {
      this.form.img = res.msg;
      localStorage.setItem('userImg', res.msg);
      this.updateSubmit();
    },
    updateSubmit() {
      updateAdmin(this.form).then((response) => {
        this.$message({
          message: '修改成功',
          type: 'success'
        });
        this.getUserInfo();
      })
    },
    getUserInfo() {
      getInfo().then((response) => {
        this.userInfo = response.data;
        this.form = response.data;
      })
    },
  },
  created() {
    this.getUserInfo();
  }
}
</script>
