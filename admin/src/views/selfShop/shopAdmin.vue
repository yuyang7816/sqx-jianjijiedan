<template>
	<div class="sa-page">
		<div class="nf-page-hero sa-page__hero">
			<span class="nf-page-hero__badge">自营商城</span>
			<h2 class="nf-page-hero__title">商品管理</h2>
			<p class="nf-page-hero__desc">管理自营商城商品信息，支持标题、类型与状态筛选，以及发布、修改与删除操作</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card sa-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>筛选条件</span>
			</div>
			<div class="nf-filter-card__body sa-page__filter-body">
				<div class="sa-page__filter-fields">
					<div class="sa-page__filter-item">
						<span class="sa-page__filter-label">商品标题</span>
						<el-input class="sa-page__filter-input" @keydown.enter.native="select" clearable placeholder="请输入商品标题"
							v-model="title">
						</el-input>
					</div>
					<div class="sa-page__filter-item">
						<span class="sa-page__filter-label">商品类型</span>
						<el-cascader class="sa-page__filter-cascader" v-model="value" :options="classDatas" :show-all-levels="false"
							:change-on-select="true" :props="{ expandTrigger: 'hover' }" @change="handleChange">
						</el-cascader>
					</div>
					<div class="sa-page__filter-item">
						<span class="sa-page__filter-label">商品状态</span>
						<el-select v-model="status" placeholder="请选择商品状态" class="sa-page__filter-select" @change="select(status)">
							<el-option v-for="item in statusmain" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="sa-page__filter-actions">
						<el-button size="mini" type="primary" icon="document" @click="select">查询</el-button>
						<el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
						<el-button :disabled="!isAuth('shopAdmin:add')" size="mini" type="primary" icon="document"
							@click="addShop">发布商品</el-button>
					</div>
				</div>
				<span class="sa-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ totalnum || 0 }} 条商品记录
				</span>
			</div>
		</div>

		<div class="nf-table-card sa-page__table">
			<el-table v-loading="tableDataLoading" :data="tableData.content" class="sa-page__table-inner">
				<el-table-column fixed prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column fixed prop="coverImg" label="商品图片">
					<template slot-scope="scope">
						<img :src="scope.row.coverImg" alt="" width="60" height="60">
					</template>
				</el-table-column>
				<el-table-column prop="type" label="商品类型">
					<template slot-scope="scope">
						<span v-if="scope.row.type == null">暂无分类</span>
						<span v-else>{{scope.row.type.name}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="商品标题" width="200">
				</el-table-column>
				<el-table-column prop="originalPrice" label="商品原价">
					<template slot-scope="scope">
						<span class="sa-page__price">{{scope.row.originalPrice | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="price" label="商品价格">
					<template slot-scope="scope">
						<span class="sa-page__price">{{scope.row.price | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="commissionPrice" label="佣金">
					<template slot-scope="scope">
						<span class="sa-page__price">{{scope.row.commissionPrice | numFilter}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="sales" label="商品销量">
				</el-table-column>
				<el-table-column prop="buyReason" label="必买理由" width="200">
				</el-table-column>
				<el-table-column label="精选好物" width="120">
					<template slot-scope="scope">
						<span v-if="scope.row.isSelect == 0">否</span>
						<span v-if="scope.row.isSelect == 1">是</span>
					</template>
				</el-table-column>
				<el-table-column label="首页商品" width="120">
					<template slot-scope="scope">
						<span v-if="scope.row.homeGoods== 0">否</span>
						<span v-if="scope.row.homeGoods == 1">是</span>
					</template>
				</el-table-column>
				<el-table-column label="每日推荐" width="120">
					<template slot-scope="scope">
						<span v-if="scope.row.isRecommend== 0">否</span>
						<span v-if="scope.row.isRecommend == 1">是</span>
					</template>
				</el-table-column>
				<el-table-column label="是否需要发货" width="150">
					<template slot-scope="scope">
						<span v-if="scope.row.isExpress == 2">虚拟商品无需发货</span>
						<span v-if="scope.row.isExpress == 1">普通商品需要发货</span>
						<span v-if="scope.row.isExpress == 3">门店核销无需发货</span>
					</template>
				</el-table-column>
				<el-table-column prop="status" label="商品状态">
					<template slot-scope="scope">
						<span class="sa-page__status" v-if="scope.row.status === 1 ">上架</span>
						<span class="sa-page__status" v-if="scope.row.status === 2 ">下架</span>
					</template>
				</el-table-column>
				<el-table-column prop="createAt" label="创建时间" width="160">
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="240">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="discuss(scope.$index, scope.row)">评价
						</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('shopAdmin:update')"
							@click="shopUpdates(scope.$index, scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('shopAdmin:delete')"
							@click="shopdeletes(scope.row)">
							删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="sa-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="totalnum">
				</el-pagination>
			</div>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				pagelist: [],
				id: '',
				img: '',
				title: '',
				type: '',
				typeId: '',
				readonly: true,
				merchants: '',
				price: '',
				memberPrice: '',
				originalPrice: '',
				sales: '',
				status: 0,
				status2: '',
				descrition: '',
				totalnum: 0,
				imgUrl: '',
				linkUrl: '',
				value: [],
				classDatas: [],
				form1: {
					id: '',
					title: '',
					img: '',
					typeId: '',
					merchants: '',
					price: '',
					memberPrice: '',
					status: '',
					sales: '',
					descrition: '',
					originalPrice: '',
					createAt: ''
				},
				statusmain: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '下架'
					}
				],
				statusmain2: [{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '下架'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				typeDatas: [],
				advertData: [],
				tableData: {},
			}
		},
		filters: {
			numFilter(value) {
				let realVal = ''
				if (!isNaN(value) && value !== '') {
					// 截取当前数据到小数点后三位
					let tempVal = parseFloat(value).toFixed(3)
					realVal = tempVal.substring(0, tempVal.length - 1)
				} else {
					realVal = '--'
				}
				return realVal
			}
		},
		computed: {

		},
		methods: {
			// 商品评价跳转
			discuss(index, rows) {
				this.$router.push({
					path: '/discuss',
					query: {
						goodsId: rows.id
					}
				});
			},
			handleChange(value) {
				this.value.forEach(element => {
					this.typeId = element;
				});
			},

			handleAvatarSuccess(file) {
				this.img = file.data;
			},
			handleAvatarSuccess2(file) {
				this.form1.img = file.data;
			},
			handleSizeChange(val) {
				this.size = val;
				this.shopSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.shopSelect()
			},
			//搜索
			select() {
				this.shopSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.status = 0
				this.typeId = ''
				this.value = []
				this.shopSelect()
			},
			//发布商品
			addShop() {
				this.$router.push({
					path: '/shopPublish'
				})
			},
			// 修改商品
			shopUpdates(index, rows) {
				this.$router.push({
					path: '/shopAmend',
					query: {
						id: rows.id
					}
				});
			},
			// 删除商品
			shopdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('goods/delete'),
						method: 'get',
						params: this.$http.adornParams({
							'id': row.id
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.shopSelect()
							}
						})
					})
				}).catch(() => {})
			},
			// 获取商品数据
			shopSelect() {

				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('goods/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'size': this.size,
						'title': this.title,
						'type': this.typeId,
						'status': this.status
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
					this.totalnum = returnData.totalElements
				})
			},
			// 商品分类
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('goodsType/result'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.classDatas = returnData
				})
			}
		},
		mounted() {
			this.shopSelect()
			this.dataSelect()
		}
	};
</script>

<style scoped>
.sa-page {
	min-height: 0;
}

.sa-page__hero {
	margin-bottom: 12px;
}

.sa-page__filter {
	margin-bottom: 12px;
}

.sa-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.sa-page__filter-fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.sa-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.sa-page__filter-label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
}

.sa-page__filter-input {
	width: 150px;
}

.sa-page__filter-cascader {
	width: 150px;
}

.sa-page__filter-select {
	width: 150px;
}

.sa-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	flex-wrap: wrap;
}

.sa-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.sa-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.sa-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.sa-page__table-inner {
	width: 100%;
}

.sa-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.sa-page__table >>> .el-table td,
.sa-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.sa-page__table >>> .el-table::before {
	display: none;
}

.sa-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.sa-page__price {
	color: #f56c6c;
}

.sa-page__status {
	color: #02c87d;
	cursor: pointer;
}

.sa-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.sa-page__filter-fields {
		flex-direction: column;
		align-items: flex-start;
	}

	.sa-page__filter-input,
	.sa-page__filter-cascader,
	.sa-page__filter-select {
		width: 100%;
		min-width: 0;
	}

	.sa-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
