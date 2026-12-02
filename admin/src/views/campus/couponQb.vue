<template>
	<div class="cq-page">
		<div class="nf-page-hero cq-page__hero">
			<span class="nf-page-hero__badge">营销管理</span>
			<h2 class="nf-page-hero__title">券包管理</h2>
			<p class="nf-page-hero__desc">管理优惠券组合券包，配置券包名称、关联优惠券、售价与上架状态</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<div class="nf-filter-card cq-page__filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-menu"></i>
				<span>券包列表</span>
			</div>
			<div class="nf-filter-card__body cq-page__filter-body">
				<span class="cq-page__filter-tip">
					<i class="el-icon-document"></i>
					共 {{ tableData.total || 0 }} 条券包记录
				</span>
				<div class="cq-page__filter-actions">
					<el-button size="mini" type="primary" icon="document" @click="refresh">刷新</el-button>
					<el-button :disabled="!isAuth('couponYhq:add')" size="mini" type="primary" icon="document"
						@click="addCoupon">添加</el-button>
				</div>
			</div>
		</div>

		<div class="nf-table-card cq-page__table">
			<el-table v-loading="tableDataLoading" :data="tableData.records" class="cq-page__table-inner">
				<el-table-column prop="tbCouponListId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="tbCouponListName" label="劵包名称" width="150">
				</el-table-column>
				<el-table-column prop="img" label="图片">
					<template slot-scope="scope">
						<img v-if="scope.row.img" :src="scope.row.img" alt="" width="40" height="40">
					</template>
				</el-table-column>
				<el-table-column prop="type" label="优惠券">
					<template slot-scope="scope">
						<div v-if="scope.row.couponList">
							<el-tag v-for="(item,index) in scope.row.couponList" :key="index" class="cq-page__tag">{{item.couponName}}</el-tag>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="oldPrice" label="原价" width="100">
				</el-table-column>
				<el-table-column prop="price" label="售价" width="150">
				</el-table-column>
				<el-table-column prop="isEnable" label="状态">
					<template slot-scope="scope">
						<span class="cq-page__status--on" v-if="scope.row.isEnable==1">开启</span>
						<span v-else>关闭</span>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" class="cq-page__op-btn" :disabled="!isAuth('couponYhq:update')"
							@click="shopUpdates(scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" class="cq-page__op-btn" :disabled="!isAuth('couponYhq:delete')"
							@click="shopdeletes(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="cq-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="tableData.total">
				</el-pagination>
			</div>
		</div>
		<!-- 添加优惠券-->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">劵包名称：</span>
				<el-input style="width:50%;" v-model="tbCouponListName" placeholder="请输入劵包名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;background-color: #fbfdff; border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;display: inline-block;">
					<el-upload class="avatar-uploader" v-model="img"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess1">
						<img v-if="img" :src="img" class="avatar"
							style="width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">选择优惠券：</span>
				<el-tag :key="j" v-for="(tag,j) in couponIdList" closable :disable-transitions="false"
					@close="couponIdClose(tag,j)">
					{{tag.couponName}}
				</el-tag>
				<el-button class="button-new-tag" size="small" @click="couponIdBtn(couponIds)">添加</el-button>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">原价：</span>
				<el-input style="width:50%;" v-model="oldPrice" type="number" :min="0" placeholder="请输入原价">
				</el-input>
			</div>

			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">售价：</span>
				<el-input style="width:50%;" v-model="price" type="number" :min="0" placeholder="请输入售价">
				</el-input>
			</div>
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">状态：</span>
				<el-radio-group v-model="status">
					<el-radio :label="1">开启</el-radio>
					<el-radio :label="2">关闭</el-radio>
				</el-radio-group>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="couponNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		
		<!-- 优惠券列表 -->
		<el-dialog title="优惠券列表" :visible.sync="dialogFormVisible4" center>
			<div style="margin:5px;display: inline-block;">
				<span>优惠券类型：</span>
				<el-select v-model="couponTypeT" placeholder="请选择优惠券类型" style="width:150px;" @change="couponIdBtn2()">
					<el-option v-for="item in classifyStates" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<el-button style="margin-left:15px;" :disabled="couponIds1.length <= 0 " size="mini" type="primary"
				icon="document" @click="closes2()">确定</el-button>
			<el-table @selection-change="changeFun" v-loading="tableDataLoading" :data="tableDataYhq.records">
				<el-table-column type="selection" fixed>
				</el-table-column>
				<el-table-column prop="couponName" label="优惠券名称" width="150">
				</el-table-column>
				<el-table-column prop="type" label="优惠券类型" width="100">
					<template slot-scope="scope">
						<span v-if="scope.row.couponType==1">新手赠送</span>
						<!-- <span v-if="scope.row.couponType==2">出售</span> -->
						<span v-if="scope.row.couponType==3">免费领取</span>
						<span v-if="scope.row.couponType==4">定向赠送</span>
					</template>
				</el-table-column>
				<el-table-column prop="money" label="优惠券抵扣金额" width="100">
				</el-table-column>
				<!-- <el-table-column prop="buyMoney" label="优惠券购买金额" width="100">
				</el-table-column> -->

				<el-table-column prop="minMoney" label="优惠券最低消费" width="150">
				</el-table-column>
				<el-table-column prop="maxReceive" label="最多领取/购买数量" width="150">
				</el-table-column>

				<el-table-column prop="failureTime" label="优惠券有效期限" width="150">
				</el-table-column>
				<el-table-column prop="sort" label="排序">
				</el-table-column>
				<el-table-column label="状态">
					<template slot-scope="scope">
						<span class="cq-page__status--on" v-if="scope.row.status == 1">开启</span>
						<span v-if="scope.row.status == 2">关闭</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="150">
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeY" @current-change="handleCurrentChangeY"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next" :total="tableDataYhq.total">
				</el-pagination>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				size1: 10,
				page1: 1,
				type: 1,
				title: '',
				typeId: '',
				couponName: '',
				couponPicture: '',
				money: '',
				buyMoney: '',
				minMoney: '',
				maxReceive: '',
				validDays: 1,
				couponNum: 1,
				sort: 0,
				status: 1,
				goodsIds: '',
				goodsImages: '',
				issueNumber: 0,
				remainNumber: '',
				isLimit: 1,
				form: {
					couponId: '',
					couponName: '',
					money: '',
					buyMoney: '',
					minMoney: '',
					validDays: '',
					couponNum: '',
					couponPicture: '',
					maxReceive: '',
					isEnable: 1,
					couponType: ''
				},
				coverImg: '',
				couponName1: '',
				couponId: '',
				startTime: '',
				endTime: '',
				checkBoxData: [], //多选框选择的值
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				tableData: [],
				shopData: [],
				// 赠送优惠券
				tableDataLoading1: false,
				dialogFormVisible0: false,
				dialogFormVisible5: false,
				dialogFormVisible4: false,
				couponIds: [],
				couponIdList: [],
				userIdList: [],
				userNameList: [],
				isCoupon: 1,
				userData: [],
				types: '',
				phone: '',
				nickName: '',
				member: -1,
				memberList: [{
						value: -1,
						title: '全部'
					},
					{
						value: 0,
						title: '否'
					},
					{
						value: 1,
						title: '是'
					},
				],
				inviterCode: '',
				couponType: '',
				isEnable: 1,
				userIdListZ: [],
				userNameListZ: [],
				tableDataYhq:{},
				
				tbCouponListId: 1,
				tbCouponListName: "", //劵包名称
				price: 1, //售价
				oldPrice: 1, //原价
				img: "", //图片
				couponIds: [], //优惠券ids
				titles:'',
				
				couponIds1: [],
				couponIdList1: [],
				couponTypeT:'',
				classifyStates: [{
						label: '全部',
						value: ''
					},
					{
						label: '新手赠送',
						value: 1
					},
					{
						label: '免费领取',
						value: 3
					},
					{
						label: '定向赠送',
						value: 4
					}
				],
				
			}
		},

		methods: {
			// 通用券/商品券
			couponClick(val) {
				if (val = 1) {
					this.goodsIds = ''
					this.goodsImages = ''
					this.form.goodsIds = ''
					this.form.goodsImages = ''
				}
			},
			// 刷新
			refresh() {
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleSizeChange1(val) {
				this.size = val;
				this.shopSelect()
			},
			handleCurrentChange1(val) {
				this.page = val;
				this.shopSelect()
			},
			handleSizeChangeY(val) {
				this.size1 = val;
				this.dataSelectY()
			},
			handleCurrentChangeY(val) {
				this.page1 = val;
				this.dataSelectY()
			},
			// 添加优惠券弹框
			addCoupon() {
				this.titles = '添加'
				this.tbCouponListId = ''
				this.tbCouponListName = ''
				this.price = ''
				this.oldPrice = ''
				this.img = ''
				this.status = 1
				this.couponIds = []
				this.couponIdList = []
				
				this.dialogFormVisible = true
			},
			handleAvatarSuccess1(file, fileList) {
				this.img = file.data
			},
			handleAvatarSuccess2(file, fileList) {
				this.form.couponPicture = file.data
			},
			// 添加优惠券
			couponNoticeTo() {
				if (this.tbCouponListName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入劵包名称',
						type: 'warning'
					});
					return
				}
				if (this.img == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传图片',
						type: 'warning'
					});
					return
				}
				if (Number(this.oldPrice) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入原价',
						type: 'warning'
					});
					return
				}

				if (Number(this.price) === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入售价',
						type: 'warning'
					});
					return
				}
				
				if (this.couponIds.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择优惠券',
						type: 'warning'
					});
					return
				}
				if(this.titles == '添加'){
					var url = 'couponList/insertCouponList'
				}else{
					var url = 'couponList/updateCouponList'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
					// params: this.$http.adornParams({
						'tbCouponListId': this.tbCouponListId,
						'tbCouponListName': this.tbCouponListName,
						'price': this.price,
						'oldPrice': this.oldPrice,
						'img': this.img,
						'couponIds': this.couponIds.toString(),
						'status': this.status,
						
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
						this.dialogFormVisible = false
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
			// 修改优惠券
			shopUpdates(row) {
				this.titles = '修改'
				this.tbCouponListId = row.tbCouponListId
				this.tbCouponListName = row.tbCouponListName
				this.price = row.price
				this.oldPrice = row.oldPrice
				this.img = row.img
				this.status = row.status
				this.couponIds = row.couponIds.split(',')
				var rowsValue=JSON.parse(JSON.stringify(row));
				this.couponIdList = rowsValue.couponList
				this.dialogFormVisible = true
			},
			amendNoticeTo() {
				if (this.form.couponName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入优惠券名称',
						type: 'warning'
					});
					return
				}
				if (this.form.couponPicture == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传图片',
						type: 'warning'
					});
					return
				}
				if (Number(this.form.minMoney) < Number(this.form.money)) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '优惠券金额不能高于最低消费金额',
						type: 'warning'
					});
					return
				}
				if (this.form.maxReceive === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入最多领取/购买数量',
						type: 'warning'
					});
					return
				}
				// if (this.form.buyMoney === '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入优惠券购买金额',
				// 		type: 'warning'
				// 	});
				// 	return
				// }

				if (Number(this.form.minMoney) == Number(this.form.money)) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '优惠券金额不能高于最低消费金额',
						type: 'warning'
					});
					return
				}
				if (this.form.couponNum === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入优惠券数量',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/coupon/updateCoupon'),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'couponId': this.form.couponId,
						'couponName': this.form.couponName,
						'money': this.form.money,
						'buyMoney': this.form.buyMoney,
						'minMoney': this.form.minMoney,
						'maxReceive': this.form.maxReceive,
						'validDays': this.form.validDays,
						'couponNum': this.form.couponNum,
						'couponPicture': this.form.couponPicture,
						'isEnable': this.form.isEnable,
						'couponType': this.form.couponType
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
						this.dialogFormVisible3 = false
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
			// 发布优惠券弹框
			discuss(index, row) {
				this.dialogFormVisible2 = true
				this.couponId = row.couponId
				this.couponName1 = row.couponName
				this.goodsIds = row.goodsIds
				this.type = row.type
			},
			// 发布优惠券
			discussNoticeTo() {
				if (this.startTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择优惠券领取时间',
						type: 'warning'
					});
					return
				}
				if (this.endTime == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择优惠券结束时间',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('selfCouponIssue/save'),
					method: 'post',
					data: this.$http.adornData({
						'couponName': this.couponName1,
						'couponId': this.couponId,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'issueNumber': this.issueNumber,
						'remainNumber': this.issueNumber,
						'isLimit': this.isLimit,
						'status': this.status,
						'type': this.type,
						'goodsIds': this.goodsIds
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.startTime = ''
							this.endTime = ''
							this.isLimit = 1
							this.status = 1
							this.issueNumber = ''
							this.dataSelect()
						}
					})
					this.dialogFormVisible2 = false
				})
			},
			// 删除优惠券
			shopdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('couponList/deleteCouponList'),
						method: 'post',
						params: this.$http.adornParams({
							'tbCouponListId': row.tbCouponListId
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
								type: 'error',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			//获取优惠券数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('couponList/selectCouponList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'tbCouponListName':'',
						'status':'',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			//搜索
			select() {
				this.shopSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.shopSelect()
			},
			// 删除
			clear(index) {
				this.imgs.splice(index, 1);
				this.ids.splice(index, 1)
			},
			// 选择商品
			shopClick() {
				this.dialogFormVisible1 = true
				this.shopSelect()
			},
			// 获取商品数据
			shopSelect() {
				let page = this.page - 1
				let status = 0
				this.title = ''
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('goods/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'size': this.size,
						'title': this.title,
						'type': this.typeId,
						'status': status
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.shopData = returnData
				})
			},
			// 选择商品
			selectClick(index, row) {
				console.log(row)
				this.$http({
					url: this.$http.adornUrl('goods/find'),
					method: 'get',
					params: this.$http.adornParams({
						'id': row.id
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible1 = false
					let returnData = data.data;
					this.goodsIds = returnData.id
					this.goodsImages = returnData.coverImg
					this.form.goodsIds = returnData.id
					this.form.goodsImages = returnData.coverImg
				})
			},
			// 赠送优惠券
			songCoupon(row) {
				this.userIdListZ = []
				this.userNameListZ = []
				this.userIdList = []
				this.couponIds = row.couponId
				this.userNameList = []
				this.couponIdList = []
				this.types = ''
				this.dialogFormVisible0 = true
				console.log('```````', this.userIdList)
			},
			// 赠送优惠券
			songNoticeTo() {

				// if (this.types == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请选择赠送类型',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.types == 1) {
				if (this.userIdListZ.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择用户',
						type: 'warning'
					});
					return
				}
				// }

				// if (this.couponIds.length == 0) {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请选择卡券',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				var userIdList = this.userIdListZ.toString()
				// var couponIds = this.couponIds.toString()
				this.$http({
					url: this.$http.adornUrl('admin/coupon/giveCoupon'),
					method: 'post',
					params: this.$http.adornParams({
						'userIds': userIdList,
						'couponId': this.couponIds
					})
				}).then(({
					data
				}) => {
					if (data.code == 0 || data.status == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.userIdList = []
								this.couponIds = []
								this.userNameList = []
								this.couponIdList = []
								this.types = ''
								this.dataSelect()
							}
						})
						this.dialogFormVisible0 = false
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},

			couponIdClose2(index, ietm) {
				console.log('index', index, 'ietm', ietm, this.couponIdList.length)
				if (this.couponIdList.length < 2) {
					this.$message({
						title: '提示',
						type: 'error',
						duration: 1800,
						message: '最少需要选中一张优惠券',
						type: 'warning'
					});
					return
				} else {
					this.couponIdList.splice(index, 1)
					this.couponIds.splice(index, 1)
				}
			},
			// 获取用户数据列表
			dataSelect1() {
				let phone = -1
				if (this.phone) {
					phone = this.phone
				}
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						// 'userType': this.userType,
						'phone': this.phone,
						'userName': this.nickName,
						'inviterCode': this.inviterCode,
						'platform': '',
						'member': this.member
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.userData = returnData
				})
			},
			// 查询
			select1() {
				this.page1 = 1
				this.dataSelect1()
			},
			// 重置
			cleans1() {
				this.page1 = 1
				this.phone = ''
				this.member = -1
				this.nickName = ''
				this.inviterCode = ''
				this.dataSelect1()
			},
			// 确定选中
			queding(row) {
				this.userName = row.userName
				this.userId = row.userId
				this.dialogFormVisible2 = false
			},
			// 打开用户列表
			couponIdBtn1(rows) {
				this.phone = ''
				this.nickName = ''
				this.inviterCode = ''
				this.page1 = 1
				this.dataSelect1()
				
				
				console.log('this.userIdListZ', this.userIdListZ)
				this.dialogFormVisible5 = true
				// if (this.userIdListZ.length == 0) {
					this.toggleSelection()
				// }
			},
			// 打开优惠券列表
			couponIdBtn(rows) {
				this.page1 = 1
				this.couponTypeT = ''
				this.dataSelectY()
				this.dialogFormVisible4 = true
			},
			couponIdBtn2() {
				this.page1 = 1
				this.dataSelectY()
			},
			// 批量开启
			closes1(id) {
				this.userIdListZ = this.userIdList
				this.userNameListZ = this.userNameList
				this.dialogFormVisible5 = false
			},
			// 批量开启
			closes2(id) {
				this.couponIds = [...this.couponIds,...this.couponIds1]
				this.couponIdList = [...this.couponIdList,...this.couponIdList1]
				this.dialogFormVisible4 = false
			},
			// 删除优惠券
			couponIdClose(ietm,index) {
				if (this.couponIdList.length < 2) {
					this.$message({
						title: '提示',
						type: 'error',
						duration: 1800,
						message: '最少需要选中一张优惠券',
						type: 'warning'
					});
					return
				} else {
					this.couponIdList.splice(index, 1)
					this.couponIds.splice(index, 1)
				}
			},
			// 删除用户
			couponIdClose1(ietm,index) {
				console.log('index', index, 'ietm', ietm, this.userIdListZ.length)
				if (this.userIdListZ.length < 2) {
					this.$message({
						title: '提示',
						type: 'error',
						duration: 1800,
						message: '最少需要选中一个用户',
						type: 'warning'
					});
					return
				} else {
					this.userIdListZ.splice(index, 1)
					this.userNameListZ.splice(index, 1)
				}
			},
			couponIdClose2(index, ietm) {
				console.log('index', index, 'ietm', ietm, this.couponIdList.length)
				if (this.couponIdList.length < 2) {
					this.$message({
						title: '提示',
						type: 'error',
						duration: 1800,
						message: '最少需要选中一张优惠券',
						type: 'warning'
					});
					return
				} else {
					this.couponIdList.splice(index, 1)
					this.couponIds.splice(index, 1)
				}
			},
			// 多选用户
			changeFun1(val) {
				console.log('多选', val)
				var userIdList = []
				var userNameList = []
				for (var i in val) {
					userIdList.push(val[i].userId)
					userNameList.push(val[i].userName)
				}
				this.userIdList = userIdList
				this.userNameList = userNameList
			},
			// 多选券
			changeFun(val) {
				console.log('多选', val)
				this.couponIds1 = []
				this.couponIdList1 = []
				for (var i in val) {
					this.couponIds1.push(val[i].couponId)
					this.couponIdList1.push(val[i])
				}
				
			},
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			toggleSelection(rows) {
				console.log('this.$refs.multipleTable', this.$refs, '········', rows)
				if (rows) {
					rows.forEach(row => {
						this.$refs.multipleTable.toggleRowSelection(row);
					});
				} else {
					if (this.$refs.multipleTable) {
						this.$refs.multipleTable.clearSelection();
					}
				}
			},
			//获取优惠券数据
			dataSelectY() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/coupon/getCouponPageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1,
						'couponType':this.couponTypeT
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataYhq = returnData
				})
			},
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.cq-page {
	min-height: 0;
}

.cq-page__hero {
	margin-bottom: 12px;
}

.cq-page__filter {
	margin-bottom: 12px;
}

.cq-page__filter-body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.cq-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.cq-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.cq-page__filter-actions {
	display: inline-flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 8px;
}

.cq-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.cq-page__table-inner {
	width: 100%;
}

.cq-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.cq-page__table >>> .el-table td,
.cq-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.cq-page__table >>> .el-table::before {
	display: none;
}

.cq-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.cq-page__status--on {
	color: #02c87d;
}

.cq-page__tag {
	margin: 3px;
}

.cq-page__op-btn {
	margin: 3px;
}

.cq-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
}

@media (max-width: 768px) {
	.cq-page__filter-body {
		flex-direction: column;
		align-items: flex-start;
	}

	.cq-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
