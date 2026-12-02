<template>
	<div class="mp-page">
		<div class="nf-page-hero mp-page__hero">
			<span class="nf-page-hero__badge">师傅管理</span>
			<h2 class="nf-page-hero__title">师傅位置记录</h2>
			<p class="nf-page-hero__desc">查看师傅位置上报记录，支持按师傅姓名与电话筛选查询</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card mp-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-card__body mp-page__filter-body">
				<div class="mp-page__filter-fields">
					<div class="mp-page__filter-item">
						<span class="mp-page__filter-label">师傅姓名：</span>
						<el-input
							class="mp-page__filter-input"
							@keydown.enter.native="select"
							clearable
							placeholder="请输入师傅姓名"
							v-model="artificerName">
						</el-input>
					</div>
					<div class="mp-page__filter-item">
						<span class="mp-page__filter-label">电话：</span>
						<el-input
							class="mp-page__filter-input"
							@keydown.enter.native="select"
							clearable
							placeholder="请输入电话"
							v-model="phone">
						</el-input>
					</div>
					<div class="mp-page__filter-actions">
						<el-button size="mini" type="primary" icon="document" @click="select">查询</el-button>
						<el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
					</div>
				</div>
				<span class="mp-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ tableData.totalCount || 0 }} 条位置记录
				</span>
			</div>
		</div>

		<el-tabs v-model="activeName" @tab-click="handleClick" class="mp-page__tabs">
			<el-tab-pane label="位置列表" name="first">
				<div class="nf-table-card mp-page__table">
					<el-table v-loading="tableDataLoading" :data="tableData.list" class="mp-page__table-inner">
						<el-table-column fixed prop="id" label="编号" width="80">
							<template slot-scope="scope">
								<span>
									{{scope.$index+1}}
								</span>
							</template>
						</el-table-column>
						<el-table-column prop="masterName" label="师傅姓名" width="100">
							<template slot-scope="scope">
								<span class="mp-page__link" @click="updates(scope.row.userId)">
									{{ scope.row.masterName?scope.row.masterName:'未绑定'}}
								</span>
							</template>
						</el-table-column>

						<el-table-column prop="avatar" label="头像">
							<template slot-scope="scope">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="电话" width="160">
						</el-table-column>
						<el-table-column prop="address" label="地址" width="200"></el-table-column>
						<el-table-column prop="longitude" label="经度" width="160">
						</el-table-column>
						<el-table-column prop="latitude" label="纬度" width="160">
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					</el-table>
					<div class="mp-page__pagination">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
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
				page: 1,
				limit: 10,
				classify: 1,
				indentNumber: '',
				imageUrl: '',
				url: '',
				complaintState: '',
				activeName: 'first',
				tableDataLoading: true,
				dialogFormVisible: false,
				dialogFormVisible2: false,
				tableData: [],
				checkBoxData: [], //多选框选择的值
				statesnum: [{
						label: '全部',
						value: ''
					},
					{
						label: '可申诉',
						value: 1
					},
					{
						label: '申诉中',
						value: 2
					},
					{
						label: '申诉未通过',
						value: 3
					},
					{
						label: '申诉通过',
						value: 4
					},
					{
						label: '待审核',
						value: 5
					},
					{
						label: '投诉未通过',
						value: 6
					},
				],
				content: '',
				status: 1,
				helpTakeId: '',
				indentNumbers: '',
				complaintId: '',
				message: '',
				title: '',
				type: 3,
				form: {
					id: '',
					illegal: '',
					forfeitMoney: '',
				},
				formLabelWidth: '200px',
				dialogFormVisible1: false,
				guangaoData: {},
				illegal: '',
				illegalId: '',
				forfeitMoney: '',
				illegalList: [],
				phone: '',
				artificerName: '',

			}
		},
		methods: {
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			// tabs切换
			handleClick(tab, event) {
				if (tab._props.label == '位置列表') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}

			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},

			// 查询资源列表
			select() {
				this.page = 1
				this.limit = 10

				this.dataSelect()
			},
			// 重置资源列表
			cleans() {
				this.phone = ''
				this.artificerName = ''
				this.illegalId = ''
				this.page = 1
				this.dataSelect()
			},
			// select选择事件
			animeDat(state) {
				this.page = 1
				this.complaintState = state
				console.log(state)
				this.dataSelect()
			},
			animeDat1(state) {
				this.page = 1
				this.illegalId = state
				this.dataSelect()
			},


			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('message/selectMasterLocation'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'masterName': this.artificerName,
						'phone': this.phone,
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data
						this.tableData = returnData
					}
				})
			},
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			// 处理
			classdelete(row) {
				this.$confirm(`确定处理该投诉?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('message/auditMessage'),
						method: 'post',
						params: this.$http.adornParams({
							'ids': row.id,
							'status': 1,
							'auditContent': '',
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
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}

					})
				}).catch(() => {})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.mp-page {
	min-height: 0;
}

.mp-page__hero {
	margin-bottom: 12px;
}

.mp-page__filter {
	margin-bottom: 12px;
}

.mp-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.mp-page__filter-fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.mp-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.mp-page__filter-label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
}

.mp-page__filter-input {
	width: 200px;
}

.mp-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.mp-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.mp-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.mp-page__tabs {
	margin-bottom: 0;
}

.mp-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.mp-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: #e8eaed;
}

.mp-page__tabs >>> .el-tabs__item {
	height: 40px;
	line-height: 40px;
	font-size: 13px;
	color: #606266;
}

.mp-page__tabs >>> .el-tabs__item.is-active {
	color: #02c87d;
}

.mp-page__tabs >>> .el-tabs__active-bar {
	background-color: #02c87d;
}

.mp-page__tabs >>> .el-tabs__content {
	padding-top: 12px;
}

.mp-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.mp-page__table-inner {
	width: 100%;
}

.mp-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.mp-page__table >>> .el-table td,
.mp-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.mp-page__table >>> .el-table::before {
	display: none;
}

.mp-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.mp-page__link {
	color: #02c87d;
	cursor: pointer;
}

.mp-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.mp-page__filter-fields {
		flex-direction: column;
		align-items: flex-start;
	}

	.mp-page__filter-input {
		width: 100%;
		min-width: 0;
	}

	.mp-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
