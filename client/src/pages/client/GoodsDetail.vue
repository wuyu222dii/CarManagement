<template>
  <div class="GoodsDetail">
    <div class="content">
      <div class="goodsInfo">
        <img class="infoLeft" :src="goodsImg" alt="商品图片"/>
        <div class="infoRight">
          <div class="infoBox">
            <h3 class="name">{{ goodsName }}</h3>
          </div>
          <div class="infoBox">
            <p>{{ goodsDesc }}</p>
          </div>
          <div class="infoBox">
            <h3 class="price">{{ '¥' + goodsPrice }}</h3>
          </div>
          <div class="infoBox">
            <span>品牌名称：</span>
            {{ brandName }}
          </div>
          <div class="infoBox">
            <span>库存：{{ temStockNum }}</span>
          </div>
          <button class="buyBtn" @click="preBuy">立即购买</button>
        </div>
      </div>
      <div class="comment-section">
        <h3 class="comment-section__title">用户评价</h3>
        <el-row :gutter="24">
          <el-col :span="17">
            <div v-if="commentDataList.length" class="comment-list">
              <div v-for="(item, index) in commentDataList" :key="index" class="comment-item">
                <el-image class="comment-avatar" :src="item.img" fit="cover"/>
                <div class="comment-body">
                  <p class="comment-content">{{ item.content }}</p>
                  <span class="comment-time">{{ item.createTime }}</span>
                </div>
              </div>
            </div>
            <el-empty v-else description="暂无评论，快来抢沙发吧" :image-size="80"/>
          </el-col>
          <el-col :span="7">
            <div class="comment-form">
              <el-input
                v-model="commentText"
                type="textarea"
                :rows="4"
                placeholder="分享您的购车体验..."
              />
              <el-button
                class="comment-submit"
                type="primary"
                size="small"
                @click="submitCommentFunc"
              >发表评论</el-button>
            </div>
          </el-col>
        </el-row>
        <div class="comment-pagination" v-if="total > 0">
          <el-pagination
            :current-page="currentPage"
            layout="prev, pager, next"
            :total="total"
            :page-size="10"
            background
          />
        </div>
      </div>
    </div>
    <el-dialog title="报价信息" :visible.sync="dialogVisible" width="60%">
      <el-steps :active="active" finish-status="success">
          <el-step title="报价信息"></el-step>
          <el-step title="合同信息"></el-step>
          <el-step title="支付"></el-step>
        </el-steps>

        <template v-if="active == 0">
          <el-descriptions title="" border>
            <el-descriptions-item label="品牌名称"> {{ brandName }}</el-descriptions-item>
            <el-descriptions-item label="车款">{{goodsName}}</el-descriptions-item>
            <el-descriptions-item label="总价">
              <el-tag size="small"><animate-number :from="goodsPrice" :to="totalPrice" :key="totalPrice" :duration="1000"></animate-number>元</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="裸车价">{{goodsPrice}}元</el-descriptions-item>
            <el-descriptions-item label="国家补贴">{{ contryPrice }}元</el-descriptions-item>
          </el-descriptions>

          <el-collapse v-model="activeName" accordion>
            <el-collapse-item :title="'选装('+accessoryPrice + '元)'" name="1">
              <el-table :data="accessoryData" @selection-change="handleAccessorySelection">
                  <el-table-column
                    type="selection"
                    width="55">
                  </el-table-column>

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
            <el-collapse-item :title="'必要花费(' + necessaryPrice + '元)'" name="2">
              <el-table :data="necessaryData" >

                <el-table-column label="名称" prop="necessaryName" align="center"/>
                <el-table-column label="价格" prop="necessaryPrice" align="center"/>

              </el-table>
            </el-collapse-item>
            <el-collapse-item :title="'商业保险(' + insurancePrice + '元)'" name="3">
              <el-table :data="insuranceData" @selection-change="handleInsuranceSelection">
                <el-table-column
                    type="selection"
                    width="55">
                  </el-table-column>

                <el-table-column label="保险名称" prop="insuranceName" align="center"/>
                <el-table-column label="保险描述" prop="insuranceContent" align="center"/>
                <el-table-column label="保险价格" prop="insurancePrice" align="center"/>

              </el-table>
            </el-collapse-item>
          </el-collapse>


        </template>

        <template v-if="active == 1">
          <DocxPreview v-if="fileSrc" :src="fileSrc" />
        </template>
        
      <template  v-if="active == 2">

        <el-descriptions title="待支付信息">
            <el-descriptions-item label="订金">{{deposit}}</el-descriptions-item>
            <el-descriptions-item label="支付">
              <el-radio-group v-model="payStatus" size="mini">
                <el-radio-button  label="全款"></el-radio-button>
                <el-radio-button  label="分期"></el-radio-button>
              </el-radio-group>
            </el-descriptions-item>
        </el-descriptions>
       
          <!-- <el-table v-if="active == 2" ref="singleTable" :data="addresses" highlight-current-row @current-change="handleCurrentChange"
                  style="width: 100%;margin-top: 10px;;" border>
          <el-table-column property="id" label="编号" width="50px">
          </el-table-column>
          <el-table-column property="address" label="地址">
          </el-table-column>
        </el-table> -->
      </template>
      
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="buy">下一步</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import {list} from "../../api/accessory";
import {necessaryList} from "../../api/necessaryExpenses";
import {insuranceList} from "../../api/insurance";
import NumberInput from '../../components/NumberInput';
import Radio from '../../components/Radio';
import GoodsItem from '../../components/GoodsItem';
import {queryById} from '../../api/carInfo';
import {buy,generateContract} from '../../api/orderInfo';
import {myAddress} from '../../api/address';
import {getCommentByCarId, submitComment} from '../../api/comment';
import {subsidyList} from "../../api/subsidy";
import DocxPreview from '../../components/DocxPreview';

export default {
  name: 'GoodsDetail',
  components: {
    NumberInput,
    Radio,
    GoodsItem,
    DocxPreview
  },
  computed: {
    id() {
      return this.$route.params.id;
    },
  },
  data() {
    return {
      pageSize: 10,
      currentPage: 1,
      total: 0,
      commentText: "",
      currentRow: {},
      dialogVisible: false,
      tableData: [],
      multipleSelection: [],
      addresses: [],
      goodsPrice: "",
      contryPrice:0,
      goodsImg: '',
      goodsName: '',
      goodsDesc: '',
      specs: [],
      brandName: "",
      typeId: '',
      temSpecId: 0,
      num: 1,
      msgList: [],
      askContent: '',
      tagList: ['评价'],
      curIndex: 0,
      rate: '',
      commentDataList: [],
      goodsList: [],
      temStockNum: 0,
      showComment: [],
      totalPrice:0,
      active: 0,
      activeName: '1',
      accessoryData:[],
      accessoryPrice:0,
      necessaryData:[],
      necessaryPrice:0,
      insuranceData:[],
      insurancePrice:0,
      fileSrc:'',
      accessorySelection:[],
      insuranceSelection:[],
      necessarySelection:[],
      payStatus:'全款',
      accessoryIds: [],
      insuranceIds: [],
      necessaryIds: [],
      deposit:0,
    }
  },

  methods: {
    getSubsudy(){
      subsidyList().then((res) =>{
        this.contryPrice = res.data.length > 0 ? res.data[0].money : 0;
      }).catch((e) => {
          alert(e);
        })
    },
    getAccessory(){
      list().then((res) =>{
        this.accessoryData = res.data;
      }).catch((e) => {
          alert(e);
        })
    },
    getNecessary(){
      necessaryList().then((res) =>{
        this.necessaryData = res.data;
        this.necessarySelection = res.data;
        this.necessaryData.forEach(it => this.necessaryPrice += it.necessaryPrice)
        this.totalPrice += this.necessaryPrice
      }).catch((e) => {
          alert(e);
        })
    },
    getInsurance(){
      insuranceList().then((res) =>{
        this.insuranceData = res.data;
      }).catch((e) => {
          alert(e);
        })
    },
    setCurrent(row) {
      this.$refs.singleTable.setCurrentRow(row);
      console.log("current", row)
    },
    handleCurrentChange(val) {
      console.log("val", val);
      this.currentRow = val;
    },
    changeIndex(i) {
      this.curIndex = i;
    },

    getGoodsInfo(id) {
      queryById(id).then((response) => {
        var data = response.data;
        this.goodsImg = data.img;
        this.goodsName = data.name;
        this.goodsPrice = data.price;
        this.totalPrice = data.price - this.contryPrice;
        this.goodsDesc = data.descript;
        this.temStockNum = data.count;
        this.brandName = data.brandName;
        this.typeId = data.carId;
        this.temSpecId = data.id;
      })
        .catch((e) => {
          alert(e);
        })
    },
    preBuy() {
      var that = this;
      
      myAddress().then((response) => {
        this.addresses = response.data;
        response.data.forEach((item) => {
          console.log(item.isDefault == '1');
          if (item.isDefault == '1') {
            that.currentRow = item;
            this.setCurrent(item);
          }
        })
      })
      this.dialogVisible = true;
    },
    buy() {
      if(this.active == 0){
        this.accessoryIds = []
        this.insuranceIds = []
        this.ecessaryIds = []
        this.accessorySelection.forEach(it => this.accessoryIds.push(it.id))
        this.insuranceSelection.forEach(it => this.insuranceIds.push(it.id))
        this.necessarySelection.forEach(it => this.necessaryIds.push(it.id))
        generateContract({
          'insuranceIds': this.insuranceIds.join(","),
          'accessoryIds': this.accessoryIds.join(","),
          'necessaryIds': this.necessaryIds.join(","),
          'carInfoId':this.id,
          "totalPrice":this.totalPrice,
        }).then(res=>{
          this.fileSrc = res.data
        })
      }

      
      this.active ++;
       //20%订金
       this.deposit = this.totalPrice * 0.2
      if(this.active > 2){
        this.active = 3;
        var data = {
          "carInfoId": this.id,
          "count": this.num,
          "address": this.currentRow.address,
          "payStatus":this.payStatus,
          "totalPrice":this.totalPrice,
          'insuranceIds': this.insuranceIds.join(","),
          'accessoryIds': this.accessoryIds.join(","),
          'necessaryIds': this.necessaryIds.join(","),
          'contractInfo':this.fileSrc,
          'deposit':this.deposit
        }
        buy(data).then((response) => {
          if (response.code == 200) {
            this.$message({
              message: response.msg,
              type: 'success'
            });
            this.dialogVisible = false;
            this.$router.push("/mall/personal/myOrder")
          }
          console.log(response);
        })
      }
      

      
    },
    submitCommentFunc() {
      var data = {
        "carInfoId": this.id,
        "comment": this.commentText
      }
      submitComment(data).then((response) => {
        if (response.code == 200) {
          this.$message({
            message: response.msg,
            type: 'success'
          });
          this.getComment();
        } else {
          this.$message({
            message: response.msg,
            type: 'warn'
          });
        }
      })
    },
    getComment() {
      var commentList = [];
      getCommentByCarId(this.id).then((response) => {
        if (response.code == 200) {
          this.total = response.data.length;
          this.currentPage = 1;

          response.data.forEach((item) => {
            commentList.push(item)
          })
          this.commentDataList = commentList;
        }

      })
        .catch((e) => {
          alert(e);
        })
    },

    handleAccessorySelection(val){
      this.accessorySelection = val
      this.totalPrice -= this.accessoryPrice;
      this.accessoryPrice = 0;
      if(val.length > 0){
        val.forEach(it => this.accessoryPrice += it.accessoryPrice)
      }
      this.totalPrice += this.accessoryPrice;
      // console.log( this.totalPrice)
      
    },
    handleInsuranceSelection(val){
      this.insuranceSelection = val
      this.totalPrice -= this.insurancePrice;
      this.insurancePrice = 0;
      if(val.length > 0){
        val.forEach(it => this.insurancePrice += it.insurancePrice)
      }
      this.totalPrice += this.insurancePrice;
    },
  },
  mounted() {
    this.getGoodsInfo(this.id);
    this.getComment();
    this.getNecessary();
  },
  created(){
    this.getAccessory();
   
    this.getInsurance();
    this.getSubsudy();
  },
  watch: {
    $route(to, from) {
      this.getGoodsInfo(to.params.id);
      this.getComment(to.params.id);
    }
  }
}
</script>

<style scoped lang="less">
@import "../../assets/css/var.less";

.GoodsDetail {
  .content {
    width: 100%;
    padding-top: 20px;

    .goodsInfo {
      width: 100%;
      overflow: hidden;
      display: flex;
      gap: 40px;
      padding: 24px;
      background: @cardBg;
      border-radius: @radiusLg;
      border: 1px solid @borderLight;
      box-shadow: @shadowSm;
      margin-bottom: 32px;

      .infoLeft {
        flex: 0 0 400px;
        width: 400px;
        height: 400px;
        object-fit: cover;
        border-radius: @radiusMd;
        background: #f1f5f9;
      }

      .infoRight {
        flex: 1;
        min-width: 0;

        .infoBox {
          margin-bottom: 30px;

          .name {
            font-size: 20px;
          }

          p {
            color: @fontDefaultColor;
            font-size: 15px;
          }

          .price {
            font-size: 35px;
            color: @falseColor;
          }

          span {
            color: @fontDefaultColor;
            font-size: 13px;
            display: inline-block;
            width: 80px;
          }

          .tips {
            width: auto;
            margin: 0 20px 0 5px;
          }

          .NumberInput {
            display: inline-block;
            vertical-align: middle;
          }
        }

        button {
          width: 180px;
          height: 48px;
          border: none;
          font-size: 16px;
          margin-right: 16px;
          margin-top: 10px;
          border-radius: @radiusSm;
          cursor: pointer;
          transition: opacity 0.2s, transform 0.15s;

          &:hover {
            opacity: 0.9;
            transform: translateY(-1px);
          }
        }

        .buyBtn {
          background: linear-gradient(135deg, @brandPrimaryDark, @brandAccent);
          color: #fff;
          font-weight: 500;
        }
      }
    }

    .comment-section {
      background: @cardBg;
      border-radius: @radiusLg;
      border: 1px solid @borderLight;
      padding: 24px 28px 20px;
      box-shadow: @shadowSm;

      &__title {
        font-size: 18px;
        font-weight: 600;
        margin: 0 0 20px;
        padding-bottom: 12px;
        border-bottom: 1px solid @borderLight;
        color: @fontDeepColor;
      }
    }

    .comment-item {
      display: flex;
      gap: 14px;
      padding: 16px 0;
      border-bottom: 1px solid @borderLight;

      &:last-child {
        border-bottom: none;
      }
    }

    .comment-avatar {
      flex-shrink: 0;
      width: 48px;
      height: 48px;
      border-radius: 50%;
      overflow: hidden;
    }

    .comment-body {
      flex: 1;
      min-width: 0;
    }

    .comment-content {
      margin: 0 0 8px;
      font-size: 14px;
      line-height: 1.6;
      color: @fontDeepColor;
    }

    .comment-time {
      font-size: 12px;
      color: @fontDefaultColor;
    }

    .comment-form {
      background: #f8fafc;
      border-radius: @radiusMd;
      padding: 16px;
      border: 1px solid @borderLight;

      .comment-submit {
        width: 100%;
        margin-top: 12px;
      }
    }

    .comment-pagination {
      display: flex;
      justify-content: center;
      margin-top: 20px;
    }

    .msgBox {
      margin: 50px 0;
      border: 1px solid @borderColor;
      padding-top: 0;

      .tagList {
        width: 100%;
        height: 40px;
        border-bottom: 1px solid @borderColor;
        background-color: #f5f5f5;

        li {
          width: 170px;
          height: 42px;
          position: relative;
          top: -2px;
          display: inline-block;
          text-align: center;
          line-height: 40px;
          font-size: 13px;
          cursor: pointer;

          &:hover {
            color: @thirdColor;
          }
        }

        .selected {
          background-color: white;
          border-top: 4px solid @thirdColor;
        }
      }

      .commentBody {
        padding: 20px;
        min-height: 300px;

        .rateBox {
          margin-bottom: 10px;

          span {
            color: @fontDefaultColor;
            display: inline-block;
            margin-right: 10px;
          }

          .rate {
            color: @falseColor;
            font-weight: 600;
            font-size: 30px;
          }
        }

        .commentList {
          width: 100%;

          li {
            width: 100%;
            display: block;
            margin: 0 auto;
            border-bottom: 1px solid @borderColor;
            padding: 20px 0;

            .userInfo {
              width: 80px;
              display: inline-block;
              text-align: center;

              img {
                margin: auto;
                display: block;
                width: 50px;
                height: 50px;
                border-radius: 50%;
                margin-bottom: 6px;
              }

              span {
                font-size: 13px;
                color: @fontDefaultColor;
              }
            }

            .commentInfo {
              display: inline-block;
              vertical-align: top;

              .starList {
                i {
                  color: #f9bd4f;
                }
              }

              .specName,
              .time {
                color: @fontDefaultColor;
                font-size: 13px;
                margin-top: 10px;
              }

              .comment {
                margin-top: 10px;
              }
            }
          }
        }

        .noComment {
          width: 100%;
          text-align: center;
          color: @thirdColor;
          padding-top: 30px;
        }
      }

      .msgBody {
        padding: 20px;
        min-height: 300px;

        .inputBox {
          margin-top: 20px;

          textarea {
            width: 88%;
            height: 50px;
            padding: 5px;
            border: 2px solid @borderColor;
            display: inline-block;
            overflow: hidden;
          }

          button,
          .banAsk {
            float: right;
            width: 10%;
            height: 50px;
            position: relative;
            display: inline-block;
            overflow: hidden;
            background-color: white;
            border: 2px solid @fontShallowColor;
            color: @fontDefaultColor;
          }

          .banAsk {
            background-color: @fontShallowColor;
            text-align: center;
            font-size: 12px;
            line-height: 50px;
            color: white;
            user-select: none;
          }
        }

        .msgList {
          margin-top: 20px;

          li {
            border-bottom: 1px solid @borderColor;
            padding: 10px 0;

            .ask,
            .answer {
              margin: 8px 0;
              width: 100%;

              .note {
                display: inline-block;
                color: white;
                text-align: center;
                width: 20px;
                height: 20px;
                border-radius: 50%;
                font-size: 10px;
                line-height: 20px;
              }

              .text {
                font-size: 14px;
              }

              .tipsInfo {
                float: right;
                font-size: 14px;
                color: @fontDefaultColor;
              }
            }

            .ask {
              .note {
                background-color: @falseColor;
              }
            }

            .answer {
              .note {
                background-color: @mainColor;
              }
            }
          }
        }
      }
    }

    .typeGoods {
      margin: 50px 0;
      border: 1px solid @borderColor;
      padding-top: 0;

      .title {
        text-align: center;
        width: 100%;
        height: 40px;
        line-height: 40px;
        background-color: #f5f5f5;
        font-weight: 600;
        border-bottom: 1px solid @borderColor;
      }

      .list {
        .GoodsItem {
          display: block;
          border-bottom: 1px dotted @borderColor;
          margin: 0 auto;
        }
      }
    }
  }

  .ban {
    user-select: none;
    cursor: not-allowed;
  }
}
</style>
