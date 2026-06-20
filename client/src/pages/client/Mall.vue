<template>
  <div class="Mall">
    <header>
      <div class="container clear">
        <span class="title" @click="navTo('/mall')">
          <i class="iconfont icon-collection_fill brand-icon"/>
          新能源汽车销售平台
        </span>
        <div class="right" v-if="clientToken">

          <span class="name">欢迎您，
            <el-image type="fill" style="width:25px;height: 25px;margin-top:2px" :src="userImg"></el-image>
            {{ clientName }}
          </span>

          <span @click="navTo('/mall/personal')">个人中心</span>
          <span @click="logout">退出登录</span>
        </div>
        <div class="right" v-else>
          <span @click="navTo('/login')">登录</span>
          <span @click="navTo('/login')">注册</span>
        </div>
      </div>
    </header>
    <div class="content" :style="{ minHeight: clientHeight + 'px' }">
      <div class="container">
        <router-view></router-view>
      </div>
      <!-- <div class="fixedAd">
        <img src="../../assets/img/index2.gif" alt="" />
        <ul class="fixedList">
          <li>
            <i class="iconfont icon-collection_fill" />
            <span>新人有礼</span>
          </li>
          <li>
            <i class="iconfont icon-paixing-copy" />
            <span>热门商品</span>
          </li>
          <li>
            <i class="iconfont icon-fabulous" />
            <span>用户反馈</span>
          </li>
          <li @click="backToTop" v-show="shouldShowBT">
            <i class="iconfont icon-arrows-4-7" />
            <span>回顶部</span>
          </li>
        </ul>
      </div> -->
    </div>
    <div class="bottomInfo">
      <div class="container">
        <div class="service footerItem">
          <p class="title">客户服务</p>
          <span><i class="iconfont icon-people_fill"/>客服</span>
          <span><i class="iconfont icon-fabulous"/>用户反馈</span>
        </div>
        <div class="intro footerItem">
          <p class="title">新能源汽车销售平台</p>
          <p class="intro-p">新能源汽车销售平台,值得信赖</p>
          <div>
            关注我们：
            <img src="http://yanxuan.nosdn.127.net/60068701f3a380911f237c26c91b39d0.png" alt=""/>
            <img src="http://yanxuan.nosdn.127.net/031e783d7ee645b6096980d0bf83079b.png" alt=""/>
            <img src="http://yanxuan.nosdn.127.net/0c8759a89cdbd7acf7f2921e6f0fad19.png" alt=""/>
          </div>
        </div>
        <div class="code footerItem">
          <p class="title">联系我们</p>
          <!-- <img src="../../assets/img/code.png" alt="" /> -->
          <span>联系方式:15557880371</span>
        </div>
      </div>
    </div>
    <footer>
      <div class="container">
        <ul class="footerTop">
          <li>
            <img src="//yanxuan.nosdn.127.net/e6021a6fcd3ba0af3a10243b7a2fda0d.png" alt=""/>
            <span>免费试驾7天无忧退换货</span>
          </li>
          <li>
            <img src="//yanxuan.nosdn.127.net/e72ed4de906bd7ff4fec8fa90f2c63f1.png" alt=""/>
            <span>品质保证</span>
          </li>
        </ul>
        <div class="footerBottom">
          <ul>
            <li>关于我们</li>
            <li>帮助中心</li>
            <li>售后服务</li>
            <li>配送与验收</li>
            <li>商务合作</li>
            <li>企业采购</li>
            <li>开放平台</li>
            <li>搜索推荐</li>
            <li>友情链接</li>
          </ul>
          <p>新能源汽车销售公司版权所有 © 1996-2025 经营许可证：9U865H8T756</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
import {mapState, mapMutations} from 'vuex';
import NoticeList from '../../components/NoticeList';
import {getClientSize, backToTop} from '../../util/util';


export default {
  name: 'Mall',
  computed: {
    ...mapState([
      'clientToken',
    ]),
  },
  components: {
    NoticeList
  },
  data() {
    return {
      userImg:"",
      clientName:"",
      notices: ['今日福利：新能源汽车', '【福利】领1000元APP新人礼'],
      clientHeight: getClientSize().height,
      shouldShowBT: false
    }
  },

  methods: {
    ...mapMutations({
      clientLogout: 'CLIENT_LOGOUT',
    }),
    navTo(route) {
      this.$router.push(route)
    },
    logout() {
      this.clientLogout();
      this.$router.go(0);
    },
    backToTop() {
      backToTop();
    },
    watchScrollTop() {
      let scrollTop = document.documentElement.scrollTop || document.body.scrollTop;
      if (scrollTop > 150) {
        this.shouldShowBT = true;
      } else {
        this.shouldShowBT = false;
      }
    }
  },

  mounted() {
    this.clientName = localStorage.getItem("username");
    this.userImg = localStorage.getItem("userImg");
    document.addEventListener('scroll', this.watchScrollTop, false);
  },

  beforeDestroyed() {
    document.removeEventListener('scroll', this.watchScrollTop, false);
  }
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.Mall {
  width: 100%;

  header {
    width: 100%;
    background: linear-gradient(135deg, #0f766e 0%, #0d9488 50%, #14b8a6 100%);
    height: 48px;
    color: rgba(255, 255, 255, 0.92);
    user-select: none;
    z-index: 1000;
    position: sticky;
    left: 0;
    top: 0;
    box-shadow: 0 2px 12px rgba(13, 148, 136, 0.25);

    .container {
      position: relative;
      height: 48px;

      .title {
        position: absolute;
        left: 0;
        display: inline-flex;
        align-items: center;
        height: 48px;
        line-height: 48px;
        font-size: 15px;
        font-weight: 600;
        cursor: pointer;
        letter-spacing: 0.5px;
        transition: opacity 0.2s;

        &:hover {
          opacity: 0.9;
        }

        .brand-icon {
          margin-right: 8px;
          font-size: 18px;
        }
      }

      .NoticeListBox {
        position: absolute;
        left: 200px;
      }

      .right {
        position: absolute;
        right: 0;
        display: inline-flex;
        align-items: center;
        height: 48px;
        line-height: 48px;
        font-size: 14px;

        span {
          margin-left: 22px;
          cursor: pointer;
          transition: color 0.2s;

          &:hover:not(.name) {
            color: #fff;
          }
        }

        .name {
          cursor: default;
          display: inline-flex;
          align-items: center;
          gap: 6px;
        }
      }
    }
  }

  .content {
    padding-top: 24px;
    background: @pageBg;
  }

  .fixedAd {
    position: fixed;
    right: 0;
    top: 108px;
    width: 72px;

    img {
      display: block;
      width: 100%;
      height: 154px;
    }

    .fixedList {
      margin-top: 2px;
      background-color: white;
      width: 100%;

      li {
        width: 100%;
        height: 80px;
        text-align: center;
        border-bottom: 1px solid @borderColor;
        cursor: pointer;
        padding-top: 12px;

        i {
          display: block;
          font-size: 30px;
          color: #666666;
        }

        span {
          display: block;
          font-size: 14px;
          color: #666666;
          margin-top: 4px;
        }

        &:last-child {
          border-bottom: none;
        }

        &:hover {
          i {
            color: @thirdColor;
          }

          span {
            color: @thirdColor;
          }
        }
      }
    }
  }

  .bottomInfo {
    width: 100%;
    height: 300px;
    border-top: 1px solid @borderLight;
    background: @cardBg;
    overflow: hidden;
    margin-top: 64px;

    .footerItem {
      width: 33%;
      height: 210px;
      position: relative;
      top: 45px;
      display: inline-block;
      text-align: center;
      vertical-align: middle;
      color: @fontDefaultColor;

      .title {
        color: @fontDeepColor;
        margin-bottom: 30px;
      }
    }

    .service {
      border-right: 1px solid @borderColor;

      span {
        display: inline-block;
        width: 80px;
        height: 100px;
        border: 1px solid @borderColor;
        text-align: center;
        margin: 0 10px;
        font-size: 14px;
        cursor: pointer;

        &:hover {
          color: @thirdColor;
        }

        i {
          display: block;
          font-size: 30px;
          margin-top: 20px;
          margin-bottom: 10px;
        }
      }
    }

    .intro {
      border-right: 1px solid @borderColor;

      .intro-p {
        font-size: 13px;
        width: 300px;
        margin: 0 auto;
        text-align: left;
        color: @fontDeepColor;
        line-height: 1.8em;
      }

      div {
        text-align: left;
        font-size: 14px;
        margin-left: 47px;
        margin-top: 20px;

        img {
          margin: 0 6px;
          display: inline-block;
          vertical-align: middle;
        }
      }
    }

    .code {
      img {
        display: block;
        margin: 0 auto;
      }

      span {
        font-size: 12px;
        color: @thirdColor;
        margin-top: 10px;
        display: block;
      }
    }
  }

  footer {
    width: 100%;
    height: 208px;
    background: linear-gradient(180deg, #1e293b 0%, #0f172a 100%);
    color: white;
    overflow: hidden;

    .footerTop {
      padding: 36px 0;
      border-bottom: 1px solid #4f4f4f;
      width: 100%;

      li {
        display: inline-block;
        width: 33%;
        text-align: center;

        img {
          vertical-align: middle;
        }

        span {
          vertical-align: middle;
          font-size: 18px;
          margin-left: 10px;
        }
      }
    }

    .footerBottom {
      color: @fontDefaultColor;
      margin-top: 30px;
      font-size: 13px;
      text-align: center;

      ul {
        li {
          display: inline-block;
          cursor: pointer;
          padding: 0 6px;
          border-right: 2px solid @fontDefaultColor;

          &:last-child {
            border-right: none;
          }
        }
      }

      p {
        margin-top: 5px;
      }
    }
  }
}
</style>
