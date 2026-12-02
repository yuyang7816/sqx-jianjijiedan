<template>
  <div class="od-page">
    <div class="nf-page-hero od-page__hero">
      <a href="#" class="od-page__back" @click.prevent="prev">
        <icon-svg name="jiantou" class="od-page__back-icon"></icon-svg>
        返回
      </a>
      <span class="nf-page-hero__badge">自营商城</span>
      <h2 class="nf-page-hero__title">订单详情</h2>
      <p class="nf-page-hero__desc">查看自营商城订单完整信息，含商品、发货、收货与物流/虚拟商品信息</p>
      <div class="nf-page-hero__bar"></div>
    </div>

    <el-row :gutter="12" class="od-page__main">
      <el-col :span="15" :xs="24">
        <div class="nf-filter-card od-page__card">
          <div class="nf-filter-card__head">
            <i class="el-icon-document"></i>
            <span>订单信息</span>
          </div>
          <div class="nf-filter-card__body od-page__card-body">
            <div class="od-page__info-row">
              <div class="od-page__info-item od-page__info-item--wide">
                <span class="od-page__info-label">订单号:</span>
                <span class="od-page__info-value">{{ tableData.orderNum }}</span>
              </div>
              <div class="od-page__info-item">
                <span class="od-page__info-label">订单备注:</span>
                <span class="od-page__info-value">{{ tableData.descrition ? tableData.descrition : '暂无备注' }}</span>
              </div>
            </div>
            <div class="od-page__info-row">
              <div class="od-page__info-item od-page__info-item--wide">
                <span class="od-page__info-label">订单状态:</span>
                <span class="od-page__info-value">
                  <span class="od-page__status-brand" v-if="tableData.status == 1">待付款</span>
                  <span class="od-page__status-brand" v-if="tableData.status == 2">待发货</span>
                  <span v-if="tableData.status == 3">已发货</span>
                  <span v-if="tableData.status == 4">已收货</span>
                  <span v-if="tableData.status == 5">已取消</span>
                  <span class="od-page__status-brand" v-if="tableData.status == 6">退款中</span>
                  <span v-if="tableData.status == 7">已退款</span>
                  <span v-if="tableData.status === 8">拒绝退款</span>
                  <span class="od-page__status-danger" v-if="tableData.status === 9">拼团中</span>
                  <span v-if="tableData.status === 10">已评价</span>
                </span>
              </div>
              <div class="od-page__info-item">
                <span class="od-page__info-label">支付方式:</span>
                <span class="od-page__info-value">
                  <span class="od-page__value-brand" v-if="tableData.payWay === 1">app微信</span>
                  <span class="od-page__value-brand" v-if="tableData.payWay === 2">微信公众号</span>
                  <span class="od-page__value-brand" v-if="tableData.payWay === 3">微信小程序</span>
                  <span class="od-page__value-brand" v-if="tableData.payWay === 4">app支付宝</span>
                  <span class="od-page__value-brand" v-if="tableData.payWay === 5">H5支付宝</span>
                  <span class="od-page__value-brand" v-if="tableData.payWay === 6">零钱</span>
                  <span class="od-page__value-brand" v-if="tableData.payWay === 7">积分</span>
                  <span v-if="tableData.payWay === null || tableData.payWay === ''">未支付</span>
                </span>
              </div>
            </div>
            <div class="od-page__info-row">
              <div class="od-page__info-item od-page__info-item--wide">
                <span class="od-page__info-label">创建时间:</span>
                <span class="od-page__info-value">{{ tableData.createAt }}</span>
              </div>
              <div class="od-page__info-item">
                <span class="od-page__info-label">付款时间:</span>
                <span class="od-page__info-value">{{ tableData.payTime }}</span>
              </div>
            </div>
          </div>
        </div>

        <div class="nf-table-card od-page__card od-page__goods">
          <div class="nf-filter-card__head">
            <i class="el-icon-goods"></i>
            <span>商品信息</span>
          </div>
          <div class="od-page__goods-table">
            <div class="od-page__goods-head">
              <span class="od-page__goods-col od-page__goods-col--img">商品图片</span>
              <span class="od-page__goods-col od-page__goods-col--title">商品标题</span>
              <span class="od-page__goods-col od-page__goods-col--price">商品价格</span>
              <span class="od-page__goods-col od-page__goods-col--postage">运费</span>
              <span class="od-page__goods-col od-page__goods-col--pay">支付金额</span>
            </div>
            <div class="od-page__goods-row">
              <span class="od-page__goods-col od-page__goods-col--img">
                <img :src="tableData.img" alt="" class="od-page__goods-img">
              </span>
              <span class="od-page__goods-col od-page__goods-col--title">
                <span class="od-page__goods-title">{{ tableData.title }}</span>
                <span class="od-page__goods-spec">规格：{{ tableData.detailJson ? tableData.detailJson : '-' }}</span>
              </span>
              <span class="od-page__goods-col od-page__goods-col--price">￥{{ tableData.price }} x {{ tableData.number }}</span>
              <span class="od-page__goods-col od-page__goods-col--postage">￥{{ tableData.postagePrice }}</span>
              <span class="od-page__goods-col od-page__goods-col--pay od-page__value-danger">￥{{ tableData.payMoney }}</span>
            </div>
          </div>
        </div>
      </el-col>

      <el-col :span="9" :xs="24">
        <div class="nf-filter-card od-page__card">
          <div class="nf-filter-card__head">
            <i class="el-icon-s-promotion"></i>
            <span>发货信息</span>
          </div>
          <div class="nf-filter-card__body od-page__card-body">
            <div class="od-page__info-row">
              <div class="od-page__info-item">
                <span class="od-page__info-label">发货人:</span>
                <span class="od-page__info-value">官方</span>
              </div>
              <div class="od-page__info-item">
                <span class="od-page__info-label">订单数量:</span>
                <span class="od-page__info-value">{{ tableData.number }}件</span>
              </div>
            </div>
          </div>
        </div>

        <div class="nf-filter-card od-page__card">
          <div class="nf-filter-card__head">
            <i class="el-icon-location-outline"></i>
            <span>收货信息</span>
          </div>
          <div class="nf-filter-card__body od-page__card-body">
            <div class="od-page__info-row">
              <div class="od-page__info-item">
                <span class="od-page__info-label">收货人:</span>
                <span class="od-page__info-value">{{ tableData.consignee }}</span>
              </div>
              <div class="od-page__info-item">
                <span class="od-page__info-label">手机号:</span>
                <span class="od-page__info-value">{{ tableData.mobile }}</span>
              </div>
            </div>
            <div class="od-page__info-row">
              <div class="od-page__info-item od-page__info-item--full">
                <span class="od-page__info-label">收货地址:</span>
                <span class="od-page__info-value">{{ tableData.provinces }}{{ tableData.detail }}</span>
              </div>
            </div>
          </div>
        </div>

        <div class="nf-filter-card od-page__card" v-if="tableData.isExpress == 1">
          <div class="nf-filter-card__head">
            <i class="el-icon-truck"></i>
            <span>物流信息</span>
          </div>
          <div class="nf-filter-card__body od-page__card-body">
            <div class="od-page__info-row" v-if="tableData.status == 3 || tableData.status == 4">
              <div class="od-page__info-item">
                <span class="od-page__info-label">物流公司:</span>
                <span class="od-page__info-value">{{ tableData.expressName }}</span>
              </div>
              <div class="od-page__info-item">
                <span class="od-page__info-label">运单号:</span>
                <span class="od-page__info-value">{{ tableData.expressNumber }}</span>
              </div>
            </div>
            <div class="od-page__empty" v-if="tableData.status !== 3 && tableData.status !== 4">暂无信息</div>
          </div>
        </div>

        <div class="nf-filter-card od-page__card" v-else>
          <div class="nf-filter-card__head">
            <i class="el-icon-tickets"></i>
            <span>虚拟商品信息</span>
          </div>
          <div class="nf-filter-card__body od-page__card-body">
            <div class="od-page__info-row">
              <div class="od-page__info-item od-page__info-item--full">
                <span class="od-page__info-label">商品标题:</span>
                <span class="od-page__info-value">{{ virtualData.title }}</span>
              </div>
            </div>
            <div class="od-page__info-row">
              <div class="od-page__info-item od-page__info-item--full">
                <span class="od-page__info-label">兑换码:</span>
                <span class="od-page__info-value">{{ virtualData.content }}</span>
              </div>
            </div>
            <div class="od-page__info-row">
              <div class="od-page__info-item od-page__info-item--full">
                <span class="od-page__info-label">兑换地址:</span>
                <span class="od-page__info-value">{{ virtualData.linkUrl }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        id: '',
        expressName: '',
        expressNumber: '',
        orderName: '',
        orderNumber: '',
        virtualId: '',
        dialogFormVisible: false,
        tableData: {},
        discussData: '',
        virtualData: {},
      }
    },

    methods: {
      // 获取评价数据
      discusselect() {
        let id = this.$route.query.id
        let page = this.page - 1
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl2('/selfGoodsComment/findByOrderId'),
          method: 'get',
          params: this.$http.adornParams({
            'orderId': id
          })
        }).then(({
          data
        }) => {
          if (data && data.status == 0) {
            this.tableDataLoading = false
            let returnData = data.data;
            this.discussData = returnData
          } else {
            this.$message.error(data.msg)
          }

        })
      },
      // 返回上一级
      prev() {
        this.$router.back()
      },
      // 获取订单详情数据
      dataSelect() {
        let id = this.$route.query.id
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('selfOrders/find'),
          method: 'get',
          params: this.$http.adornParams({
            'id': id
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.tableData = returnData
          this.virtualId = returnData.virtualId
          console.log(this.virtualId)
          this.$http({
            url: this.$http.adornUrl('selfGoodsVirtual/find'),
            method: 'get',
            params: this.$http.adornParams({
              'id': this.virtualId
            })
          }).then(({
            data
          }) => {
            this.tableDataLoading = false
            let returnData = data.data;
            this.virtualData = returnData
          })
        })
      }
    },
    activated() {
      this.dataSelect()
      this.discusselect()
    }
  };
</script>

<style scoped>
.od-page {
  min-height: 0;
}

.od-page__hero {
  margin-bottom: 12px;
}

.od-page__back {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  margin-bottom: 8px;
  font-size: 14px;
  color: #606266;
  text-decoration: none;
}

.od-page__back:hover {
  color: #02c87d;
}

.od-page__back-icon {
  width: 1.2em;
  height: 1.2em;
}

.od-page__main {
  margin: 0 !important;
}

.od-page__card {
  margin-bottom: 12px;
}

.od-page__card-body {
  padding-top: 0;
}

.od-page__info-row {
  display: flex;
  flex-wrap: wrap;
  gap: 8px 16px;
  padding: 12px 0;
  border-bottom: 1px solid #e8eaed;
}

.od-page__info-row:first-child {
  padding-top: 0;
}

.od-page__info-row:last-child {
  border-bottom: none;
  padding-bottom: 0;
}

.od-page__info-item {
  flex: 1;
  min-width: 140px;
  font-size: 14px;
  line-height: 1.6;
}

.od-page__info-item--wide {
  flex: 1.6;
  min-width: 200px;
}

.od-page__info-item--full {
  flex: 1 1 100%;
  min-width: 0;
}

.od-page__info-label {
  color: #909399;
  margin-right: 8px;
}

.od-page__info-value {
  color: #606266;
  word-break: break-word;
}

.od-page__status-brand {
  color: #02c87d;
}

.od-page__status-danger {
  color: #f56c6c;
}

.od-page__value-brand {
  color: #02c87d;
}

.od-page__value-danger {
  color: #f56c6c;
}

.od-page__goods {
  padding: 0;
  overflow: hidden;
}

.od-page__goods .nf-filter-card__head {
  padding: 12px 16px 0;
  margin-bottom: 0;
}

.od-page__goods-table {
  margin-top: 12px;
  border-top: 1px solid #e8eaed;
}

.od-page__goods-head {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  background: #f7f8fa;
  font-size: 14px;
  font-weight: 500;
  color: #303133;
}

.od-page__goods-row {
  display: flex;
  align-items: flex-start;
  padding: 12px 16px;
  border-top: 1px solid #e8eaed;
  font-size: 14px;
  color: #606266;
}

.od-page__goods-col {
  flex-shrink: 0;
}

.od-page__goods-col--img {
  width: 80px;
}

.od-page__goods-col--title {
  flex: 1;
  min-width: 0;
  padding-right: 12px;
}

.od-page__goods-col--price {
  width: 120px;
}

.od-page__goods-col--postage {
  width: 72px;
}

.od-page__goods-col--pay {
  width: 96px;
}

.od-page__goods-img {
  width: 40px;
  height: 40px;
  object-fit: cover;
  border-radius: 4px;
  border: 1px solid #e8eaed;
}

.od-page__goods-title {
  display: block;
  line-height: 1.5;
  margin-bottom: 4px;
}

.od-page__goods-spec {
  display: block;
  font-size: 13px;
  color: #909399;
}

.od-page__empty {
  padding: 8px 0;
  font-size: 14px;
  color: #909399;
}

@media (max-width: 768px) {
  .od-page__goods-head {
    display: none;
  }

  .od-page__goods-row {
    flex-direction: column;
    gap: 8px;
  }

  .od-page__goods-col--img,
  .od-page__goods-col--price,
  .od-page__goods-col--postage,
  .od-page__goods-col--pay {
    width: auto;
  }

  .od-page__info-item,
  .od-page__info-item--wide {
    flex: 1 1 100%;
    min-width: 0;
  }
}
</style>
