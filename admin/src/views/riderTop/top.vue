<template>
	<div class="top-page">
		<div class="nf-page-hero top-page__hero">
			<span class="nf-page-hero__badge">排行榜</span>
			<h2 class="nf-page-hero__title">排行榜管理</h2>
			<p class="nf-page-hero__desc">查看师傅收益排行榜，支持刷新榜单数据与用户详情跳转</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card top-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-trophy"></i>
				<span>榜单筛选</span>
			</div>
			<div class="nf-filter-card__body top-page__filter-body">
				<span class="top-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ homeData.total || 0 }} 条排行记录
				</span>
				<el-button size="mini" type="primary" icon="el-icon-refresh" @click="cleans">刷新</el-button>
			</div>
		</div>

		<el-tabs v-model="activeName" @tab-click="handleClick" class="top-page__tabs">
			<el-tab-pane label="师傅收益排行榜" name="first">
				<div class="nf-table-card top-page__table">
					<el-table v-loading="tableDataLoading" :data="homeData.records" class="top-page__table-inner">
						<el-table-column fixed prop="userId" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="userName" label="师傅昵称">
							<template slot-scope="scope">
								<span class="top-page__link" @click="updatesvideo(scope.row)">
									{{ scope.row.userName ? scope.row.userName : '未绑定' }}
								</span>
							</template>
						</el-table-column>
						<el-table-column prop="nickName" label="头像">
							<template slot-scope="scope">
								<span class="top-page__link" v-if="scope.row.avatar" @click="updatesvideo(scope.row)">
									<img :src="scope.row.avatar" width="40" height="40" class="top-page__avatar" />
								</span>
								<span v-else>暂无头像</span>
							</template>
						</el-table-column>
						<el-table-column prop="money" label="总收益">
						</el-table-column>
					</el-table>
					<div class="top-page__pagination">
						<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
							:page-sizes="[10, 20, 30, 40]" :page-size="size" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="homeData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				state: '',
				limit: 10,
				title: '',
				type: 1,
				activeName: 'first',
				tableDataLoading: true,
				homeData: {},
				flag: 1,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				flags: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				var hh = now.getHours() < 10 ? '0' + now.getHours() : now.getHours()
				var mm = now.getMinutes() < 10 ? '0' + now.getMinutes() : now.getMinutes()
				var ss = now.getSeconds() < 10 ? '0' + now.getSeconds() : now.getSeconds()
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			handleSizeChange1(val) {
				this.limit = val
				this.homeSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.homeSelect()
			},
			handleClick(tab, event) {
				this.page = 1
				if (tab._props.label == '师傅收益排行榜') {
					this.type = 1
					this.homeSelect()
				}
				if (tab._props.label == '代理排行榜') {
					this.type = 2
					this.homeSelect()
				}
				if (tab._props.label == '商家收益排行榜') {
					this.type = 3
					this.homeSelect()
				}
			},
			// 信息数据
			homeSelect() {

				if (this.type == 1) {
					this.$http({
						url: this.$http.adornUrl('orders/getStaffInfo'),
						method: 'get',
						params: this.$http.adornParams({
							'page': this.page,
							'limit': this.limit,
							// 'type': this.type,
							// 'time': this.info.stockDate,
							// 'flag': this.flag,
						})
					}).then(({
						data
					}) => {
						this.tableDataLoading = false
						let returnData = data.data
						this.homeData = data.data
					})
				}
				if (this.type == 2) {
					this.$http({
						url: this.$http.adornUrl('orders/getAgentProfit'),
						method: 'get',
						params: this.$http.adornParams({
							'page': this.page,
							'limit': this.limit,
							// 'type': this.type,
							// 'time': this.info.stockDate,
							// 'flag': this.flag,
						})
					}).then(({
						data
					}) => {
						this.tableDataLoading = false
						let returnData = data.data
						this.homeData = data.data
					})
				}
				if (this.type == 3) {
					this.$http({
						url: this.$http.adornUrl('orders/getShopInfo'),
						method: 'get',
						params: this.$http.adornParams({
							'page': this.page,
							'limit': this.limit,
							// 'type': this.type,
							// 'time': this.info.stockDate,
							// 'flag': this.flag,
						})
					}).then(({
						data
					}) => {
						this.tableDataLoading = false
						let returnData = data.data
						this.homeData = data.data
					})
				}


			},

			// 详情跳转
			updatesvideo(row) {
				if (row.userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: row.userId
						}
					})
				} else {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '未绑定用户',
						type: 'warning'
					})
					return
				}

			},
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.homeSelect()
			},
			// 重置
			cleans() {
				this.address = ''
				this.flag = ''
				this.info.stockDate = this.getNowTime()
				this.homeSelect()
			},
			// 订单分析选择日期
			animeOrder() {
				console.log('info', this.info)
				this.homeSelect()
				// this.colonel()
			},
			// 订单分析年月日
			orderfenxi(value) {
				this.page = 1
				let vanumber = value
				this.flag = value
				this.homeSelect()

			},
		},
		mounted() {
			this.homeSelect()
		}
	}
</script>

<style scoped>
.top-page {
	min-height: 0;
}

.top-page__hero {
	margin-bottom: 12px;
}

.top-page__filter {
	margin-bottom: 12px;
}

.top-page__filter-body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.top-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.top-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.top-page__tabs {
	margin-bottom: 0;
}

.top-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.top-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: #e8eaed;
}

.top-page__tabs >>> .el-tabs__item {
	height: 40px;
	line-height: 40px;
	font-size: 13px;
	color: #606266;
}

.top-page__tabs >>> .el-tabs__item.is-active {
	color: #02c87d;
}

.top-page__tabs >>> .el-tabs__active-bar {
	background-color: #02c87d;
}

.top-page__tabs >>> .el-tabs__content {
	padding-top: 12px;
}

.top-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.top-page__table-inner {
	width: 100%;
}

.top-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.top-page__table >>> .el-table td,
.top-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.top-page__table >>> .el-table::before {
	display: none;
}

.top-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.top-page__link {
	color: #02c87d;
	cursor: pointer;
}

.top-page__avatar {
	border-radius: 50%;
	vertical-align: middle;
}

.top-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.top-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
