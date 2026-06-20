<template>
  <div class="MyOrder">
    <ul class="tagList">
      <li :class="{ selected: curIndex === index }" v-for="(item, index) in tagList" :key="'tag' + index"
          @click="changeIndex(index)">
        {{ item }}
      </li>
    </ul>
    <div class="orderBox">
      <el-table :data="orderList" border style="width: 100%">
        <el-table-column prop="id" label="订单号" width="180">
        </el-table-column>
        <el-table-column prop="price" label="价格" width="180">
        </el-table-column>
        <el-table-column prop="deposit" label="订金" width="180">
        </el-table-column>
        <el-table-column prop="status" label="支付状态">
        </el-table-column>
        <el-table-column prop="payStatus" label="付款方式">
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间">
        </el-table-column>
        <el-table-column prop="payTime" label="支付时间">
        </el-table-column>
        <el-table-column label="操作" width="200px">
          <template slot-scope="scope">
            <el-button @click="showOrderDetail(scope.row)" type="info" size="mini">查看详情</el-button>
            <el-button @click="changeStatusFunc(scope.row, '已支付')" type="primary" size="mini"
                       v-if="scope.row.status == '待支付'">付款
            </el-button>
            <el-button @click="changeStatusFunc(scope.row, '已收货')" type="success" size="mini"
                       v-if="scope.row.status == '已发货'">收货
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-dialog title="订单详情" :visible.sync="dialogVisible" width="70%">
        <el-descriptions title="" border v-for="item in orderDetailList" :key="item.id + '_' + item.orderId">
            <el-descriptions-item label="车款">{{item.car}}</el-descriptions-item>
            <el-descriptions-item label="总价">
              {{ item.totalPrice }}元
            </el-descriptions-item>
            <el-descriptions-item label="裸车价">{{item.price}}元</el-descriptions-item>
            <el-descriptions-item label="国家补贴">{{contryPrice}}元</el-descriptions-item>
            <el-descriptions-item label="地址">{{item.address}}</el-descriptions-item>
        </el-descriptions>

          <el-collapse v-for="item in orderDetailList" :key="item.id" v-model="activeName" accordion>
            <el-collapse-item title="选装" name="1">
              <el-table :data="item.accessoryInfoList">

                  <el-table-column label="配件分类" prop="accessoryType" align="center"/>
                  <el-table-column label="配件名称" prop="accessoryName" align="center"/>
                  <el-table-column label="配件描述" prop="accessoryContent" align="center"/>
                  <el-table-column label="配件价格" prop="accessoryPrice" align="center"/>
                  <el-table-column label="配件图片" prop="img" align="center">
                    <template slot-scope="scope">
                      <el-image style="width: 100px; height: 100px" :src="scope.row.accessoryImg" fit="fit"></el-image>
                    </template>
                  </el-table-column>
                </el-table>
            </el-collapse-item>
            <el-collapse-item title="必要花费" name="2">
              <el-table :data="item.necessaryList" >

                <el-table-column label="名称" prop="necessaryName" align="center"/>
                <el-table-column label="价格" prop="necessaryPrice" align="center"/>

              </el-table>
            </el-collapse-item>
            <el-collapse-item title="商业保险" name="3">
              <el-table :data="item.insuranceList">

                <el-table-column label="保险名称" prop="insuranceName" align="center"/>
                <el-table-column label="保险描述" prop="insuranceContent" align="center"/>
                <el-table-column label="保险价格" prop="insurancePrice" align="center"/>

              </el-table>
            </el-collapse-item>
            <el-collapse-item title="合同信息" name="4">
              <DocxPreview v-if="normalizeContractUrl(item.contractInfo)" :src="normalizeContractUrl(item.contractInfo)" />
            </el-collapse-item>
          </el-collapse>

      
        <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="dialogVisible = false">确 定</el-button>
        </span>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import {changeStatus, list} from '../../api/order';
import {queryByOrderId} from '../../api/orderInfo';
import {subsidyList} from '../../api/subsidy';
import {normalizeContractUrl} from '../../util/contract';
import DocxPreview from '../../components/DocxPreview';

export default {
  name: 'MyOrder',
  components: {
    DocxPreview
  },
  data() {
    return {
      orderDetailList: [],
      dialogVisible: false,
      tagList: ['全部订单', '待支付', '已支付',  '取消支付'],
      curIndex: 0,
      orderList: [],
      activeName: '1',
      contryPrice: 0,
    }
  },

  methods: {
    normalizeContractUrl,
    getSubsidy() {
      subsidyList().then((res) => {
        this.contryPrice = res.data.length > 0 ? res.data[0].money : 0;
      }).catch((e) => {
        this.$message.error(String(e));
      })
    },
    showOrderDetail(row) {
      this.dialogVisible = true;
      queryByOrderId(row.id).then((response) => {
        this.orderDetailList = response.data;
      })
    },
    changeStatusFunc(row, status) {
      const data = Object.assign({}, row, {status});
      changeStatus(data).then((response) => {
        if (response.code === 200) {
          this.changeIndex(this.curIndex);
        }
      })
    },
    changeIndex(i) {
      this.curIndex = i;
      list({status: this.tagList[i]}).then((response) => {
        this.orderList = response.data;
      });
    },
  },

  mounted() {
    this.getSubsidy()
    this.changeIndex(0);
  }
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.MyOrder {
  .tagList {
    background: @cardBg;
    border-radius: @radiusMd;
    padding: 8px 12px;
    border: 1px solid @borderLight;

    li {
      text-align: center;
      display: inline-block;
      font-weight: 550;
      font-size: 18px;
      border-bottom: 2px solid @borderColor;
      cursor: pointer;
      padding: 10px 20px;
      position: relative;

      &:after {
        top: 12px;
        right: 0;
        position: absolute;
        content: '';
        width: 1px;
        height: 15px;
        background-color: @borderColor;
      }

      &:last-child {
        &:after {
          display: none;
        }
      }
    }

    .selected {
      color: @brandPrimary;
      border-bottom: 2px solid @brandPrimary;
      font-weight: 600;
    }
  }

  .orderBox {
    width: 100%;
    margin-top: 20px;
    padding: 4px 0;

    /deep/ .el-table {
      border-radius: @radiusMd;
      overflow: hidden;
    }

    /deep/ .el-table th {
      background: #f8fafc !important;
      color: @fontDeepColor;
    }
  }
}
</style>
