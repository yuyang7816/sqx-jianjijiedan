<template>
	<div class="ind-page">
		<div class="nf-page-hero ind-page__hero">
			<span class="nf-page-hero__badge">积分管理</span>
			<h2 class="nf-page-hero__title">活动详情</h2>
			<p class="nf-page-hero__desc">查看积分推送活动参与明细，含昵称、活动名称、描述、金额与创建时间</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card ind-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-tickets"></i>
				<span>明细列表</span>
			</div>
			<div class="nf-filter-card__body ind-page__filter-body">
				<div class="ind-page__filter-left">
					<a href="#" class="ind-page__back" @click.prevent="prev">
						<icon-svg name="jiantou" class="ind-page__back-icon"></icon-svg>
						返回
					</a>
					<span class="ind-page__filter-tip">
						<i class="el-icon-document"></i>
						共 {{ tableData.totalCount || 0 }} 条活动明细
					</span>
				</div>
			</div>
		</div>

		<div class="nf-table-card ind-page__table">
			<el-table
				v-loading="tableDataLoading"
				:data="tableData.list"
				class="ind-page__table-inner">
				<el-table-column prop="nickName" label="昵称" width="150">
					<template slot-scope="scope">
						<span class="ind-page__nick-link">{{ scope.row.nickName ? scope.row.nickName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="integralName" label="活动名称" width="150">
				</el-table-column>
				<el-table-column prop="describes" label="活动描述">
				</el-table-column>
				<el-table-column prop="money" label="活动金额">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
			</el-table>
			<div class="ind-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 15, 20, 25]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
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
				tableDataLoading: true,
				tableData: []
			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				let sendMoneyId = this.$route.query.sendMoneyId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('integral/selectSendMoneyDetailsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'sendMoneyId': sendMoneyId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.ind-page {
	min-height: 0;
	overflow-x: hidden;
}

.ind-page__hero {
	margin-bottom: 12px;
}

.ind-page__filter {
	margin-bottom: 12px;
}

.ind-page__filter-body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.ind-page__filter-left {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 16px;
}

.ind-page__back {
	display: inline-flex;
	align-items: center;
	gap: 4px;
	font-size: 14px;
	color: #02c87d;
	text-decoration: none;
	cursor: pointer;
}

.ind-page__back:hover {
	color: #01965d;
}

.ind-page__back-icon {
	width: 1.2em;
	height: 1.2em;
}

.ind-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.ind-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.ind-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.ind-page__table-inner {
	width: 100%;
}

.ind-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.ind-page__table >>> .el-table td,
.ind-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.ind-page__table >>> .el-table::before {
	display: none;
}

.ind-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.ind-page__nick-link {
	color: #02c87d;
	cursor: pointer;
}

.ind-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.ind-page__filter-body {
		flex-direction: column;
		align-items: flex-start;
	}

	.ind-page__filter-left {
		flex-direction: column;
		align-items: flex-start;
		gap: 8px;
	}

	.ind-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
