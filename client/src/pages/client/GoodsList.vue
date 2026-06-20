<template>
  <div class="GoodsList">
    <div class="sortBox">
      <span class="title">排序：</span>
      <span :class="['normal', { selected: sortMode === 0 }]" @click="changeSortMode(0)">默认</span>
      <span :class="['normal', { selected: sortMode !== 0 }]" @click="changeSortMode(3)">
        价格
        <i :class="['iconfont', 'icon-arrows-4-7', { 'selected': sortMode === 1 }]"/><i
        :class="['iconfont', 'icon-arrows-4-7', { 'selected': sortMode === 2 }]"/>
      </span>
    </div>
    <ul class="result">
      <GoodsItem v-for="(item, index) in sortedList" :style="{ marginRight: (index + 1) % 4 === 0 ? '0px' : '25px' }"
                 :key="+item.id" :id="item.id" :img="item.img" :name="item.name" :price="item.price"/>
      <p class="noGoods" v-if="goodsList.length <= 0">抱歉，没有找到相关商品~</p>
    </ul>
  </div>
</template>

<script>
import {queryByCarId} from '../../api/carInfo';
import GoodsItem from '../../components/GoodsItem';

export default {
  name: 'GoodsList',
  components: {
    GoodsItem
  },
  computed: {
    isSearchPage() {
      return Number(this.typeId) === 0;
    },
    typeId() {
      return this.$route.params.typeId || 0;
    },
    sortedList() {
      let temList = this.goodsList.slice();
      if (this.sortMode === 0) {
        return temList;
      } else if (this.sortMode === 1) {
        return temList.sort((a, b) => a.price - b.price);
      } else if (this.sortMode === 2) {
        return temList.sort((a, b) => b.price - a.price);
      }
      return temList;
    }
  },
  data() {
    return {
      goodsList: [],
      sortMode: 0,
    }
  },

  methods: {
    queryByCarIdFunc(typeId) {
      queryByCarId(typeId).then((response) => {
        this.goodsList = response.data;
      })
    },
    changeSortMode(mode) {
      if (mode === 3) {
        this.sortMode = this.sortMode === 1 ? 2 : 1;
      } else {
        this.sortMode = 0;
      }
    }
  },

  mounted() {
    if (!this.isSearchPage) {
      this.queryByCarIdFunc(this.typeId);
    }
  },

  watch: {
    $route() {
      this.sortMode = 0;
      if (!this.isSearchPage) {
        this.queryByCarIdFunc(this.typeId);
      }
    }
  }
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.GoodsList {
  padding: 8px 0 40px;

  .sortBox {
    width: 100%;
    background: @cardBg;
    border: 1px solid @borderLight;
    border-radius: @radiusMd;
    margin: 16px auto 28px;
    padding: 16px 20px;
    box-shadow: @shadowSm;

    span {
      font-size: 13px;
    }

    .title {
      color: @fontDefaultColor;
      display: inline-block;
      margin-right: 10px;
    }

    .normal {
      cursor: pointer;
      color: @fontDefaultColor;
      display: inline-block;
      margin-right: 10px;
    }

    .iconfont {
      color: @fontDefaultColor;
      display: inline-block;
      position: relative;
      left: -3px;

      &:last-of-type {
        transform: rotate(180deg);
        left: -6px;
      }
    }

    .selected {
      color: @brandPrimary;
      font-weight: 600;
    }
  }

  .result {
    display: flex;
    flex-wrap: wrap;
    justify-content: flex-start;
    gap: 0 25px;
    padding: 0 4px;
  }

  .noGoods {
    margin: 38px auto;
    text-align: center;
    color: @brandPrimary;
    font-size: 18px;
  }
}
</style>
