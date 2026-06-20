<template>
  <div class="dashboard-container">
    <h2 style="text-align: center">车辆管理系统后台</h2>
    <div>
      <div>
        <el-row style="text-align: center;padding: 20px;">
         <el-col :span="8" >
           <el-tag style="font-size: 18px" effect="dark">用户数量：{{data.userSize}}</el-tag>
         </el-col>
          <el-col :span="8">
            <el-tag style="font-size: 18px" effect="dark">订单数量：{{data.orderSize}}</el-tag>
          </el-col>
          <el-col :span="8">
            <el-tag style="font-size: 18px" effect="dark">车辆数量：{{data.carSize}}</el-tag>
          </el-col>
        </el-row>
        <div  id="echarts1" style="width: 70%;height:249px;margin: auto"></div>
        <el-row >
         <el-col :span="12">
           <div id="echarts2" style="width: 100%;height:249px;"></div>
         </el-col>
          <el-col :span="12">
            <div id="echarts3" style="width: 100%;height:249px;"></div>
          </el-col>
        </el-row>
      </div>
    </div>
  </div>
</template>

<script>
import {mapGetters} from 'vuex'
import { analysis } from '@/api/common'
import * as echarts from 'echarts';
export default {
  name: 'Dashboard',
  data() {
    return {
      data: [],
      echarts1Data:{},
      echarts2Data:{},
      echarts3Data:{}
    }
  },
  methods: {
    initEcharts()
    {
      var chartDom1 = document.getElementById('echarts1');
      var myChart1 = echarts.init(chartDom1);
       myChart1.setOption(this.echarts1Data);
      var chartDom2 = document.getElementById('echarts2');
      var myChart2 = echarts.init(chartDom2);
      myChart2.setOption(this.echarts2Data);
      var chartDom3 = document.getElementById('echarts3');
      var myChart3 = echarts.init(chartDom3);
      myChart3.setOption(this.echarts3Data);
    }
  },
  created() {



  },
  mounted() {
    analysis().then(response => {
      this.data = response.data;
      var dateList = [];
      var priceList = [];
      response.data.dayPriceList.forEach((item) => {
        dateList.push(Object.keys(item)[0]);
        priceList.push(Object.values(item)[0]);
      })
      var carNameList = [];
      var carPriceList = [];
      response.data.carPriceMap.forEach((item) => {
        carNameList.push(Object.keys(item)[0]);
        carPriceList.push(Object.values(item)[0]);
      })
      var orderMapList = [];
      response.data.orderMapList.forEach((item) => {
        orderMapList.push({name:Object.keys(item)[0],value:Object.values(item)[0]});
      })
      console.log(carPriceList)
      this.echarts1Data = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross',
            label: {
              backgroundColor: '#6a7985'
            }
          }
        },
        xAxis: {
          type: 'category',
          data: dateList
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            data: priceList,
            type: 'line'
          }
        ]
      };
      this.echarts2Data = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: carNameList
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            data: carPriceList,
            type: 'bar'
          }
        ]
      }
      this.echarts3Data = {
        tooltip: {
          trigger: 'item'
        },
        legend: {
          top: '5%',
          left: 'right'
        },
        series: [
          {
            data:orderMapList,
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: false,
            itemStyle: {
              borderRadius: 10,
              borderColor: '#fff',
              borderWidth: 2
            },
           label: {}
          }
        ]
      }
      this.initEcharts();
    });

  }
}
</script>

<style lang="scss" scoped>
.dashboard {
  &-container {
    margin: 30px;
  }

  &-text {
    font-size: 30px;
    line-height: 46px;
  }
}
</style>
