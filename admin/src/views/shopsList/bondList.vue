<template>
  <div class="bond-page">
    <div class="nf-page-hero bond-page__hero">
      <span class="nf-page-hero__badge">商家管理</span>
      <h2 class="nf-page-hero__title">保证金明细</h2>
      <p class="nf-page-hero__desc">查看商铺保证金缴纳与退还明细，含金额变动、标题与状态</p>
      <div class="nf-page-hero__bar"></div>
    </div>

    <div class="nf-filter-card bond-page__filter">
      <div class="nf-filter-card__head">
        <i class="el-icon-coin"></i>
        <span>明细列表</span>
      </div>
      <div class="nf-filter-card__body bond-page__filter-body">
        <div class="bond-page__filter-left">
          <a href="#" class="bond-page__back" @click.prevent="prev">
            <icon-svg name="jiantou" class="bond-page__back-icon"></icon-svg>
            返回
          </a>
          <span class="bond-page__filter-tip">
            <i class="el-icon-document"></i>
            共 {{ tableData.totalCount || 0 }} 条保证金记录
          </span>
        </div>
      </div>
    </div>

    <div class="nf-table-card bond-page__table">
      <el-table
        v-loading="tableDataLoading"
        :data="tableData.list"
        class="bond-page__table-inner">
        <el-table-column fixed prop="id" label="编号" width="80">
        </el-table-column>
        <!-- <el-table-column prop = "nickName" label = "用户昵称" width = "120">
        	<template slot-scope="scope">
        		<div style="color: #02c87d;cursor: pointer;" @click="updates(scope.row)">{{scope.row.nickName?scope.row.nickName:'未绑定'}}</div>
        	</template>
        </el-table-column> -->
        <el-table-column prop="money" label="保证金" width="100">
          <template slot-scope="scope">
            <span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
            <span style="color: #008200;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
          </template>
        </el-table-column>
        <!-- <el-table-column prop="phone" label="手机号" width="150">
          <template slot-scope="scope">
            <span>{{scope.row.phone ? scope.row.phone : '暂无'}}</span>
          </template>
        </el-table-column> -->

        <el-table-column prop="title" label="标题">
        </el-table-column>
        <el-table-column prop="content" label="内容">
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="150">
        </el-table-column>
        <el-table-column prop="type" label="状态" width="100" fixed="right">
          <template slot-scope="scope">
            <span v-if="scope.row.type == 1">已交保证金</span>
            <span v-if="scope.row.type == 2">已退保证金</span>
          </template>
        </el-table-column>
      </el-table>
      <div class="bond-page__pagination">
        <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
          :page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page" layout="total,sizes, prev, pager, next"
          :total="tableData.totalCount">
        </el-pagination>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        limit: 10,
        page: 1,
        activeName: 'first',
        tableDataLoading: false,
        dialogFormVisible: false,
        tableData: {},
        shopId:'',
      }
    },
    methods: {
    

      handleSizeChange(val) {
        this.limit = val;
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val;
        this.dataSelect()
      },
			handleSizeChangeBzj(val) {
				this.limit = val
				this.baozhengjinSelect()
			},
			handleCurrentChangeBzj(val) {
				this.page = val
				this.baozhengjinSelect()
			},
      // 获取派单数据列表
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('admin/shop/selectShopCashDepositList'),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.page,
            'limit': this.limit,
            'shopId': this.shopId
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.tableData = returnData
        })
      },
      // 返回上一级
      prev() {
        this.$router.back()
      },
    },
    mounted() {
      this.shopId = this.$route.query.shopId
      this.dataSelect()
    }
  };
</script>

<style scoped>
.bond-page {
  min-height: 0;
  overflow-x: hidden;
}

.bond-page__hero {
  margin-bottom: 12px;
}

.bond-page__filter {
  margin-bottom: 12px;
}

.bond-page__filter-body {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 12px;
}

.bond-page__filter-left {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 16px;
}

.bond-page__back {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 14px;
  color: #02c87d;
  text-decoration: none;
  cursor: pointer;
}

.bond-page__back:hover {
  color: #01965d;
}

.bond-page__back-icon {
  width: 1.2em;
  height: 1.2em;
}

.bond-page__filter-tip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #909399;
}

.bond-page__filter-tip i {
  font-size: 15px;
  color: #02c87d;
}

.bond-page__table {
  padding: 0;
  margin-bottom: 0;
  overflow: hidden;
}

.bond-page__table-inner {
  width: 100%;
}

.bond-page__table >>> .el-table__header-wrapper th {
  background: #f7f8fa;
  color: #303133;
  font-weight: 500;
}

.bond-page__table >>> .el-table td,
.bond-page__table >>> .el-table th {
  border-color: #e8eaed;
}

.bond-page__table >>> .el-table::before {
  display: none;
}

.bond-page__table >>> .el-table__body tr:hover > td {
  background-color: #fafbfc;
}

.bond-page__pagination {
  display: flex;
  justify-content: center;
  padding: 12px 16px;
  border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
  .bond-page__filter-body {
    flex-direction: column;
    align-items: flex-start;
  }

  .bond-page__filter-left {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }

  .bond-page__pagination {
    padding: 12px;
    overflow-x: auto;
  }
}
</style>
