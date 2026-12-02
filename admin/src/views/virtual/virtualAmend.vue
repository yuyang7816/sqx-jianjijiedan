<template>
  <div class="virtual-amend-page">
    <div class="nf-page-hero virtual-amend-page__hero">
      <span class="nf-page-hero__badge">虚拟商品</span>
      <h2 class="nf-page-hero__title">兑换码列表</h2>
      <p class="nf-page-hero__desc">查看与管理商品兑换码，支持按码筛选、批量启停与单条修改</p>
      <div class="nf-page-hero__bar"></div>
    </div>

    <div class="nf-filter-card virtual-amend-page__filter">
      <div class="nf-filter-card__head">
        <i class="el-icon-search"></i>
        <span>筛选条件</span>
      </div>
      <div class="nf-filter-card__body virtual-amend-page__filter-body">
        <div class="virtual-amend-page__filter-fields">
          <div class="virtual-amend-page__filter-item">
            <span class="virtual-amend-page__filter-label">兑换码</span>
            <el-input class="virtual-amend-page__filter-input" @keydown.enter.native="select" clearable placeholder="请输入兑换码" v-model="content"></el-input>
          </div>
          <div class="virtual-amend-page__filter-actions">
            <el-button size="mini" type="primary" icon="document" @click="select">查询</el-button>
            <el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
            <el-button size="mini" type="danger" icon="document" :disabled="checkBoxData.length <= 0" @click="closes()">批量关闭</el-button>
            <el-button size="mini" type="primary" icon="document" :disabled="checkBoxData.length <= 0" @click="closes2()">批量开启</el-button>
            <el-button size="mini" type="primary" icon="document" @click="prev">返回上一页</el-button>
            <el-button size="mini" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
          </div>
        </div>
        <span class="virtual-amend-page__filter-tip">
          <i class="el-icon-document"></i>
          共 {{ tableData.totalElements || 0 }} 条兑换码记录
        </span>
      </div>
    </div>

    <div class="nf-table-card virtual-amend-page__table">
      <el-table
        @selection-change="changeFun"
        v-loading="tableDataLoading"
        :data="tableData.content"
        class="virtual-amend-page__table-inner">
        <el-table-column type="selection" fixed>
        </el-table-column>
        <el-table-column
          prop="id"
          label="编号"
          width="80">
        </el-table-column>
        <el-table-column
          prop="coverImg"
          label="商品图片">
          <template slot-scope="scope">
            <img :src="scope.row.coverImg" alt="" width="60" height="60" class="virtual-amend-page__thumb">
          </template>
        </el-table-column>
        <el-table-column
          prop="title"
          label="商品标题"
          width="200">
        </el-table-column>
        <el-table-column
          prop="content"
          label="兑换码">
        </el-table-column>
        <el-table-column
          prop="linkUrl"
          label="兑换地址"
          width="200">
        </el-table-column>
        <el-table-column
          label="订单号"
          width="180">
          <template slot-scope="scope">
            <span class="virtual-amend-page__link" @click="orderDetails(scope.row.orderId)">{{scope.row.orderNum?scope.row.orderNum:'暂无'}}</span>
          </template>
        </el-table-column>
        <el-table-column
          label="支付金额">
          <template slot-scope="scope">
            <span>{{scope.row.payMoney?scope.row.payMoney:'暂无'}}</span>
          </template>
        </el-table-column>
        <el-table-column
          label="支付方式">
          <template slot-scope="scope">
            <span>{{scope.row.payWay==1 ? '微信' : scope.row.payWay==2? '支付宝' : '零钱'}}</span>
          </template>
        </el-table-column>
        <el-table-column
          label="用户名">
          <template slot-scope="scope">
            <span>{{scope.row.nickName ? scope.row.nickName:'暂无'}}</span>
          </template>
        </el-table-column>
        <el-table-column
          label="电话"
          width="150">
          <template slot-scope="scope">
            <span>{{scope.row.phone?scope.row.phone:'暂无'}}</span>
          </template>
        </el-table-column>
        <el-table-column
          prop="status"
          label="状态"
          fixed="right">
          <template slot-scope="scope">
            <span class="virtual-amend-page__status--active" v-if="scope.row.status == '1'">正常</span>
            <span v-if="scope.row.status == '2'">关闭</span>
            <span v-if="scope.row.status == '3'">已使用</span>
          </template>
        </el-table-column>
        <el-table-column
          prop="createTime"
          label="出售时间"
          width="160">
          <template slot-scope="scope">
            <span>{{scope.row.expressTime?scope.row.expressTime:'未出售'}}</span>
          </template>
        </el-table-column>
        <el-table-column
          prop="createTime"
          label="创建时间"
          width="160">
        </el-table-column>
        <el-table-column
          label="操作"
          width="100"
          fixed="right">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              v-if="scope.row.status!==3"
              @click="compile(scope.row)">修改
            </el-button>
            <el-button
              v-if="scope.row.status==3"
              size="mini"
              type="primary"
              disabled>修改
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="virtual-amend-page__pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :page-sizes="[10, 15, 20, 25]"
          :page-size="size"
          :current-page="page"
          layout="total,sizes, prev, pager, next"
          :total="tableData.totalElements">
        </el-pagination>
      </div>
    </div>

    <!-- 修改兑换码 -->
    <el-dialog title="兑换码修改" :visible.sync="dialogFormVisible" center>
      <el-form :model="form">
        <el-form-item label="兑换地址：" :label-width="formLabelWidth">
          <el-input v-model="form.linkUrl" style="width:65%;" placeholder="请输入兑换地址"></el-input>
        </el-form-item>
        <el-form-item label="兑换码：" :label-width="formLabelWidth">
          <el-input v-model="form.content" style="width:65%;" placeholder="请输入兑换码"></el-input>
        </el-form-item>
        <el-form-item label="状态：" :label-width="formLabelWidth">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">正常</el-radio>
            <el-radio :label="2">关闭</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="compileNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
	export default {
        data() {
          return {
          size:10,
          page:1,
          title:'',
          linkUrl:'',
          content:'',
          goodsId:'',
          coverImg:'',
          content:'',
          type:'',
          status:0,
          form:{
            id:'',
            goodsId:'',
            title:'',
            linkUrl:'',
            content:'',
            coverImg:'',
            status:'',
            createTime:'',
          },
		  checkBoxData: [],
          formLabelWidth:'200px',
          tableDataLoading:false,
          dialogFormVisible:false,
          tableData:[],
        }
      },
      methods: {
		orderDetails (id) {
		      this.$router.push({path: '/orderDetails', query: {id: id}})
		},
		changeFun(val) {
		  	this.checkBoxData = val;
		},
        prev(){
        	this.$router.back()
        },
        handleSizeChange(val) {
          this.size = val;
          this.shopSelect()
        },
        handleCurrentChange(val) {
          this.page = val;
          this.shopSelect()
        },
        refresh(){
          this.shopSelect()
        },
        compile(row){
          this.dialogFormVisible = true
          this.form.title = row.title
          this.form.coverImg = row.coverImg
          this.form.goodsId = row.goodsId
          this.form.linkUrl = row.linkUrl
          this.form.content = row.content
          this.form.id = row.id
          this.form.status = row.status
          this.form.createTime = row.createTime
        },
        compileNoticeTo(){
          this.$http({
            url: this.$http.adornUrl('/selfGoodsVirtual/update'),
            method: 'post',
            data: this.$http.adornData({
            'title':this.form.title,
            'content':this.form.content,
            'linkUrl':this.form.linkUrl,
            'goodsId':this.form.goodsId,
            'coverImg':this.form.coverImg,
            'id':this.form.id,
            'status':this.form.status,
            'createTime':this.form.createTime,
            })
          }).then(({data}) => {
            this.dialogFormVisible = false
              this.$message({
                message: '操作成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                 this.shopSelect()
                }
              })
          })
        },
		select () {
			if (this.content == '') {
			    this.$notify({
			        title: '提示',
			        duration: 1800,
			        message: '请输入兑换码查询',
			        type: 'warning'
			    });
			    return
			}
			let page = this.page-1
			this.tableDataLoading = true
			this.$http({
			 url: this.$http.adornUrl('/selfGoodsVirtual/list'),
			 method: 'get',
			 params: this.$http.adornParams({
			  'page':page,
			  'size':this.size,
			  'content':this.content,
			 })
			}).then(({data}) => {
			  this.tableDataLoading = false
			  let returnData = data.data;
			  this.tableData = returnData
			})
		},
		cleans(){
			this.content = ''
			this.shopSelect()
		},
		closes(id){
			let checkBoxData = this.checkBoxData
			for (var i in checkBoxData){
				this.$http({
				  url: this.$http.adornUrl('selfGoodsVirtual/update'),
				  method: 'post',
				  data: this.$http.adornData({
					  'title':checkBoxData[i].title,
					  'content':checkBoxData[i].content,
					  'linkUrl':checkBoxData[i].linkUrl,
					  'goodsId':checkBoxData[i].goodsId,
					  'coverImg':checkBoxData[i].coverImg,
					  'id':checkBoxData[i].id,
					  'status':2,
					  'createTime':checkBoxData[i].createTime,
				  })
				}).then(({data}) => {
					this.$message({
						message: '批量关闭成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
						  this.shopSelect()
						}
					})
				})
			}	
		},
		closes2(id){
			let checkBoxData = this.checkBoxData
			for (var i in checkBoxData){
				this.$http({
				  url: this.$http.adornUrl('selfGoodsVirtual/update'),
				  method: 'post',
				  data: this.$http.adornData({
					  'title':checkBoxData[i].title,
					  'content':checkBoxData[i].content,
					  'linkUrl':checkBoxData[i].linkUrl,
					  'goodsId':checkBoxData[i].goodsId,
					  'coverImg':checkBoxData[i].coverImg,
					  'id':checkBoxData[i].id,
					  'status':1,
					  'createTime':checkBoxData[i].createTime,
				  })
				}).then(({data}) => {
					this.$message({
						message: '批量关闭成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
						  this.shopSelect()
						}
					})
				})
			}	
		},
        shopSelect () {
          let page = this.page-1
          let goodsId = this.$route.query.goodsId
          this.tableDataLoading = true
          this.$http({
           url: this.$http.adornUrl('/selfGoodsVirtual/list'),
           method: 'get',
           params: this.$http.adornParams({
            'page':page,
            'size':this.size,
            'goodsId':goodsId,
           })
          }).then(({data}) => {
            this.tableDataLoading = false
            let returnData = data.data;
            this.tableData = returnData
          })
        },
      },
      mounted() {
        this.shopSelect()
      }
	  };
</script>

<style scoped>
.virtual-amend-page {
  min-height: 0;
  overflow-x: hidden;
}

.virtual-amend-page__hero {
  margin-bottom: 12px;
}

.virtual-amend-page__filter {
  margin-bottom: 12px;
}

.virtual-amend-page__filter-body {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.virtual-amend-page__filter-fields {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px 16px;
}

.virtual-amend-page__filter-item {
  display: inline-flex;
  align-items: center;
  gap: 8px;
}

.virtual-amend-page__filter-label {
  flex-shrink: 0;
  font-size: 13px;
  color: #606266;
}

.virtual-amend-page__filter-input {
  width: 180px;
}

.virtual-amend-page__filter-actions {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.virtual-amend-page__filter-tip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #909399;
}

.virtual-amend-page__filter-tip i {
  font-size: 15px;
  color: #02c87d;
}

.virtual-amend-page__table {
  padding: 16px;
  margin-bottom: 0;
  overflow: hidden;
}

.virtual-amend-page__table-inner {
  width: 100%;
}

.virtual-amend-page__table >>> .el-table__header-wrapper th {
  background: #f7f8fa;
  color: #303133;
  font-weight: 500;
}

.virtual-amend-page__table >>> .el-table td,
.virtual-amend-page__table >>> .el-table th {
  border-color: #e8eaed;
}

.virtual-amend-page__table >>> .el-table::before {
  display: none;
}

.virtual-amend-page__table >>> .el-table__body tr:hover > td {
  background-color: #fafbfc;
}

.virtual-amend-page__thumb {
  border-radius: 6px;
  vertical-align: middle;
}

.virtual-amend-page__link {
  color: #02c87d;
  cursor: pointer;
}

.virtual-amend-page__status--active {
  color: #02c87d;
}

.virtual-amend-page__pagination {
  display: flex;
  justify-content: center;
  padding: 12px 0 0;
  border-top: 1px solid #e8eaed;
  margin-top: 12px;
}

@media (max-width: 768px) {
  .virtual-amend-page__table {
    padding: 12px;
  }

  .virtual-amend-page__filter-fields {
    flex-direction: column;
    align-items: flex-start;
  }

  .virtual-amend-page__filter-input {
    width: 100%;
  }

  .virtual-amend-page__pagination {
    overflow-x: auto;
  }
}
</style>
