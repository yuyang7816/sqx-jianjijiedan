<template>
	<div class="fo-page">
		<div class="nf-page-hero fo-page__hero">
			<span class="nf-page-hero__badge">自营商城</span>
			<h2 class="nf-page-hero__title">分销订单</h2>
			<p class="nf-page-hero__desc">查看与管理分销佣金订单，支持按分销状态、手机号筛选及用户详情跳转</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card fo-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-card__body fo-page__filter-body">
				<div class="fo-page__filter-fields">
					<div class="fo-page__filter-item">
						<span class="fo-page__filter-label">分销状态：</span>
						<el-select
							v-model="status"
							placeholder="请选择分销类型"
							class="fo-page__filter-select"
							@change="selectTrigger(status)">
							<el-option
								v-for="item in statusnum"
								:key="item.value"
								:label="item.label"
								:value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="fo-page__filter-item">
						<span class="fo-page__filter-label">手机号：</span>
						<el-input
							class="fo-page__filter-input"
							@keydown.enter.native="select"
							clearable
							placeholder="请输入手机号"
							v-model="phone">
						</el-input>
					</div>
					<div class="fo-page__filter-actions">
						<el-button size="mini" type="primary" icon="document" @click="select">查询</el-button>
						<el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
					</div>
				</div>
				<span class="fo-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ totalnum || 0 }} 条分销订单
				</span>
			</div>
		</div>

		<div class="nf-table-card fo-page__table">
			<el-table
				v-loading="tableDataLoading"
				:data="tableData"
				class="fo-page__table-inner">
				<el-table-column prop="id" label="编号">
				</el-table-column>
				<el-table-column prop="userId" label="用户id">
					<template slot-scope="scope">
						<span class="fo-page__link" @click="updates(scope.row)">{{ scope.row.userId }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
				</el-table-column>
				<el-table-column prop="commissionPrice" label="订单佣金">
				</el-table-column>
				<el-table-column prop="status" label="分销状态">
					<template slot-scope="scope">
						<span v-if="scope.row.status == 1">未到账</span>
						<span v-if="scope.row.status == 2">已到账</span>
					</template>
				</el-table-column>
				<el-table-column prop="detail" label="分销明细">
				</el-table-column>
				<el-table-column prop="createAt" label="创建时间">
				</el-table-column>
			</el-table>
			<div class="fo-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]"
					:page-size="size"
					:current-page="page"
					layout="total,sizes, prev, pager, next"
					:total="totalnum">
				</el-pagination>
			</div>
		</div>
	</div>
</template>
<script>
	export default {
	    data() {
	      return {
				size:5,
				page:1,
				userId:'',
				phone:'',
				totalnum:0,
				moneyFrom:0,
				formLabelWidth:'200px',
				activeName: 'first',
				tableDataLoading:false,
				tableData:[],
				status:0,
				statusnum: [
				  {
				    value: 0,
				    label: '全部'
				  }, {
				    value: 1,
				    label: '未到账'
				  }, {
				    value: 2,
				    label: '已到账'
				  }],
			}
		},
		filters: {
		  numFilter (value) {
		    let realVal = ''
		    if (!isNaN(value) && value!== '') {
		      // 截取当前数据到小数点后两位
		      realVal = parseFloat(value).toFixed(2)
		    } else {
		      realVal = '--'
		    }
		    return realVal
		  }
		},
		methods: {
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 详情跳转
			updates (row) {
			  this.$router.push({path: '/userDetail', query: {userId: row.userId}})
			},
			// 详情跳转
			updates (row) {
			  this.$router.push({path: '/userDetail', query: {userId: row.userId}})
			},
			selectTrigger(){
				this.size = 5
				this.page = 1
				this.dataSelect()
			},
			//搜索
			select(){
				this.page = 1
				this.size = 5
				this.dataSelect()
			},
			// 重置
			cleans(){
				this.status = 0
				this.phone = ''
				this.dataSelect()
			},
			// 获取订单数据
			dataSelect () {
			  let page = this.page-1
			  this.tableDataLoading = true
			  this.$http({
				url: this.$http.adornUrl('ordersRelation/list'),
				method: 'get',
				params: this.$http.adornParams({
					'page':page,
					'size':this.size,
					'userId':this.userId,
					'phone':this.phone,
					'status':this.status,
					'moneyFrom':this.moneyFrom
				})
			  }).then(({data}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData.content
					this.totalnum = returnData.totalElements
			  })
			}
		},
		mounted() {
			this.dataSelect()
		}
	  };
</script>
<style scoped>
.fo-page {
	min-height: 0;
}

.fo-page__hero {
	margin-bottom: 12px;
}

.fo-page__filter {
	margin-bottom: 12px;
}

.fo-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.fo-page__filter-fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.fo-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.fo-page__filter-label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
}

.fo-page__filter-select {
	width: 150px;
}

.fo-page__filter-input {
	width: 150px;
}

.fo-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.fo-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.fo-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.fo-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.fo-page__table-inner {
	width: 100%;
}

.fo-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.fo-page__table >>> .el-table td,
.fo-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.fo-page__table >>> .el-table::before {
	display: none;
}

.fo-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.fo-page__link {
	color: #02c87d;
	cursor: pointer;
}

.fo-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.fo-page__filter-fields {
		flex-direction: column;
		align-items: flex-start;
	}

	.fo-page__filter-select,
	.fo-page__filter-input {
		width: 100%;
		min-width: 0;
	}

	.fo-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
