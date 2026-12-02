<template>
	<div class="int-page">
		<div class="nf-page-hero int-page__hero">
			<span class="nf-page-hero__badge">积分管理</span>
			<h2 class="nf-page-hero__title">积分推送</h2>
			<p class="nf-page-hero__desc">管理积分推送活动，支持按活动名称筛选及添加、修改、删除与批量删除</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card int-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-card__body int-page__filter-body">
				<div class="int-page__filter-fields">
					<div class="int-page__filter-item">
						<span class="int-page__filter-label">活动名称：</span>
						<el-input
							class="int-page__filter-input"
							@keydown.enter.native="select"
							clearable
							placeholder="请输入推送活动名称"
							v-model="integralName">
						</el-input>
					</div>
					<div class="int-page__filter-actions">
						<el-button size="mini" type="primary" icon="document" @click="select">查询</el-button>
						<el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
					</div>
					<div class="int-page__filter-toolbar">
						<el-button
							:disabled="!isAuth('integral:add')"
							size="mini"
							type="primary"
							icon="document"
							@click="addNotice">添加推送活动</el-button>
						<el-button
							:disabled="!isAuth('integral:delete') || checkBoxData.length <= 0"
							size="mini"
							type="danger"
							icon="document"
							@click="choideletes()">批量删除</el-button>
					</div>
				</div>
				<span class="int-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ tableData.totalCount || 0 }} 条推送活动
				</span>
			</div>
		</div>

		<div class="nf-table-card int-page__table">
			<el-table
				v-loading="tableDataLoading"
				@selection-change="changeFun"
				:data="tableData.list"
				class="int-page__table-inner">
				<el-table-column type="selection">
				</el-table-column>
				<el-table-column prop="sendMoneyId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="integralName" label="活动名称" width="150">
				</el-table-column>
				<el-table-column prop="describes" label="活动描述" width="200">
				</el-table-column>
				<el-table-column prop="integralNum" label="活动积分">
				</el-table-column>
				<el-table-column prop="money" label="活动金额">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="250">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('integral:update')"
							@click="look(scope.row)">详情
						</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('integral:update')"
							@click="updates(scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('integral:delete')"
							@click="deleteuser(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="int-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 15, 20, 25]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</div>
		<!-- 添加弹框 -->
		<el-dialog title="添加推送活动" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动名称：</span>
				<el-input style="width:50%;" v-model="integralName" placeholder="请输入活动名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动积分：</span>
				<el-input style="width:50%;" v-model="integralNum" placeholder="请输入活动积分" type="number"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">活动金额：</span>
				<el-input style="width:50%;" v-model="money" placeholder="请输入活动金额" type="number"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -75px;">活动描述：</span>
				<el-input style="width:50%;" v-model="describes" type="textarea" :rows="4" placeholder="请输入活动描述">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 修改弹框 -->
		<el-dialog title="修改推送活动" :visible.sync="dialogFormVisible1" center>
			<el-form :model="form">
				<el-form-item label="活动名称：" :label-width="formLabelWidth">
					<el-input v-model="form.integralName" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="活动积分：" :label-width="formLabelWidth">
					<el-input v-model="form.integralNum" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="活动金额：" :label-width="formLabelWidth">
					<el-input v-model="form.money" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="活动描述：" :label-width="formLabelWidth">
					<el-input v-model="form.describes" style="width:65%;"></el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="amendNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				integralName: '',
				describes: '',
				integralNum: '',
				money: '',
				sendMoneyId: '',
				checkBoxData: [], //多选框选择的值
				form: {
					sendMoneyId: '',
					integralName: '',
					describes: '',
					integralNum: '',
					money: '',
					state: '',
					createTime: ''
				},
				formLabelWidth: '200px',
				dialogFormVisible: false,
				dialogFormVisible1: false,
				tableDataLoading: true,
				tableData: [],
			}
		},
		methods: {
			// 多选
			changeFun(val) {
				this.checkBoxData = val;
			},
			// 详情跳转
			look(row) {
				this.$router.push({
					path: '/integralDetail',
					query: {
						sendMoneyId: row.sendMoneyId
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
			// 查询
			select() {
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.integralName = ''
				this.dataSelect()
			},
			//添加推送活动弹框
			addNotice() {
				this.dialogFormVisible = true
			},
			// 添加推送活动
			addNoticeTo() {
				if (this.integralName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入推送活动名称',
						type: 'warning'
					});
					return
				}
				if (this.describes == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入活动描述',
						type: 'warning'
					});
					return
				}
				if (this.integralNum == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入积分',
						type: 'warning'
					});
					return
				}
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入金额',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('integral/insertSendMoney'),
					method: 'post',
					data: this.$http.adornData({
						'integralName': this.integralName,
						'describes': this.describes,
						'integralNum': this.integralNum,
						'money': this.money
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.integralName = ''
							this.describes = ''
							this.integralNum = ''
							this.money = ''
							this.dataSelect()
						}
					})
				})
			},
			// 修改推送活动
			updates(rows) {
				console.log(rows)
				this.dialogFormVisible1 = true
				this.form.sendMoneyId = rows.sendMoneyId
				this.form.integralName = rows.integralName
				this.form.describes = rows.describes
				this.form.integralNum = rows.integralNum
				this.form.money = rows.money
				this.form.createTime = rows.createTime
				this.form.state = rows.state
			},
			// 修改
			amendNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('integral/updateSendMoney'),
					method: 'post',
					data: this.$http.adornData({
						'sendMoneyId': this.form.sendMoneyId,
						'integralName': this.form.integralName,
						'describes': this.form.describes,
						'integralNum': this.form.integralNum,
						'money': this.form.money,
						'state': this.form.state,
						'createTime': this.form.createTime
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible1 = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
				})
			},
			// 批量删除服务
			choideletes(sendMoneyId) {
				var ids = sendMoneyId ? [sendMoneyId] : this.checkBoxData.map(item => {
					return item.sendMoneyId
				})
				this.$http({
					url: this.$http.adornUrl(`integral/deleteSendMoney?sendMoneyIds=${ids}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					this.$message({
						message: '批量删除成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
				})
			},
			// 删除
			deleteuser(row) {
				let delid = row.sendMoneyId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`integral/deleteSendMoney?sendMoneyIds=${delid}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				}).catch(() => {})

			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('integral/selectSendMoneyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'integralName': this.integralName,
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
.int-page {
	min-height: 0;
}

.int-page__hero {
	margin-bottom: 12px;
}

.int-page__filter {
	margin-bottom: 12px;
}

.int-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.int-page__filter-fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.int-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.int-page__filter-label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
}

.int-page__filter-input {
	width: 180px;
}

.int-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.int-page__filter-toolbar {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	margin-left: auto;
}

.int-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.int-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.int-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.int-page__table-inner {
	width: 100%;
}

.int-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.int-page__table >>> .el-table td,
.int-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.int-page__table >>> .el-table::before {
	display: none;
}

.int-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.int-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.int-page__filter-fields {
		flex-direction: column;
		align-items: flex-start;
	}

	.int-page__filter-toolbar {
		margin-left: 0;
	}

	.int-page__filter-input {
		width: 100%;
		min-width: 0;
	}

	.int-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
