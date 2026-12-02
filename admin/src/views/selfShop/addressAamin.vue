<template>
	<div class="aa-page">
		<div class="nf-page-hero aa-page__hero">
			<span class="nf-page-hero__badge">自营商城</span>
			<h2 class="nf-page-hero__title">地址管理</h2>
			<p class="nf-page-hero__desc">查看用户收货地址，含收货人、手机号与详细地址信息</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card aa-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>
				<span>列表筛选</span>
			</div>
			<div class="nf-filter-card__body aa-page__filter-body">
				<span class="aa-page__filter-tip">
					<i class="el-icon-location-outline"></i>
					共 {{ tableData.totalElements || 0 }} 条地址记录，使用下方分页浏览
				</span>
			</div>
		</div>

		<div class="nf-table-card aa-page__table">
			<el-table
				v-loading="tableDataLoading"
				:data="tableData.content"
				class="aa-page__table-inner">
				<el-table-column
					prop="id"
					label="编号"
					width="80">
				</el-table-column>
				<el-table-column
					prop="consignee"
					label="收货人">
				</el-table-column>
				<el-table-column
					prop="mobile"
					label="手机号">
				</el-table-column>
				<el-table-column
					prop="detail"
					label="详细地址">
				</el-table-column>
				<el-table-column
					prop="createAt"
					label="创建时间"
					width="180">
				</el-table-column>
			</el-table>
			<div class="aa-page__pagination">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]"
					:page-size="size"
					:current-page="page"
					layout="total,sizes, prev, pager, next"
					:total="tableData.totalElements">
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
				consignee:'',
				mobile:'',
				detail:'',
				form:{
					id:'',
					consignee:'',
					mobile:'',
					detail:''
				},
				formLabelWidth:'200px',
				tableDataLoading:false,
				dialogFormVisible1:false,
				dialogFormVisible:false,
				tableData:[],
			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime() {
				 var now = new Date();
				 var year = now.getFullYear(); //得到年份
				 var month = now.getMonth(); //得到月份
				 var date = now.getDate(); //得到日期
				 var hh = now.getHours() < 10? "0" + now.getHours(): now.getHours();
			     var mm = now.getMinutes() < 10? "0" + now.getMinutes(): now.getMinutes();
			     var ss = now.getSeconds() < 10? "0" + now.getSeconds(): now.getSeconds();
				 month = month + 1;
				 month = month.toString().padStart(2, "0");
				 date = date.toString().padStart(2, "0");
				 var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
				 return defaultDate;
				 this.$set(this.info, "stockDate", defaultDate);
			},
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 获取地址数据
			dataSelect () {
				let page = this.page-1
			  this.tableDataLoading = true
			  this.$http({
				url: this.$http.adornUrl('address/list'),
				method: 'get',
				params: this.$http.adornParams({
					'page':page,
					'size':this.size
				})
			  }).then(({data}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
			  })
			}
		},
		mounted() {
			this.dataSelect()
		}
	  };
</script>

<style scoped>
.aa-page {
	min-height: 0;
}

.aa-page__hero {
	margin-bottom: 12px;
}

.aa-page__filter {
	margin-bottom: 12px;
}

.aa-page__filter-body {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 12px;
}

.aa-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.aa-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.aa-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.aa-page__table-inner {
	width: 100%;
}

.aa-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.aa-page__table >>> .el-table td,
.aa-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.aa-page__table >>> .el-table::before {
	display: none;
}

.aa-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.aa-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

@media (max-width: 768px) {
	.aa-page__filter-body {
		flex-direction: column;
		align-items: flex-start;
	}

	.aa-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
