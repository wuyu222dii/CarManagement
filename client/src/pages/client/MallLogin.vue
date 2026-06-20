<template>
  <div class="ClientLogin" :style="{ minHeight: height + 'px' }">
    <div class="login-bg"/>
    <div class="content">
      <div class="login-card">
        <h3>新能源汽车销售平台</h3>
        <p class="subtitle">欢迎登录 / 注册</p>
        <div class="tag">
          <span @click="setIndex(0)" :class="{ selected: curIndex === 0 }">登录</span>
          <span @click="setIndex(1)" :class="{ selected: curIndex === 1 }">注册</span>
        </div>
        <div class="formBox" v-show="curIndex === 0">
          <input ref="account" type="text" placeholder="账号"/>
          <input ref="pwd" type="password" placeholder="密码"/>
          <button class="primary-btn" @click="handleLogin">登录</button>
        </div>
        <div class="formBox" v-show="curIndex === 1">
          <input ref="name" type="text" placeholder="昵称"/>
          <input ref="age" type="text" placeholder="年龄"/>
          <input ref="username" type="text" placeholder="用户名"/>
          <input ref="password" type="password" placeholder="密码"/>
          <input ref="phone" type="text" placeholder="手机号"/>
          <el-upload
            class="upload-demo"
            :headers="headers"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
            action="/api/common/upload">
            <el-button size="small" type="primary" plain>上传头像</el-button>
          </el-upload>
          <button class="primary-btn" @click="signup">注册</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import {mapMutations} from 'vuex'
import {getClientSize} from '../../util/util';
import {signup} from '../../api/client';
import {login, register} from '../../api/user';
import {getToken} from "../../util/auth";

export default {
  name: 'ClientLogin',
  computed: {
    width() {
      return getClientSize().width;
    },
    height() {
      return getClientSize().height;
    },
  },
  data() {
    return {
      userImg: "",
      headers: {
        Authorization: getToken(),
      },
      curIndex: 0
    }
  },
  methods: {
    handleAvatarSuccess(res) {
      this.userImg = res.msg;
      this.$message({message: "上传成功", type: 'success'});
    },
    ...mapMutations({
      setClientName: 'SET_CLIENT_NAME',
      setClientToken: 'SET_CLIENT_TOKEN'
    }),
    setIndex(index) {
      if (index === this.curIndex) return;
      this.curIndex = index;
    },
    handleLogin() {
      const account = this.$refs.account.value;
      const pwd = this.$refs.pwd.value;
      login({username: account.trim(), password: pwd}).then(response => {
        const {data} = response
        localStorage.setItem("username", data.user.name);
        localStorage.setItem("userImg", data.user.img);
        this.setClientToken(data.token);
        this.$router.push('/');
      }).catch(() => {})
    },
    signup() {
      register({
        name: this.$refs.name.value,
        username: this.$refs.username.value,
        password: this.$refs.password.value,
        phone: this.$refs.phone.value,
        age: this.$refs.age.value,
        img: this.userImg,
      }).then(() => {
        this.$message({message: "注册成功", type: 'success'});
        this.$router.push('/');
      }).catch((e) => {
        alert(e)
      })
    }
  }
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.ClientLogin {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  background: @pageBg;
  overflow: hidden;

  .login-bg {
    position: absolute;
    inset: 0;
    background:
      radial-gradient(ellipse at 20% 50%, fade(@brandPrimary, 12%) 0%, transparent 50%),
      radial-gradient(ellipse at 80% 20%, fade(@secondColor, 10%) 0%, transparent 45%),
      @pageBg;
  }

  .content {
    position: relative;
    z-index: 1;
    width: 100%;
    max-width: 420px;
    padding: 24px;
  }

  .login-card {
    background: @cardBg;
    border-radius: @radiusLg;
    padding: 36px 32px 32px;
    box-shadow: @shadowLg;
    border: 1px solid @borderLight;
    text-align: center;

    h3 {
      color: @brandPrimaryDark;
      font-size: 22px;
      font-weight: 600;
      margin: 0 0 8px;
      line-height: 1.3;
    }

    .subtitle {
      color: @fontDefaultColor;
      font-size: 14px;
      margin: 0 0 24px;
    }
  }

  .tag {
    display: flex;
    justify-content: center;
    gap: 32px;
    margin-bottom: 24px;
    border-bottom: 1px solid @borderLight;

    span {
      padding: 0 4px 12px;
      cursor: pointer;
      color: @fontDefaultColor;
      font-size: 15px;
      border-bottom: 2px solid transparent;
      margin-bottom: -1px;
      transition: all 0.2s;
    }

    .selected {
      border-bottom-color: @brandPrimary;
      color: @brandPrimary;
      font-weight: 600;
    }
  }

  input {
    border-radius: @radiusSm;
    background: #f8fafc;
    padding: 12px 14px;
    width: 100%;
    border: 1px solid @borderColor;
    margin-bottom: 12px;
    font-size: 14px;
    transition: border-color 0.2s, box-shadow 0.2s;

    &:focus {
      border-color: @brandPrimary;
      box-shadow: 0 0 0 3px fade(@brandPrimary, 15%);
      background: #fff;
    }
  }

  .upload-demo {
    margin-bottom: 12px;
  }

  .primary-btn {
    width: 100%;
    background: linear-gradient(135deg, @brandPrimaryDark, @brandAccent);
    border: none;
    border-radius: @radiusSm;
    line-height: 44px;
    height: 44px;
    color: #fff;
    font-size: 16px;
    font-weight: 500;
    cursor: pointer;
    margin-top: 8px;
    transition: opacity 0.2s, transform 0.15s;

    &:hover {
      opacity: 0.92;
      transform: translateY(-1px);
    }
  }
}
</style>
