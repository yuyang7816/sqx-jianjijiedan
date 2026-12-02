<template>
	<div class="chat-record-page">
		<div class="nf-page-hero chat-record-page__hero">
			<span class="nf-page-hero__badge">用户沟通</span>
			<h2 class="nf-page-hero__title">聊天记录</h2>
			<p class="nf-page-hero__desc">查看用户会话列表，按昵称筛选并管理聊天内容与删除会话</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card chat-record-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-card__body chat-record-page__filter-body">
				<div class="chat-record-page__filter-fields">
					<div class="chat-record-page__filter-item">
						<span class="chat-record-page__filter-label">用户昵称：</span>
						<el-input
							class="chat-record-page__filter-input"
							@keydown.enter.native="select"
							clearable
							placeholder="请输入用户昵称"
							v-model="nickName">
						</el-input>
					</div>
					<div class="chat-record-page__filter-actions">
						<el-button size="mini" type="primary" icon="document" @click="select">查询</el-button>
						<el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
					</div>
				</div>
				<span class="chat-record-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ tableData.totalCount || 0 }} 条会话记录
				</span>
			</div>
		</div>

		<div class="nf-table-card chat-record-page__table">
			<el-table
				v-loading="tableDataLoading"
				:data="tableData.list"
				class="chat-record-page__table-inner">
				<el-table-column fixed prop="chatConversationId" label="id" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户昵称" width="150">
					<template slot-scope="scope">
						<div class="chat-record-page__link" @click="updates(scope.row.userId)">
							{{scope.row.userName ? scope.row.userName : '未绑定'}}</div>
						<div class="chat-record-page__link" @click="updates(scope.row.byUserId)">
							{{scope.row.byUserName ? scope.row.byUserName : '未绑定'}}</div>
					</template>
				</el-table-column>
				<el-table-column prop="picture" label="用户头像" width="80">
					<template slot-scope="scope">
						<div v-if="scope.row.avatar == null || scope.row.avatar == ''">
							暂无图片
						</div>
						<div v-else>
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.avatar" alt="" slot="reference">
								<img style="width: 200px; height: 200px" :src="scope.row.avatar" alt="">
							</el-popover>
						</div>
						<div v-if="scope.row.byAvatar == null || scope.row.byAvatar == ''">
							暂无图片
						</div>
						<div v-else style="margin-top: 5px;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.byAvatar" alt="" slot="reference">
								<img style="width: 200px; height: 200px" :src="scope.row.byAvatar" alt="">
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="content" label="最新聊天内容">
					<template slot-scope="scope">
						<div v-if="scope.row.messageType==1">{{scope.row.content}}</div>
						<div v-if="scope.row.messageType==2">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.content" alt="" slot="reference">
								<img style="width: 200px; height: 200px" :src="scope.row.content" alt="">
							</el-popover>
						</div>
						<div v-if="scope.row.messageType==3">
							<audio :src="scope.row.content" type="audio/wav" controls="controls"></audio>
						</div>
						<div v-if="scope.row.messageType==4">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px"
									:src="'https://taskshop.xianmxkj.com/emoji/'+scope.row.content" alt="" slot="reference">
								<img style="width: 200px; height: 200px"
									:src="'https://taskshop.xianmxkj.com/emoji/'+scope.row.content" alt="">
							</el-popover>
						</div>
						<div v-if="scope.row.messageType==5">
							<span><i class="el-icon-location chat-record-page__icon-link"></i>{{scope.row.content.address}}
							</span>
						</div>
						<div v-if="scope.row.messageType==6">
							<span>订单咨询：{{scope.row.content.ordersNo}}
								<span @click="orderBtn(scope.row.content.ordersNo)" class="chat-record-page__link">查看</span>
							</span>
							<div style="margin-top: 5px;">
								<div style="float: left;margin: 5px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.content.homepageImg" alt=""
											slot="reference">
										<img style="width: 200px; height: 200px" :src="scope.row.content.homepageImg"
											alt="">
									</el-popover>
								</div>
								<div style="margin-left: 60px;">
									<div style="color: #000;font-weight: 600;">{{scope.row.content.myLevel}}</div>
									<div style="font-size: 12px;line-height: 12px;">
										<span v-for="(item,index) in scope.row.content.gameName" :key="index">{{item}}
										</span>
									</div>
									<div style="color: red;">¥{{scope.row.content.payMoney}}</div>
								</div>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="updateTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column fixed='right' label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="complainDetails(scope.row)" style="margin: 5px;">聊天内容
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('chatRecord:delete')" style="margin: 5px;"
							@click="deleteuserHh(scope.row)">删除</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="chat-record-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</div>

		<!-- 聊天内容 -->
		<el-dialog title="聊天内容" :visible.sync="dialogFormVisible" center width="80%">
			<div style="margin:2% 0;display: inline-block;">
				<span>内容:</span>
				<el-input style="width: 150px;" @keydown.enter.native="select1" clearable placeholder="请输入聊天内容"
					v-model="content">
				</el-input>
			</div>
			<div style="display: inline-block;">
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="select1">查询
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="primary" icon="document" @click="cleans1">重置
				</el-button>
			</div>
			<el-table v-loading="tableDataLoading" :data="userData.list">
				<el-table-column prop="chatContentId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户昵称" width="120">
					<template slot-scope="scope">
						<div class="chat-record-page__link" @click="updates(scope.row.userId)">
							{{scope.row.userName ? scope.row.userName : '未绑定'}}</div>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="用户头像" width="80">
					<template slot-scope="scope">
						<div v-if="scope.row.avatar == null || scope.row.avatar == ''">
							暂无图片
						</div>
						<div v-else>
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.avatar" alt="" slot="reference">
								<img style="width: 200px; height: 200px" :src="scope.row.avatar" alt="">
							</el-popover>
						</div>
					</template>

				</el-table-column>
				<el-table-column prop="content" label="信息内容">
					<template slot-scope="scope">
						<div v-if="scope.row.messageType==1">{{scope.row.content}}</div>
						<div v-if="scope.row.messageType==2">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.content" alt="" slot="reference">
								<img style="width: 200px; height: 200px" :src="scope.row.content" alt="">
							</el-popover>
						</div>
						<div v-if="scope.row.messageType==3">
							<audio :src="scope.row.content" type="audio/wav" controls="controls"></audio>
						</div>

						<div v-if="scope.row.messageType==4">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px"
									:src="'https://taskshop.xianmxkj.com/emoji/'+scope.row.content" alt=""
									slot="reference">
								<img style="width: 200px; height: 200px"
									:src="'https://taskshop.xianmxkj.com/emoji/'+scope.row.content" alt="">
							</el-popover>
						</div>
						<div v-if="scope.row.messageType==5">
							<span><i class="el-icon-location chat-record-page__icon-link"></i>{{scope.row.content.address}}
							</span>
						</div>
						<div v-if="scope.row.messageType==6">
							<span>订单咨询：{{scope.row.content.ordersNo}}
								<span @click="orderBtn(scope.row.content.ordersNo)" class="chat-record-page__link">查看</span>
							</span>
							<div style="margin-top: 5px;">
								<div style="float: left;margin: 5px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.content.homepageImg"
											alt="" slot="reference">
										<img style="width: 200px; height: 200px" :src="scope.row.content.homepageImg"
											alt="">
									</el-popover>
								</div>
								<div style="margin-left: 60px;">
									<div style="color: #000;font-weight: 600;">{{scope.row.content.myLevel}}</div>
									<div style="font-size: 12px;line-height: 12px;">
										<span v-for="(item,index) in scope.row.content.gameName" :key="index">{{item}}
										</span>
									</div>
									<div style="color: red;">¥{{scope.row.content.payMoney}}</div>
								</div>


							</div>
						</div>

					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="150">
				</el-table-column>
				<el-table-column prop="createTime" label="操作" width="100" fixed="right">
					<template slot-scope="scope">
						<el-button size="mini" type="danger" :disabled="!isAuth('chatRecord:delete')"
							@click="deleteuser(scope.row)">删除</el-button>
					</template>
				</el-table-column>

			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
					:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="userData.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 处理服务 -->
		<el-dialog title="处理服务" :visible.sync="dialogFormVisible1" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">服务状态：</span>
				<el-radio-group v-model="state">
					<el-radio :label="2">下架</el-radio>
					<el-radio :label="3">不下架</el-radio>
				</el-radio-group>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="complainTo()">确 定</el-button>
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
				userId: '',
				content: '',
				nickName: '',
				form: {
					id: '',
					content: '',
					picture: '',
					state: ''
				},
				state: '',
				imgs: [],
				formLabelWidth: '200px',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				dialogFormVisible1: false,
				tableData: {},
				userData: {},
				chatConversationId: '',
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
			handleSizeChange1(val) {
				this.limit = val;
				this.neirongSelect(this.chatConversationId)
			},
			handleCurrentChange1(val) {
				this.page = val;
				this.neirongSelect(this.chatConversationId)
			},
			// 用户详情跳转
			updates(userid) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userid
					}
				})
			},
			//删除服务投诉
			deleteuserHh(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('chat/deleteChatConversation'),
						method: 'post',
						params: this.$http.adornParams({
							'chatConversationId':row.chatConversationId
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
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
			// 查询
			select() {
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.content = ''
				this.dataSelect()
			},
			// 聊天内容
			complainDetails(row) {
				this.chatConversationId = row.chatConversationId
				this.neirongSelect(this.chatConversationId)
				this.dialogFormVisible = true
			},
			select1() {
				this.page = 1
				this.neirongSelect(this.chatConversationId)
			},
			// 重置
			cleans1() {
				this.content = ''
				this.page = 1
				this.neirongSelect(this.chatConversationId)
			},
			// 处理
			amendNoticeTo() {
				this.dialogFormVisible1 = true
			},
			// 处理投诉
			complainTo() {
				this.$http({
					url: this.$http.adornUrl(`/helpComplaint/solveHelpComplaint/${this.form.id}/${this.state}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible = false
								this.dialogFormVisible1 = false
								this.dataSelect()
							}
						})
					}
				})
			},
			// 获取聊天会话列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('chat/selectChatConversationPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						// 'userId': this.userId
						'nickName': this.nickName
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.data.list.length > 0) {
						for (var i in data.data.list) {
							if (data.data.list[i].messageType == 5 || data.data.list[i].messageType == 6) {
								data.data.list[i].content = JSON.parse(data.data.list[i].content)
								console.log('data.data.list[i].content', data.data.list[i].content)
							}
						}
					}
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 获取聊天内容列表
			neirongSelect(chatConversationId) {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('chat/selectChatContent'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'chatConversationId': this.chatConversationId,
						'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.data.list.length > 0) {
						for (var i in data.data.list) {
							if (data.data.list[i].messageType == 5 || data.data.list[i].messageType == 6) {
								data.data.list[i].content = JSON.parse(data.data.list[i].content)
							}
						}
					}
					let returnData = data.data;
					this.userData = returnData
				})
			},
			//删除聊天
			deleteuser(row) {
				// let delid = row.userId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('chat/deleteChatContentById?chatContentId=' + row
							.chatContentId),
						method: 'post',
						params: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.neirongSelect(this.chatConversationId)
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
				})
			},
			orderBtn(ordersNo) {
				this.dialogFormVisible = false
				this.$router.push({
					path: '/orderCenter',
					query: {
						ordersNo: ordersNo
					}
				})
			},
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.chat-record-page {
	min-height: 0;
}

.chat-record-page__hero {
	margin-bottom: 12px;
}

.chat-record-page__filter {
	margin-bottom: 12px;
}

.chat-record-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.chat-record-page__filter-fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.chat-record-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.chat-record-page__filter-label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
}

.chat-record-page__filter-input {
	width: 200px;
}

.chat-record-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.chat-record-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.chat-record-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.chat-record-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.chat-record-page__table-inner {
	width: 100%;
}

.chat-record-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.chat-record-page__table >>> .el-table td,
.chat-record-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.chat-record-page__table >>> .el-table::before {
	display: none;
}

.chat-record-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.chat-record-page__link {
	color: #02c87d;
	cursor: pointer;
}

.chat-record-page__icon-link {
	width: 30px;
	cursor: pointer;
	color: #02c87d;
}

.chat-record-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.chat-record-page__filter-fields {
		flex-direction: column;
		align-items: flex-start;
	}

	.chat-record-page__filter-input {
		width: 100%;
		min-width: 0;
	}

	.chat-record-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
