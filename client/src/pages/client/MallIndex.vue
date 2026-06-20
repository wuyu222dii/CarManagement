<template>
  <div class="MallIndex">
    <section class="hero-banner">
      <el-carousel :interval="4500" height="400px" indicator-position="outside">
        <el-carousel-item v-for="item in banners" :key="item.id">
          <router-link :to="'/mall/goods/' + item.id" class="banner-link">
            <el-image class="banner-img" :src="item.img" fit="cover"/>
            <div class="banner-mask">
              <span class="banner-title">{{ item.name || '热门车型' }}</span>
              <span class="banner-cta">查看详情</span>
            </div>
          </router-link>
        </el-carousel-item>
      </el-carousel>
    </section>

    <section class="section-block">
      <div class="section-head">
        <div class="section-title">
          <h2>车系推荐</h2>
          <p>探索新能源车型，找到适合您的座驾</p>
        </div>
        <el-select
          v-model="value"
          placeholder="筛选车系"
          size="small"
          class="series-filter"
          @change="filterCar"
        >
          <el-option
            v-for="item in options"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </div>

      <el-row :gutter="24" class="series-grid">
        <el-col
          v-for="item in carDataShow"
          :key="item.id"
          :xs="12"
          :sm="8"
          :md="6"
        >
          <router-link :to="'/mall/show/goodsList/' + item.id + '/all'" class="series-card">
            <div class="series-card__img">
              <el-image :src="item.img" fit="cover"/>
            </div>
            <div class="series-card__body">
              <h3 class="series-card__name">{{ item.name }}</h3>
              <span class="series-card__link">查看车型 <i class="el-icon-arrow-right"/></span>
            </div>
          </router-link>
        </el-col>
      </el-row>

      <el-empty v-if="carDataShow.length === 0" description="暂无车系数据"/>

      <div class="pagination-wrap" v-show="total > pageSize">
        <el-pagination
          :total="total"
          :current-page.sync="pageNum"
          :page-size="pageSize"
          layout="prev, pager, next"
          background
        />
      </div>
    </section>
  </div>
</template>

<script>
import {carList, carInfoList} from '../../api/carInfo';

export default {
  name: 'MallIndex',
  computed: {
    pageData() {
      return [this.pageNum, this.pageSize, this.data];
    },
  },
  data() {
    return {
      carData: [],
      carInfoData: [],
      banners: [],
      carDataShow: [],
      pageSize: 12,
      pageNum: 1,
      total: 0,
      options: [],
      value: ''
    }
  },

  methods: {
    filterCar() {
      carList(this.value).then((response) => {
        this.carData = response.data;
        this.total = this.carData.length;
        this.pageNum = 1;
        this.carDataShow = this.carData.slice(0, this.pageSize);
      });
    }
  },

  mounted() {
    carList(this.value).then((response) => {
      this.carData = response.data;
      this.total = this.carData.length;

      this.carData.forEach(it => {
        this.options.push({value: it.name, label: it.name});
      });

      const uniqueArr = this.options.reduce((prev, cur) => {
        if (!prev.some(item => item.value === cur.value)) {
          prev.push(cur);
        }
        return prev;
      }, []);
      this.options = uniqueArr;
      this.options.unshift({value: '', label: '全部'});

      this.carDataShow = this.carData.slice(
        (this.pageNum - 1) * this.pageSize,
        this.pageNum * this.pageSize
      );
    });
    carInfoList().then((response) => {
      this.carInfoData = response.data;
      this.banners = this.carInfoData.slice(0, 3);
    });
  },
  watch: {
    pageData: {
      handler() {
        this.carDataShow = this.carData.slice(
          (this.pageNum - 1) * this.pageSize,
          this.pageNum * this.pageSize
        );
      },
    },
    total() {
      this.pageNum = 1;
    },
  },
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.MallIndex {
  padding-bottom: 40px;
}

.hero-banner {
  margin: 0 -12px 32px;
  border-radius: @radiusLg;
  overflow: hidden;
  box-shadow: @shadowMd;

  .banner-link {
    display: block;
    position: relative;
    width: 100%;
    height: 400px;
  }

  .banner-img {
    width: 100%;
    height: 400px;
  }

  .banner-mask {
    position: absolute;
    left: 0;
    right: 0;
    bottom: 0;
    padding: 48px 40px 28px;
    background: linear-gradient(transparent, rgba(15, 23, 42, 0.75));
    color: #fff;
  }

  .banner-title {
    display: block;
    font-size: 26px;
    font-weight: 600;
    margin-bottom: 8px;
  }

  .banner-cta {
    font-size: 14px;
    opacity: 0.9;
  }
}

.section-block {
  background: @cardBg;
  border-radius: @radiusLg;
  padding: 28px 24px 16px;
  box-shadow: @shadowSm;
  border: 1px solid @borderLight;
}

.section-head {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  margin-bottom: 28px;
  flex-wrap: wrap;
  gap: 16px;

  h2 {
    font-size: 22px;
    font-weight: 600;
    color: @fontDeepColor;
    margin: 0 0 6px;
  }

  p {
    margin: 0;
    font-size: 14px;
    color: @fontDefaultColor;
  }

  .series-filter {
    width: 180px;
  }
}

.series-grid {
  min-height: 120px;
}

.series-card {
  display: block;
  margin-bottom: 24px;
  background: @cardBg;
  border-radius: @radiusMd;
  overflow: hidden;
  border: 1px solid @borderLight;
  box-shadow: @shadowSm;
  transition: transform 0.25s ease, box-shadow 0.25s ease;

  &:hover {
    transform: translateY(-4px);
    box-shadow: @shadowMd;
    border-color: fade(@brandPrimary, 35%);

    .series-card__link {
      color: @brandPrimary;
    }
  }

  &__img {
    height: 180px;
    overflow: hidden;
    background: #f1f5f9;

    .el-image {
      width: 100%;
      height: 100%;
    }
  }

  &__body {
    padding: 14px 16px 16px;
  }

  &__name {
    font-size: 16px;
    font-weight: 600;
    color: @fontDeepColor;
    margin: 0 0 8px;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }

  &__link {
    font-size: 13px;
    color: @fontDefaultColor;
    transition: color 0.2s;
  }
}

.pagination-wrap {
  display: flex;
  justify-content: center;
  padding: 16px 0 8px;
}

/deep/ .el-carousel__indicators--outside {
  margin-top: 12px;
}

/deep/ .el-carousel__button {
  background-color: @brandPrimary;
}
</style>
