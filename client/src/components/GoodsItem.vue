<template>
  <li class="GoodsItem">
    <div class="imgBox" @click="navTo('/mall/goods/'+id)">
      <img :src="img" alt="商品图片"/>
      <span class="imgOverlay">查看详情</span>
    </div>
    <div class="goodsInfo">
      <span class="goodsName ellipsis" @click="navTo('/mall/goods/'+id)">{{ name }}</span>
      <span class="price">{{ '¥' + price }}</span>
    </div>
  </li>
</template>

<script>
export default {
  name: 'GoodsItem',
  props: {
    id: {
      type: Number,
      default: 0
    },
    img: {
      type: String,
      default: ''
    },
    name: {
      type: String,
      default: ''
    },
    price: {
      type: Number,
      default: 0
    },
  },
  methods: {
    navTo(route) {
      this.$router.push(route);
    },
  }
}
</script>

<style scoped lang="less">
@import "../assets/css/var.less";

.GoodsItem {
  display: inline-block;
  width: 266px;
  margin-bottom: 28px;
  background: @cardBg;
  border-radius: @radiusMd;
  overflow: hidden;
  border: 1px solid @borderLight;
  box-shadow: @shadowSm;
  transition: transform 0.25s ease, box-shadow 0.25s ease;

  &:hover {
    transform: translateY(-4px);
    box-shadow: @shadowMd;

    img {
      transform: scale(1.06);
    }

    .imgOverlay {
      opacity: 1;
    }
  }

  .imgBox {
    width: 100%;
    height: 240px;
    overflow: hidden;
    position: relative;
    background: #f1f5f9;
    cursor: pointer;

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
      transition: transform 0.45s ease;
    }

    .imgOverlay {
      position: absolute;
      inset: 0;
      display: flex;
      align-items: center;
      justify-content: center;
      background: rgba(13, 148, 136, 0.45);
      color: #fff;
      font-size: 14px;
      opacity: 0;
      transition: opacity 0.25s;
    }
  }

  .goodsInfo {
    padding: 14px 16px 18px;

    .goodsName {
      display: block;
      font-size: 15px;
      cursor: pointer;
      margin-bottom: 8px;
      font-weight: 600;
      line-height: 1.4;
      color: @fontDeepColor;

      &:hover {
        color: @brandPrimary;
      }
    }

    .price {
      display: block;
      font-size: 18px;
      font-weight: 600;
      color: @falseColor;
    }
  }
}
</style>
