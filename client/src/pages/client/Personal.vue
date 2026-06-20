<template>
  <div class="Personal">
    <ul class="titleList">
      <!-- <li :class="{selected:curPath==='/mall/personal/cart'}" @click="navTo('/mall/personal/cart')">购物车</li> -->
      <li :class="{ selected: curPath === '/mall/personal/myOrder' }" @click="navTo('/mall/personal/myOrder')">我的订单</li>
<!--      <li :class="{ selected: curPath === '/mall/personal/address' }" @click="navTo('/mall/personal/address')">我的地址</li>-->
      <li :class="{ selected: curPath === '/mall/personal/myData' }" @click="navTo('/mall/personal/myData')">修改资料</li>
    </ul>
    <div class="content">
      <router-view></router-view>
    </div>
  </div>
</template>

<script>
import {mapState} from 'vuex';

export default {
  name: 'Personal',
  computed: {
    ...mapState([
      'clientToken',
      'clientName'
    ]),
  },
  data() {
    return {
      curPath: this.$route.path
    }
  },

  methods: {
    navTo(route) {
      this.$router.push(route)
    },
  },

  mounted() {
  },

  watch: {
    '$route'(to, from) {
      this.curPath = to.path;
    }
  }
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.Personal {
  padding-top: 12px;
  display: flex;
  gap: 24px;
  align-items: flex-start;

  .titleList {
    width: 200px;
    flex-shrink: 0;
    background: @cardBg;
    border: 1px solid @borderLight;
    border-radius: @radiusMd;
    padding: 12px 0;
    box-shadow: @shadowSm;
    overflow: hidden;

    li {
      width: 100%;
      margin: 4px 0;
      padding: 14px 24px;
      color: @fontDefaultColor;
      font-size: 15px;
      cursor: pointer;
      border-left: 3px solid transparent;
      transition: all 0.2s;

      &:hover {
        background: fade(@brandPrimary, 6%);
        color: @brandPrimary;
      }
    }

    .selected {
      border-left-color: @brandPrimary;
      color: @brandPrimary;
      background: fade(@brandPrimary, 8%);
      font-weight: 600;
    }
  }

  .content {
    flex: 1;
    min-width: 0;
    background: @cardBg;
    border-radius: @radiusMd;
    border: 1px solid @borderLight;
    padding: 20px 24px;
    box-shadow: @shadowSm;
    overflow: hidden;
  }
}
</style>
