<template>
	<div class="cyl-page">
		<div class="nf-page-hero cyl-page__hero">
			<span class="nf-page-hero__badge">营销管理</span>
			<h2 class="nf-page-hero__title">优惠券领取列表</h2>
			<p class="nf-page-hero__desc">查看用户领取的优惠券记录，支持按状态、手机号、用户名与优惠券名称筛选</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card cyl-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-card__body cyl-page__filter-body">
				<div class="cyl-page__filter-fields">
					<div class="cyl-page__filter-item">
						<span class="cyl-page__filter-label">状态：</span>
						<el-select v-model="state" class="cyl-page__filter-select" @change="animeDat(state)">
							<el-option v-for="item in typeList" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="cyl-page__filter-item">
						<span class="cyl-page__filter-label">手机号：</span>
						<el-input
							class="cyl-page__filter-input"
							@keydown.enter.native="animeDat"
							clearable
							placeholder="请输入手机号"
							v-model="phone">
						</el-input>
					</div>
					<div class="cyl-page__filter-item">
						<span class="cyl-page__filter-label">用户名：</span>
						<el-input
							class="cyl-page__filter-input"
							@keydown.enter.native="animeDat"
							clearable
							placeholder="请输入用户名"
							v-model="userName">
						</el-input>
					</div>
					<div class="cyl-page__filter-item">
						<span class="cyl-page__filter-label">优惠券名称：</span>
						<el-input
							class="cyl-page__filter-input"
							@keydown.enter.native="animeDat"
							clearable
							placeholder="请输入优惠券名称"
							v-model="couponName">
						</el-input>
					</div>
					<div class="cyl-page__filter-actions">
						<el-button size="mini" type="primary" icon="document" @click="animeDat">查询</el-button>
						<el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
					</div>
				</div>
				<span class="cyl-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ tableData.total || 0 }} 条领取记录
				</span>
			</div>
		</div>

		<el-tabs v-model="activeName" @tab-click="handleClick" class="cyl-page__tabs">
			<el-tab-pane label="优惠券列表" name="seventh">
				<div class="nf-table-card cyl-page__table">
					<el-table v-loading="tableDataLoading" :data="tableData.records" class="cyl-page__table-inner">
						<el-table-column fixed prop="id" label="编号" width="80">
						</el-table-column>
						<el-table-column fixed prop="nickName" label="昵称" width="150">
							<template slot-scope="scope">
								<span class="cyl-page__link" @click="updataDetails(scope.row)">{{
									scope.row.userName ? scope.row.userName : '未绑定' }}</span>
							</template>
						</el-table-column>
						<el-table-column label="图像">
							<template slot-scope="scope">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40" height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="手机号">
						</el-table-column>
						<el-table-column prop="couponName" label="优惠券名称">
						</el-table-column>
						<el-table-column prop="couponPicture" label="图片">
							<template slot-scope="scope">
								<img :src="scope.row.couponPicture" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="money" label="优惠券金额">
						</el-table-column>
						<el-table-column prop="minMoney" label="最低消费">
						</el-table-column>
						<el-table-column prop="createTime" label="领取时间">
						</el-table-column>
						<el-table-column prop="expirationTime" label="过期时间">
						</el-table-column>
						<el-table-column prop="expirationTime" label="状态" align="center">
							<template slot-scope="scope">
								<span class="cyl-page__status cyl-page__status--pending" v-if="scope.row.status==0">待使用</span>
								<span class="cyl-page__status cyl-page__status--used" v-else-if="scope.row.status==1">已使用</span>
								<span class="cyl-page__status" v-else-if="scope.row.status==2">已失效</span>
								<span class="cyl-page__status" v-else-if="scope.row.status==3">已作废</span>
								<el-button v-if="scope.row.status==0" class="cyl-page__void-btn" plain size="mini" type="primary"
									icon="document" @click="zuofeiBtn(scope.row)">作废</el-button>
							</template>
						</el-table-column>
					</el-table>
					<div class="cyl-page__pagination">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30,50,100]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next" :total="tableData.total">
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
				limit: 10,
				page: 1,
				state: '',
				url: '',
				title: '',
				type: '',
				id: '',
				types: [{
						value: 'word',
						label: '文字'
					},
					{
						value: 'url',
						label: '链接'
					}
				],
				phone: '',
				content: '',
				activeName: 'seventh',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible: false,
				tableData: [],
				typeList: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待使用'
					},
					{
						value: 1,
						label: '已使用'
					},
					{
						value: 2,
						label: '已失效'
					},
					{
						value: 3,
						label: '已作废'
					},
				],
				phone: '',
				couponName:'',
				userName:'',
			}
		},
		methods: {
			// 详情跳转
			updataDetails(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				});
			},
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleClick(tab, event) {

				if (tab._props.label == '优惠券列表') {
					this.page = 1
					this.limit = 10
					this.state = 8
					this.dataSelect()
				}
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/couponUser/getMyCouponList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': '',
						'status': this.state,
						'phone': this.phone,
						'couponName':this.couponName,
						'userName':this.userName
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			animeDat() {
				this.page = 1
				this.dataSelect()
			},
			cleans() {
				this.page = 1
				this.phone = ''
				this.state = ''
				this.couponName = ''
				this.userName = ''
				this.dataSelect()
			},
			//作废优惠券
			zuofeiBtn(row) {
				this.$confirm(`确定作废该优惠券?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/couponUser/voidCoupon'),
						method: 'post',
						params: this.$http.adornParams({
							'id': row.id
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}
			
					})
				}).catch(() => {})
			},
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.cyl-page {
	min-height: 0;
}

.cyl-page__hero {
	margin-bottom: 12px;
}

.cyl-page__filter {
	margin-bottom: 12px;
}

.cyl-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.cyl-page__filter-fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.cyl-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.cyl-page__filter-label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
}

.cyl-page__filter-select {
	width: 150px;
}

.cyl-page__filter-input {
	width: 200px;
}

.cyl-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.cyl-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.cyl-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.cyl-page__tabs {
	margin-bottom: 0;
}

.cyl-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.cyl-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: #e8eaed;
}

.cyl-page__tabs >>> .el-tabs__item {
	height: 40px;
	line-height: 40px;
	font-size: 13px;
	color: #606266;
}

.cyl-page__tabs >>> .el-tabs__item.is-active {
	color: #02c87d;
}

.cyl-page__tabs >>> .el-tabs__active-bar {
	background-color: #02c87d;
}

.cyl-page__tabs >>> .el-tabs__content {
	padding-top: 12px;
}

.cyl-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.cyl-page__table-inner {
	width: 100%;
}

.cyl-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.cyl-page__table >>> .el-table td,
.cyl-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.cyl-page__table >>> .el-table::before {
	display: none;
}

.cyl-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.cyl-page__link {
	color: #02c87d;
	cursor: pointer;
}

.cyl-page__status--pending {
	color: #02c87d;
}

.cyl-page__status--used {
	color: #f56c6c;
}

.cyl-page__void-btn {
	margin-left: 8px;
}

.cyl-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.cyl-page__filter-fields {
		flex-direction: column;
		align-items: flex-start;
	}

	.cyl-page__filter-select,
	.cyl-page__filter-input {
		width: 100%;
		min-width: 0;
	}

	.cyl-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
