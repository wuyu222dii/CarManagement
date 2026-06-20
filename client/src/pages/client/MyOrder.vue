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
              <vue-office-docx v-if="normalizeContractUrl(item.contractInfo)" :src="normalizeContractUrl(item.contractInfo)" />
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
import {mapState} from 'vuex';
import {getOrderByState, deleteOrder, confirmReceive, pay, sendComment} from '../../api/client';
import Popup from '../../components/Popup';
import {changeStatus, list} from '../../api/order';
import {queryByOrderId} from '../../api/orderInfo';
import VueOfficeDocx from '@vue-office/docx'
import {subsudyList} from "../../api/subsidy";
import {normalizeContractUrl} from '../../util/contract';

export default {
  name: 'MyOrder',
  components: {
    Popup,
    VueOfficeDocx
  },
  computed: {
    ...mapState([
      'clientToken'
    ]),
  },
  data() {
    return {
      orderDetailList: [],
      dialogVisible: false,
      tagList: ['全部订单', '待支付', '已支付',  '取消支付'],
      curIndex: 0,
      orderList: [],
      popupShow: false,
      curOrderId: '',
      curCommentGoodsId: '',
      curCommentGoodsDetailId: '',
      curStar: 0,
      hasClickStar: false,
      comment: '',
      activeName: '1',
      contryPrice:0,
    }
  },

  methods: {
    normalizeContractUrl,
    getSubsudy(){
      subsudyList().then((res) =>{
        this.contryPrice = res.data.length > 0 ? res.data[0].money : 0;
      }).catch((e) => {
          alert(e);
        })
    },
    showOrderDetail(row) {
      this.dialogVisible = true;
      queryByOrderId(row.id).then((response) => {
        this.orderDetailList = response.data;
      })
    },
    changeStatusFunc(row, status) {
      var data = structuredClone(row);
      data.status = status;
      changeStatus(data).then((response) => {
        if (response.code == 200) {
          this.changeIndex(0);
        }
      })
    },
    changeIndex(i) {
      this.curIndex = i;
      list({"status": this.tagList[i]}).then((response) => {
        this.orderList = response.data;
      });
    },
    navTo(route) {
      this.$router.push(route);
    },
    getOrderByState(state) {
      const res = getOrderByState(state, this.clientToken);
      res
        .then((data) => {
          this.orderList = data
        })
        .catch((e) => {
          alert(e);
        })
    },
    deleteOrder(orderId) {
      const res = deleteOrder(orderId);
      res
        .then(() => {
          alert('删除订单成功！');
          this.orderList.map((item, index) => {
            if (item.id === orderId) {
              this.orderList.splice(index, 1);
            }
          })
        })
        .catch((e) => {
          alert(e);
        })
    },

    confirmPay(orderId) {
      const res = pay(orderId);
      res
        .then(() => {
          alert('支付成功！');
          this.orderList.map((item, index) => {
            if (item.id === orderId) {
              item.state = 1;
            }
          })
        })
        .catch((e) => {
          alert(e);
        })
    },
    confirmReceive(orderId) {
      const res = confirmReceive(orderId);
      res
        .then(() => {
          alert('确认收货成功！');
          this.orderList.map((item, index) => {
            if (item.id === orderId) {
              item.state = 3;
            }
          })
        })
        .catch((e) => {
          alert(e);
        })
    },

    closePopup() {
      this.popupShow = false;
      this.curCommentGoodsId = '';
      this.curOrderId = '';
      this.curCommentGoodsDetailId = '';
      this.hasClickStar = false;
      this.curStar = 0;
      this.comment = '';
    },
    showPopup(orderId, goodsId, goodsDetailId) {
      this.curCommentGoodsId = goodsId;
      this.curOrderId = orderId;
      this.curCommentGoodsDetailId = goodsDetailId;
      this.popupShow = true;
    },
    sendComment() {
      if (this.curStar <= 0 || this.comment == '') {
        alert('评分和评价不能为空！');
        return;
      }
      const res = sendComment({
        token: this.clientToken,
        orderId: this.curOrderId,
        goodsId: this.curCommentGoodsId,
        goodsDetailId: this.curCommentGoodsDetailId,
        content: this.comment,
        score: this.curStar * 20
      });
      res
        .then(() => {
          alert('评价成功！');
          for (let order of this.orderList) {
            if (order.id === this.curOrderId) {
              order.hasComment = true;
            }
          }
          this.closePopup();
        })
        .catch((e) => {
          alert(e);
        })
    },
    setCurStar(star) {
      if (this.hasClickStar) {
        return;
      }
      this.curStar = star;
    },
    confirmStar(star) {
      this.curStar = star;
      this.hasClickStar = true;
    }
  },

  mounted() {
    this.getSubsudy()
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

    .orderTableHeader {
      width: 100%;
      height: 40px;
      background-color: #f5f5f5;
      border: 1px solid @borderColor;
      color: @fontDefaultColor;
      font-size: 14px;
      line-height: 40px;

      span {
        display: inline-block;
        width: 14%;

        &:first-child {
          width: 40%;
          text-align: center;
        }
      }
    }

    .orderList {
      width: 100%;

      li {
        border: 1px solid @borderColor;
        font-size: 13px;
        margin-top: 10px;

        .orderHeader {
          background-color: #f1f1f1;
          height: 40px;
          line-height: 40px;
          padding: 0 5px;

          .orderTime {
            font-weight: 600;
          }

          .orderId,
          .state {
            margin-left: 10px;
          }

          .deleteBtn {
            float: right;
            cursor: pointer;

            i {
            }
          }
        }

        .orderDetail {
          width: 100%;
          padding: 10px;
          position: relative;
          overflow: hidden;

          img {
            width: 84px;
            height: 84px;
            display: inline-block;
          }

          .goodsName {
            display: inline-block;
            margin-left: 5px;
            width: 230px;
            vertical-align: top;

            p {
              cursor: pointer;
              line-height: 20px;

              &:hover {
                text-decoration: underline;
              }
            }

            span {
              color: @fontDefaultColor;
              display: block;
              margin-top: 10px;
            }
          }

          .unitPrice,
          .num,
          .amount,
          .hasComment {
            display: inline-block;
            vertical-align: top;
            width: 15%;
            height: 85px;
            line-height: 85px;
            text-align: center;
          }

          button {
            position: absolute;
            right: 90px;
            bottom: 40px;
            width: 70px;
            height: 30px;
            border-radius: 3px;
            background-color: @thirdColor;
            color: white;
            border: none;
          }
        }
      }
    }
  }

  .popupContent {
    padding: 10px;

    .scoreBox {
      width: 100%;
      height: 50px;
      position: relative;
      line-height: 50px;
      text-align: left;

      .tips {
        font-size: 15px;
        vertical-align: middle;
        display: inline-block;
      }

      i {
        cursor: pointer;
        vertical-align: middle;
        display: inline-block;
        font-size: 25px;
        margin-right: 5px;
        -webkit-text-stroke: 1px #f9bd4f;
      }
    }

    textarea {
      width: 400px;
      height: 80px;
      padding: 5px;
      border: 1px solid @borderColor;
      display: block;
      margin-top: 10px;
    }

    button {
      display: block;
      margin: 10px auto;
      width: 70px;
      height: 30px;
      border-radius: 3px;
      background-color: #313541;
      color: white;
      border: none;
    }
  }
}
</style>
