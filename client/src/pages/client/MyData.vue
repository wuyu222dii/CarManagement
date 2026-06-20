<template>
  <div class="MyData">
    <ul>
      <li>
        <span>用户头像</span>
          <img :src="headimg" @click="openDialog"/>
      </li>
      <li>
        <span>账号</span>
        <p>{{ username }}</p>
      </li>
      <li>
        <span>昵称</span>
        <input type="text" v-model="name"/>
      </li>
      <li>
        <span>年龄</span>
        <input type="text" v-model="age"/>
      </li>
      <li>
        <span>联系电话</span>
        <input type="text" v-model="phone"/>
      </li>
      <li>
        <span>密码</span>
        <button @click="showPopup">修改密码</button>
      </li>
    </ul>
    <button @click="updateUserData" class="saveBtn">保存</button>
    <Popup title="修改密码" @popupClose="closePopup" v-show="popupShow">
      <div class="popupContent" slot="popupContent">
        <input type="password" v-model="oldPwd" placeholder="请输入原密码"/>
        <input type="password" v-model="newPwd" placeholder="请输入新密码"/>
        <input type="password" v-model="confirmPwd" placeholder="请再次输入新密码"/>
        <button @click="updatePwd">确认修改</button>
      </div>
    </Popup>

    <el-dialog width="10%" :visible.sync="dialogTableVisible">
      <el-upload
        class="avatar-uploader"
        action="/api/common/upload"
        :show-file-list="false"
        :headers="headers"
        :on-success="handleAvatarSuccess">
        <span>上传头像</span>
        <div style="height: 20px"></div>
        <img v-if="imageUrl" :src="imageUrl" class="avatar">
        <i v-else class="el-icon-plus avatar-uploader-icon"></i>
      </el-upload>
    </el-dialog>
  </div>
</template>

<script>
import {mapState, mapMutations} from 'vuex';
import {userInfo, changePwd, updateMe} from '../../api/user';

import Popup from '../../components/Popup';
import {getToken} from "../../util/auth";

export default {
  name: 'MyData',
  components: {
    Popup
  },
  computed: {
    ...mapState([
      'clientToken'
    ]),
  },
  data() {
    return {
      dialogTableVisible:false,
      id: '',
      headimg: '',
      email: '',
      nickname: '',
      recipient: '',
      address: '',
      phone: '',
      age: '',
      popupShow: false,
      oldPwd: '',
      newPwd: '',
      confirmPwd: '',
      imageUrl:'',
      headers: {
        Authorization: getToken(),
      },
    }
  },

  methods: {
    ...mapMutations({
      setClientName: 'SET_CLIENT_NAME',
    }),
    openDialog(){
      this.dialogTableVisible = true;
    },
    updateUserData() {
      var data = {
        "age": this.age,
        "phone": this.phone,
        "name": this.name
      }
      updateMe(data).then((response) => {
        if (response.code == 200) {
          this.$message({
            message: "修改信息成功",
            type: 'success'
          });
          localStorage.setItem("username",this.name);

        } else {
          this.$message({
            message: "修改失败，请重试",
            type: 'warn'
          });
        }
      })
    },
    updateImg(){
      this.headimg = this.imageUrl;
      var data = {
        "img":this.imageUrl
      }
      updateMe(data).then((response) => {
        if (response.code == 200) {
          this.$message({
            message: "修改信息成功",
            type: 'success'
          });
          localStorage.setItem("userImg",this.imageUrl);
        } else {
          this.$message({
            message: "修改失败，请重试",
            type: 'warn'
          });
        }
      })
      this.dialogTableVisible = false;
    },
    closePopup() {
      this.popupShow = false;
    },
    showPopup() {
      this.popupShow = true;
    },
    handleAvatarSuccess(res, file) {
      this.imageUrl = res.msg;
      this.updateImg();
    },
    updatePwd() {
      if (this.confirmPwd != this.newPwd) {
        this.$message({
          message: "两次密码输入不一致，请重新输入",
          type: 'warn'
        });
        return;
      }
      var data = {
        "oldPwd": this.oldPwd,
        "newPwd": this.newPwd
      }
      changePwd(data).then((response) => {
        if (response.code == 200) {
          this.$message({
            message: response.msg,
            type: 'success'
          });
          this.closePopup();
        } else {
          this.$message({
            message: response.msg,
            type: 'warn'
          });
        }
      })
    }
  },

  mounted() {
    userInfo().then((response) => {
      var data = response.data;
      this.username = data.username;
      this.name = data.name;
      this.headimg = data.img;
      this.phone = data.phone;
      this.age = data.age;
    })
  }
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.MyData {
  ul {
    width: 100%;
    overflow: hidden;

    li {
      margin-bottom: 30px;

      &:first-child {
        height: 60px;
        line-height: 60px;

        span {
          position: relative;
          bottom: 18px;
        }
      }

      span {
        display: inline-block;
        width: 100px;
        height: 20px;
      }

      img {
        display: inline-block;
        width: 60px;
        height: 60px;
        border-radius: 50%;
      }

      p {
        display: inline-block;
      }

      input {
        width: 280px;
        border: none;
        text-align: center;
        border-bottom: 2px solid @thirdColor;
      }

      .long {
      }

      button {
        background-color: white;
        border: 1px solid @thirdColor;
        color: @thirdColor;
        width: 80px;
        height: 30px;
      }
    }
  }

  .saveBtn {
    background-color: @thirdColor;
    border: none;
    color: white;
    width: 110px;
    height: 35px;
    display: block;
    margin: 10px auto;
  }

  .popupContent {
    padding: 20px;

    input {
      display: block;
      border: none;
      border-bottom: 1px solid #313541;
      margin-bottom: 16px;
      font-size: 13px;
      padding: 5px;
      width: 200px;
    }

    button {
      background-color: #333333;
      border: none;
      color: white;
      width: 80px;
      height: 32px;
      display: block;
      margin: 20px auto 5px;
    }
  }
}

.avatar-uploader .el-upload {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}
.avatar-uploader .el-upload:hover {
  border-color: #409EFF;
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
