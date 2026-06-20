<template>
  <div class="MallShow">
    <router-view></router-view>
  </div>
</template>

<script>
import {carList} from '../../api/car';

export default {
  name: 'MallShow',
  data() {
    return {
      typeList: [],
    }
  },

  mounted() {
    carList().then((response) => {
      this.typeList = response.data;
    })
  },
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.MallShow {
  width: 100%;
}
</style>
