<template>
	<view class="" style="padding-bottom: 120rpx;">
		<view class="title" v-if="orderInfo.status==1">待接单</view>
		<view class="title" v-if="orderInfo.status==2">进行中</view>
		<view class="title" v-if="orderInfo.status==3">待审核</view>
		<view class="title" v-if="orderInfo.status==4">已完成</view>
		<view class="title" v-if="orderInfo.status==5">已取消</view>
		<view class="title" v-if="orderInfo.status==6">重新拍</view>

		<view class="box">
			<view class="boxTitle">{{orderInfo.videoTitle}}</view>
			<view class="boxTit" v-if="orderInfo.videoDuration">视频时长：{{orderInfo.videoDuration}}</view>
			<view class="boxTit">交付时间：{{orderInfo.deliveryTime}}</view>
			<!-- <view class="boxTit" v-if="orderInfo.taskType==2">期望金额：￥{{orderInfo.payMoney?orderInfo.payMoney:0}}</view> -->

			<view v-if="current==2&&orderInfo.helpTake">
				<view class="boxPrice">￥{{orderInfo.helpTake.money}}</view>
			</view>

			<!-- <view class="boxPrice" v-if="orderInfo.taskType==2">￥{{orderInfo.payMoney}}</view> -->
			<!-- <view class="boxPrice" v-if="orderInfo.taskType==3&&current==2">￥{{orderInfo.commission}}</view> -->
			<view class="boxPrice" v-if="current==1">￥{{orderInfo.payMoney}}</view>

		</view>

		<view class="boxInfo"
			v-if="orderInfo.biddingList&&orderInfo.biddingList.length!=0&&orderInfo.taskType==2&&orderInfo.status==1">
			<view class="boxItem" v-for="(item,index) in orderInfo.biddingList" :key="index">
				<image :src="item.avatar?item.avatar:'/static/logo.png'"></image>
				<view class="boxItem_Title">{{item.userName}}</view>
				<view v-if="current==1">
					<view class="boxItem_Tit" v-if="isVIP">已报价<text>￥{{Number(item.offerMoney*VipRate).toFixed(2)}}</text></view>
					<view class="boxItem_Tit" v-else>已报价<text>￥{{item.offerMoney}}</text></view>
				</view>
				<view v-if="current==2">
					<view class="boxItem_Tit" v-if="isVIP">
						已报价<text>￥{{Number(item.riderMoney*VipRate).toFixed(2)}}</text></view>
					<view class="boxItem_Tit" v-else>已报价<text>￥{{Number(item.riderMoney).toFixed(2)}}</text>
					</view>
				</view>
				<view class="gybtn" v-if="orderInfo.status==1" @click="orderPay(1,item)">雇佣
				</view>
			</view>
		</view>

		<view class="box">
			<view class="boxTitle">需求描述</view>
			<view class="boxTit">{{orderInfo.content}}</view>
			<view class="boxTitle margin-top-sm" v-if="orderInfo.helpTake&&orderInfo.helpTake.userAuditContent">重拍理由
			</view>
			<view class="boxTit" v-if="orderInfo.helpTake&&orderInfo.helpTake.userAuditContent">
				{{orderInfo.helpTake.userAuditContent}}
			</view>
		</view>

		<view class="box" v-if="orderInfo.helpTake&&current==1">
			<view class="info">
				<view class="infoUser">
					<image :src="orderInfo.helpTake.user?orderInfo.helpTake.user.avatar:'/static/logo.png'"></image>
					{{orderInfo.helpTake.user.userName}}
				</view>
				<view class="btnMsg" @click="goMsg(orderInfo.helpTake.user)"
					v-if="orderInfo.status==2||orderInfo.status==3">联系TA</view>
			</view>

			<view class="flex flex-wrap justify-between" v-if="orderInfo.helpTake.videoUrl">
				<view class="swiperbox" v-for="(item,index) in orderInfo.helpTake.videoUrl.split(',')" :key="index">
					<video :src="item" style="width: 100%;height: 100%;border-radius: 24rpx;"></video>
				</view>
				<view class="swiperbox" style="height: 0;"></view>
			</view>


			<view class="flex flex-wrap justify-between" v-if="orderInfo.helpTake&&orderInfo.helpTake.imageUrl">
				<view class="swiperbox" v-for="(item,index) in orderInfo.helpTake.imageUrl.split(',')" :key="index"
					v-if="orderInfo.helpTake" @click="saveImg(item)">
					<image :src="item" mode="aspectFill" style="width: 100%;height: 100%;border-radius: 24rpx;" />
				</view>
				<view class="swiperbox" style="height: 0;"></view>
			</view>

		</view>
		<view class="box" v-if="orderInfo.helpTake&&current==2">
			<view class="info">
				<view class="infoUser">
					<image :src="orderInfo.user?orderInfo.user.avatar:'/static/logo.png'"></image>
					{{orderInfo.user.userName}}
				</view>
				<view class="btnMsg" @click="goMsg(orderInfo.user)" v-if="orderInfo.status==2||orderInfo.status==3">联系TA
				</view>
			</view>

			<view class="flex flex-wrap justify-between"
				v-if="(orderInfo.status==3||orderInfo.status==4)&&orderInfo.helpTake.videoUrl">
				<view class="swiperbox" v-for="(item,index) in orderInfo.helpTake.videoUrl.split(',')" :key="index">
					<video :src="item" style="width: 100%;height: 100%;border-radius: 24rpx;"></video>
				</view>
				<view class="swiperbox" style="height: 0;"></view>
			</view>

			<view class="flex flex-wrap justify-between"
				v-if="(orderInfo.status==3||orderInfo.status==4)&&orderInfo.helpTake.imageUrl">
				<view class="swiperbox" v-for="(item,index) in orderInfo.helpTake.imageUrl.split(',')" :key="index"
					@click="saveImg(item)">
					<image :src="item" mode="aspectFill" style="width: 200rpx;height: 200rpx;border-radius: 24rpx;" />

				</view>
				<view class="swiperbox" style="height: 0;"></view>
			</view>
		</view>

		<view class="box" v-if="(orderInfo.status==2||orderInfo.status==6)&&Number(orderInfo.type)==1&&current==2">
			<view class="boxTitle">上传视频</view>
			<view class="imagebox">
				<view class="imageItem" v-if="videoUrl.length!=0" v-for="(item,index) in videoUrl" :key="index">
					<video :src="item" style="width: 100%;height: 100%;border-radius: 24rpx;"></video>
					<image src="../static/dtgb.png" class="clseImg" @click.stop="closeVideo(index)"></image>
				</view>
				<view v-if="videoUrl.length<9" class="imageAdd" @click="addVideo()">
					<u-icon name="plus" color="#999999" size="35"></u-icon>
					<text>上传视频</text>
				</view>
				<view class="imageItem" style="height: 0;"></view>

			</view>
		</view>
		<view class="box" v-if="(orderInfo.status==2||orderInfo.status==6)&&Number(orderInfo.type)==2&&current==2">
			<view class="boxTitle">上传图片</view>
			<view class="imagebox">
				<view class="imageItem" v-for="(item,index) in imageUrl" :key="index" v-if="imageUrl.length!=0">
					<image :src="item" style="width: 100%;height: 100%;border-radius: 24rpx;" mode="aspectFill">
					</image>
					<image src="../static/dtgb.png" class="clseImg" @click.stop="closeImage(index)"></image>
				</view>

				<view v-if="imageUrl.length<9" class="imageAdd" @click="addImage()">
					<u-icon name="plus" color="#999999" size="35"></u-icon>
					<text>上传图片</text>
				</view>
				<view class="imageItem" style="height: 0;"></view>
				<view class="imageItem" style="height: 0;"></view>
			</view>
		</view>
		<view class="box">
			<view class="boxTitle">订单信息</view>
			<view class="boxIte">
				<view>支付方式</view>
				<!-- 支付方式 1零钱 2微信  3支付宝 -->
				<view v-if="orderInfo.payWay==1">零钱支付</view>
				<view v-if="orderInfo.payWay==2">微信支付</view>
				<view v-if="orderInfo.payWay==3">支付宝支付</view>
			</view>
			<view class="boxIte">
				<view>订单编号</view>
				<view @click="copyOrder(orderInfo.orderNo)">{{orderInfo.orderNo}}
					<u-icon name="order"></u-icon>
				</view>
			</view>
			<view class="boxIte">
				<view>创建时间</view>
				<view>{{orderInfo.createTime}}</view>
			</view>
		</view>

		<view class="tbabtn" v-if="current==1">

			<view class="btnh" v-if="orderInfo.status==1" @click="cancelOrder()">取消订单</view>
			<view class="bth" v-if="orderInfo.status==1" @click="openPop()">修改内容</view>
			<view class="btnh" v-if="orderInfo.status==3" @click="Completed()">通过</view>
			<view class="bth" v-if="orderInfo.status==3" @click="showReShot = true">重拍</view>
			<view class="bth" v-if="orderInfo.status===0" @click="orderPay(2,'')">去支付</view>
		</view>

		<view class="tbabtn" v-if="current==2">
			<view class="bth" v-if="orderInfo.status==2||orderInfo.status==6" @click="changeVideo()">
				{{Number(orderInfo.type)==2?'上传图片':'上传视频'}}
			</view>

			<view class="btnh" v-if="orderInfo.status==2" @click="cancelOrder()">取消订单</view>

		</view>


		<u-popup v-model="showPay" mode="bottom" border-radius="14" :closeable="true">
			<view
				style="width: 100%;text-align: center;font-size:38rpx;font-weight: bold;margin-top:15rpx;margin-bottom: 80rpx;">
				选择支付方式
			</view>
			<view style="display: flex;height: 100upx;align-items: center;padding: 20upx 30rpx;"
				v-for="(item,index) in openList" :key='index'>
				<view style="display: flex;width:80%;align-items: center;">
					<image :src="item.image" style="width: 55upx;height: 55upx;border-radius: 50upx;"></image>
					<view style="font-size: 30upx;margin-left: 20upx;width: 70%;">{{item.text}}
					</view>
				</view>
				<view style="width: 20%;display: flex;justify-content: flex-end;">
					<radio-group name="openWay" style="margin-left: 20upx;" @tap='selectWay(item.id)'>
						<label class="tui-radio">
							<radio color="#02C87D" :checked="openWay === item.id ? true : false" />
						</label>
					</radio-group>
				</view>
			</view>
			<view class="paybtn" @tap="payType==1?pay():payOrder()">确认支付</view>
		</u-popup>

		<u-popup v-model="showReShot" mode="bottom" border-radius="24" :closeable="true">
			<view class="popbox">
				<view class="popboxtit">重拍原因</view>
				<view class="popboxText">
					<u-input v-model="userAuditContent" type="textarea" maxlength="300" :border="false"
						placeholder="请输入重拍原因" />
				</view>
				<view class="popboxbtn" @tap="ReShotOrder()">重拍</view>
			</view>
		</u-popup>


		<u-popup v-model="showCot" mode="bottom" border-radius="24" :closeable="true">
			<view class="popbox">
				<view class="popboxtit">修改需求描述</view>
				<view class="popboxText">
					<u-input v-model="content" type="textarea" maxlength="300" :border="false" placeholder="请输入需求描述" />
				</view>
				<view class="popboxbtn" @tap="submit()">修改</view>
			</view>
		</u-popup>

	</view>
</template>

<script>
	export default {
		data() {
			return {
				current: '', //1  发布详情  2 接单详情
				helpOrderId: '', //订单id
				orderInfo: {}, //订单信息

				paySel: false, //支付防止多次点击
				biddingId: '', //报价人id
				commission: '', //报价价格
				showPay: false, //支付弹框
				openWay: 0, //支付类型 1 支付宝 2 微信 3零钱
				openList: [], //支付列表
				videoUrl: [], //视频

				showReShot: false, //重拍弹框
				userAuditContent: '', //重拍原因
				showCot: false, //修改内容弹框
				content: '',
				imageUrl: [], //图片

				payType: 0,
				isVIP: false,
				VipRate: 0
			}
		},
		onLoad(option) {
			this.getVipTime()
			if (option.current) {
				this.current = option.current
			}
			if (option.helpOrderId) {
				this.helpOrderId = option.helpOrderId
			}

			// 会员折扣	853
			this.$Request.get('/app/common/type/853').then(res => {
				if (res.code == 0) {
					this.VipRate = res.data.value
				}
			});

			// #ifdef APP-PLUS
			this.openList = [{
				image: '../../static/images/zhifubao.png',
				text: '支付宝',
				id: 1
			}, {
				image: '../../static/images/icon_weixin.png',
				text: '微信',
				id: 2
			}, {
				image: '../../static/images/lingqian.png',
				text: '零钱',
				id: 3
			}];
			this.openWay = 1;
			// #endif

			// #ifdef MP-WEIXIN
			this.openList = [{
				image: '../../static/images/icon_weixin.png',
				text: '微信',
				id: 2
			}, {
				image: '../../static/images/lingqian.png',
				text: '零钱',
				id: 3
			}];
			this.openWay = 2;
			// #endif

			// #ifdef H5
			this.openList = [{
				image: '../../static/images/zhifubao.png',
				text: '支付宝',
				id: 1
			}, {
				image: '../../static/images/lingqian.png',
				text: '零钱',
				id: 3
			}];
			this.openWay = 1;
			// #endif
		},
		onShow() {
			if (this.helpOrderId) {
				this.paySel = false
				this.getorderDet()
			}
		},
		methods: {
			/* 获取会员信息 */
			getVipTime() {
				this.$Request.get("/app/UserVip/selectUserVip").then(res => {
					if (res.code == 0 && res.data && res.data.isVip == 1) {
						this.isVIP = true
					} else {
						this.isVIP = false
					}

				});
			},
			// 查看图片
			saveImg(imgs) {
				let imgArr = []
				imgArr.push(imgs);
				// //预览图片
				uni.previewImage({
					urls: imgArr,
					current: imgArr[0]
				});
			},
			// 私聊
			goMsg(ite) {
				let data = {
					userId: uni.getStorageSync('userId'),
					focusedUserId: ite.userId,
					userType: 1
				}
				this.$Request.postJson('/app/chat/insertChatConversation ', data).then(res => {
					if (res.code == 0) {
						let id = ite.userId == res.data.userId ? res.data.focusedUserId : ite.userId
						uni.navigateTo({
							url: '/pages/msg/chat?chatConversationId=' + res.data.chatConversationId +
								'&byUserId=' + id + '&byNickName=' + ite.userName
						})
					}
				})
			},
			// 复制订单编号
			copyOrder(order) {
				console.log(order)
				
				uni.setClipboardData({
					data: order,
					success: function() {
						uni.showToast({
							title:'复制成功',
							icon:'none'
						})
					},
					complete: function(ret) {
						console.log(ret)
					}
				})
			},
			// 拨打电话
			bindphone(phone) {
				uni.makePhoneCall({
					phoneNumber: phone //仅为示例
				});
			},
			// 获取订单信息
			getorderDet() {
				uni.showLoading({
					title: '加载中...'
				})
				let userId = this.$queue.getData('userId');
				let data = {
					helpOrderId: this.helpOrderId,
					userIds: userId,
				}
				this.$Request.get("/app/help/selectHelpOrderDetails", data).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						this.orderInfo = res.data

						if (this.orderInfo.helpTake && this.orderInfo.helpTake.videoUrl) {
							this.videoUrl = this.orderInfo.helpTake.videoUrl.split(',')
						}
						if (this.orderInfo.helpTake && this.orderInfo.helpTake.imageUrl) {
							this.imageUrl = this.orderInfo.helpTake.imageUrl.split(',')
						}
					}
				});
			},
			// 修改内容
			openPop() {
				this.content = this.orderInfo.content
				this.showCot = true
			},
			// 提交修改需求描述
			submit() {
				this.showCot = false
				uni.showLoading({
					title: '修改中'
				})
				let data = {
					content: this.content,
					id: this.helpOrderId,
				}
				this.$Request.postJson("/app/help/updateHelpOrder", data).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						uni.showToast({
							title: '修改成功',
							icon: 'none'
						})
						this.getorderDet()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			// 通过
			Completed() {
				let data = {
					helpOrderId: this.helpOrderId,
				}
				this.$Request.postT("/app/help/accomplishOrders", data).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功',
							icon: 'none'
						})
						this.getorderDet()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			// 重新拍
			ReShotOrder() {
				if (!this.userAuditContent) {
					uni.showToast({
						title: '请输入重拍原因',
						icon: 'none'
					})
					return
				}
				let data = {
					helpOrderId: this.helpOrderId,
					userAuditContent: this.userAuditContent,
				}
				this.showReShot = false
				this.$Request.postT("/app/help/anewOrders", data).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						this.userAuditContent = ''
						uni.showToast({
							title: '提交成功',
							icon: 'none'
						})
						this.getorderDet()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			// 取消订单
			cancelOrder(e) {
				if (this.current == 1) {
					let data = {
						helpOrderId: this.helpOrderId,
					}
					this.$Request.post('/app/help/outHelpOrder', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '取消成功',
								icon: 'none'
							})
							this.getorderDet()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				} else {
					let data = {
						id: this.orderInfo.helpTakeId,
					}
					this.$Request.post('/app/help/endHelpTake', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '取消成功',
								icon: 'none'
							})
							uni.setStorageSync('current', 1)
							setTimeout(function() {
								uni.navigateBack()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}

			},
			// 上传剪辑视频
			changeVideo() {
				if (Number(this.orderInfo.type == 1)) {
					if (this.videoUrl.length == 0) {
						uni.showToast({
							title: '请上传视频',
							icon: 'none'
						})
						return
					}
				}
				if (Number(this.orderInfo.type == 2)) {
					if (this.imageUrl.length == 0) {
						uni.showToast({
							title: '请上传图片',
							icon: 'none'
						})
						return
					}
				}
				let data = {
					helpTakeId: this.orderInfo.helpTakeId,
					videoUrl: this.videoUrl,
					imageUrl: this.imageUrl
				}
				this.$Request.postT("/app/help/uploadVideoUrlOrders", data).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						this.getorderDet()
					}
				});
			},
			// 删除视频
			closeVideo(index) {
				this.videoUrl.splice(index, 1)
			},
			// 删除图片
			closeImage(index) {
				this.imageUrl.splice(index, 1)
			},
			// 上传图片
			addImage() {
				let that = this
				uni.chooseImage({
					count: 6 - that.imageUrl.length,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							this.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: that.config("APIHOST1") +'/alioss/upload', //真实的接口地址https://xxpwadmin.xianmxkj.com/sqx_fast/alioss/upload
								url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									console.log(JSON.parse(uploadFileRes.data).data)
									that.imageUrl.push(JSON.parse(uploadFileRes.data).data)
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			// 上传视频
			addVideo() {
				let that = this
				uni.chooseVideo({
					count: 6,
					sourceType: ['album', 'camera'],
					success: res => {
						console.log(res)
						uni.showLoading({
							title: '上传中'
						});
						uni.uploadFile({ // 上传接口
							// url: that.config("APIHOST1") + '/alioss/upload', //真实的接口地址
							url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
							filePath: res.tempFilePath,
							name: 'file',
							success: (uploadFileRes) => {
								uni.hideLoading();
								let url = JSON.parse(uploadFileRes.data)
								if (url.code == 0) {
									that.videoUrl.push(url.data)
									console.log(that.videoUrl, '000000000000000000000')
								} else {
									uni.showToast({
										title: url.msg,
										icon: 'none'
									})
								}

							}
						});
					}
				})
			},
			// 雇佣师傅
			orderPay(index, item) {
				if (index == 1) {
					this.biddingId = item.biddingId

					if (this.current == 1) {
						if (this.isVIP) {
							this.commission = parseFloat(item.offerMoney * this.VipRate).toFixed(2)
						} else {
							this.commission = item.offerMoney
						}
					} else {
						if (this.isVIP) {
							this.commission = parseFloat(item.riderMoney * this.VipRate).toFixed(2)
						} else {
							this.commission = item.riderMoney
						}
					}

				}
				this.payType = index
				this.showPay = true
			},
			// 切换支付
			selectWay: function(id) {
				this.openWay = id;
			},
			// 支付发布订单
			payOrder() {
				let that = this
				let orderId = that.orderInfo.id
				this.showPay = false
				if (that.openWay == 2) { //微信
					uni.showModal({
						title: '付款提示',
						content: '确认支付' + that.orderInfo.payMoney + '元吗?',
						success: function(re) {
							if (re.confirm) {
								// #ifdef MP-WEIXIN
								that.$Request.postT("/app/wxPay/wxPayHelpOrder", {
									orderId: orderId,
									classify: 3
								}).then(red => {
									console.log(red)
									if (red.code == 0) {
										uni.requestPayment({
											provider: 'wxpay',
											timeStamp: red.data.timestamp,
											nonceStr: red.data.noncestr,
											package: red.data.package,
											signType: red.data.signType,
											paySign: red.data.sign,
											success: function(redd) {
												that.paySel = false;
												uni.showLoading({
													title: '支付成功'
												});
												uni.hideLoading();
												setTimeout(function() {
													uni.switchTab({
														url: '/pages/order/index'
													})
												}, 1000)
											},
											fail: function(err) {
												that.paySel = false;
												uni.hideLoading();
												that.$queue.showToast(
													'支付失败');
												setTimeout(() => {
													uni.switchTab({
														url: '/pages/order/index'
													})
												}, 1000)
											}
										});
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
										setTimeout(() => {
											uni.switchTab({
												url: '/pages/order/index'
											})
										}, 1000)
									}
								});
								// #endif
								// #ifdef APP-PLUS
								that.$Request.postT("/app/wxPay/wxPayHelpOrder", {
									orderId: orderId,
									classify: 1
								}).then(red => {
									console.log(red)
									if (red.code == 0) {
										that.setPayment('wxpay', JSON.stringify(red
											.data), orderId);
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
										setTimeout(() => {
											uni.switchTab({
												url: '/pages/order/index'
											})
										}, 1000)
									}
								});
								// #endif
								// #ifdef H5
								that.$Request.postT("/app/wxPay/wxPayHelpOrder", {
									orderId: orderId,
									classify: 2
								}).then(red => {
									console.log(red)
									if (red.code == 0) {
										that.callPay(red.data, orderId);
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
										setTimeout(() => {
											uni.switchTab({
												url: '/pages/order/index'
											})
										}, 1000)
									}
								});
								// #endif
							} else if (re.cancel) {
								that.paySel = false;
								uni.switchTab({
									url: '/pages/order/index'
								})
							}
						}
					})
				} else if (that.openWay == 1) { //支付宝
					uni.showModal({
						title: '付款提示',
						content: '确认支付' + that.orderInfo.payMoney + '元吗?',
						success: function(re) {
							if (re.confirm) {
								// #ifdef APP-PLUS
								that.$Request.postT("/app/aliPay/payHelpOrder", {
									orderId: orderId,
									classify: 2
								}).then(red => {
									if (red.code == 0) {
										that.setPayment('alipay', red.data, orderId);
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
										setTimeout(() => {
											uni.switchTab({
												url: '/pages/order/index'
											})
										}, 1000)
									}
								});
								// #endif
								// #ifdef H5
								that.$Request.postT("/app/aliPay/payHelpOrder", {
									orderId: orderId,
									classify: 1
								}).then(red => {
									if (red.code == 0) {
										that.paySel = false;
										const div = document.createElement('div')
										div.innerHTML = red.data //此处form就是后台返回接收到的数据
										document.body.appendChild(div)
										document.forms[0].submit()

									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
										setTimeout(() => {
											uni.switchTab({
												url: '/pages/order/index'
											})
										}, 1000)
									}
								});
								// #endif

							} else if (re.cancel) {
								that.paySel = false;
								uni.switchTab({
									url: '/pages/order/index'
								})
							}
						}
					})
				} else if (that.openWay == 3) { //零钱
					uni.showModal({
						title: '付款提示',
						content: '确认支付' + that.orderInfo.payMoney + '元吗?',
						success: function(re) {
							if (re.confirm) {
								that.$Request.postT("/app/help/payMoney?ordersId=" + orderId)
									.then(
										red => {
											if (red.code == 0) {
												that.paySel = false;
												uni.showToast({
													title: '支付成功',
													icon: 'none'
												})
												setTimeout(function() {
													uni.switchTab({
														url: '/pages/order/index'
													})
												}, 1000)

											} else {
												that.paySel = false;
												uni.showToast({
													title: red.msg,
													icon: 'none'
												})
												setTimeout(() => {
													uni.switchTab({
														url: '/pages/order/index'
													})
												}, 1000)
											}
										});

							} else if (re.cancel) {
								that.paySel = false;
								uni.switchTab({
									url: '/pages/order/index'
								})
							}
						}
					})

				}
			},
			// 雇佣支付
			pay() {
				if (this.paySel) {
					return;
				}
				let that = this
				that.paySel = true;
				that.showPay = false;
				uni.showModal({
					title: '付款提示',
					content: '确认支付' + that.commission + '元吗?',
					success: function(re) {
						if (re.confirm) {
							if (that.openWay == 2) { //微信
								// #ifdef MP-WEIXIN
								let data = {
									relationId: that.biddingId,
									orderId: that.helpOrderId,
									classify: 3
								}
								that.$Request.post("/app/wxPay/wxPayHelpOrder", data).then(red => {
									console.log(red)
									if (red.code == 0) {
										uni.requestPayment({
											provider: 'wxpay',
											timeStamp: red.data.timestamp,
											nonceStr: red.data.noncestr,
											package: red.data.package,
											signType: red.data.signType,
											paySign: red.data.sign,
											success: function(redd) {
												that.paySel = false;
												uni.removeStorageSync('EditAddress')
												uni.showLoading({
													title: '支付成功'
												});
												uni.hideLoading();
												setTimeout(function() {
													that.getorderDet()
												}, 1000)
											},
											fail: function(err) {
												that.paySel = false;
												uni.hideLoading();
												that.$queue.showToast(
													'支付失败');
											}
										});
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
									}
								});
								// #endif
								// #ifdef APP
								let data = {
									relationId: that.biddingId,
									orderId: that.helpOrderId,
									classify: 1
								}
								that.$Request.post("/app/wxPay/wxPayHelpOrder", data).then(red => {
									console.log(red)
									if (red.code == 0) {
										that.setPayment('wxpay', JSON.stringify(red.data));
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
									}
								});
								// #endif
								// #ifdef H5
								let data = {
									relationId: that.biddingId,
									orderId: that.helpOrderId,
									classify: 2
								}
								that.$Request.post("/app/wxPay/wxPayHelpOrder", data).then(red => {
									console.log(red)
									if (red.code == 0) {
										that.callPay(red);
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
									}
								});
								// #endif
							} else if (that.openWay == 1) { //支付宝
								// #ifdef APP
								let data = {
									relationId: that.biddingId,
									orderId: that.helpOrderId,
									classify: 4
								}
								that.$Request.post("/app/aliPay/payHelpOrder", data).then(red => {
									if (red.code == 0) {
										that.setPayment('alipay', red.data);
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
									}
								});
								// #endif

								// #ifdef H5
								let data = {
									relationId: that.biddingId,
									orderId: that.helpOrderId,
									classify: 5
								}
								that.$Request.post("/app/aliPay/payHelpOrder", data).then(red => {
									if (red.code == 0) {
										that.paySel = false;
										const div = document.createElement('div')
										div.innerHTML = red.data //此处form就是后台返回接收到的数据
										document.body.appendChild(div)
										document.forms[0].submit()
									} else {
										that.paySel = false;
										uni.showToast({
											title: red.msg,
											icon: 'none'
										})
									}
								});
								// #endif
							} else if (that.openWay == 3) { //零钱
								let data = {
									orderId: that.helpOrderId,
									biddingId: that.biddingId
								}
								that.$Request.post("/app/help/choiceBidding", data).then(ret => {
									if (ret.code == 0) {
										uni.showToast({
											title: '支付成功',
											icon: 'none'
										})
										that.paySel = false;
										setTimeout(function() {
											that.getorderDet()
										}, 1000)

									} else {
										that.paySel = false;
										uni.showToast({
											title: ret.msg,
											icon: 'none'
										})
									}
								});
							}
						} else if (re.cancel) {
							that.paySel = false;
							that.getorderDet()
						}
					}
				})
			},
			callPay: function(response) {
				if (typeof WeixinJSBridge === "undefined") {
					if (document.addEventListener) {
						document.addEventListener('WeixinJSBridgeReady', this.onBridgeReady(response), false);
					} else if (document.attachEvent) {
						document.attachEvent('WeixinJSBridgeReady', this.onBridgeReady(response));
						document.attachEvent('onWeixinJSBridgeReady', this.onBridgeReady(response));
					}
				} else {
					this.onBridgeReady(response);
				}
			},
			onBridgeReady: function(response) {
				let that = this;
				if (!response.package) {
					return;
				}
				WeixinJSBridge.invoke(
					'getBrandWCPayRequest', {
						"appId": response.appid, //公众号名称，由商户传入
						"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
						"nonceStr": response.noncestr, //随机串
						"package": response.package,
						"signType": response.signType, //微信签名方式：
						"paySign": response.sign //微信签名
					},
					function(res) {
						if (res.err_msg === "get_brand_wcpay_request:ok") {
							that.paySel = false;
							// 使用以上方式判断前端返回,微信团队郑重提示：
							//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
							uni.showToast({
								title: '支付成功',
								icon: 'none'
							})
							setTimeout(function() {
								that.getorderDet()
							}, 10)
						} else {
							that.paySel = false;
							uni.hideLoading();
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
			},
			setPayment(name, order) {
				let that = this;
				uni.requestPayment({
					provider: name,
					orderInfo: order, //微信、支付宝订单数据
					success: function(res) {
						that.paySel = false;
						uni.showToast({
							title: '支付成功',
							icon: 'none'
						})
						setTimeout(function() {
							that.getorderDet()
						}, 10)
					},
					fail: function(err) {
						that.paySel = false;
						uni.hideLoading();
					}
				});
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #F7F7F7;
	}

	.title {
		background: #5CC477;
		font-weight: 800;
		font-size: 44rpx;
		color: #FFFFFF;
		padding: 40rpx 30rpx;
	}

	.box {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;
	}

	.boxTitle {
		font-weight: bold;
		font-size: 32rpx;
		color: #1F1F1F;
	}

	.boxTit {
		font-size:26rpx;
		color: #333333;
		margin-top: 10rpx;
	}

	.boxPrice {
		font-weight: 800;
		font-size: 38rpx;
		color: #FF7049;
		margin-top: 15rpx;
	}

	.boxIte {
		display: flex;
		align-items: center;
		justify-content: space-between;

		 
		font-weight: 500;
		font-size: 28rpx;
		color: #191919;
		margin-top: 30rpx;
	}

	.info {
		display: flex;
		align-items: center;
		justify-content: space-between;

		.infoUser {
			display: flex;
			align-items: center;

			 
			font-weight: bold;
			font-size: 28rpx;
			color: #1E1E1E;

			image {
				width: 74rpx;
				height: 74rpx;
				border-radius: 55%;
				margin-right: 10rpx;
			}
		}

		.btnMsg {
			width: 140rpx;
			height: 60rpx;
			background: #02C87D;
			border-radius: 30rpx;
			 
			font-weight: 500;
			font-size: 26rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}

	.tbabtn {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin: 60rpx 15rpx 0;
	}

	.btnh {
		flex: 1;
		height: 100rpx;
		background: #E5E5E5;
		border-radius: 50rpx;
		 
		font-weight: bold;
		font-size: 32rpx;
		color: #4C4C4C;
		display: flex;
		align-items: center;
		justify-content: center;
		margin: 0 15rpx;
	}

	.bth {
		flex: 1;
		height: 100rpx;
		background: #02C87D;
		border-radius: 50rpx;
		 
		font-weight: bold;
		font-size: 32rpx;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
		margin: 0 15rpx;
	}

	.boxInfo {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx 30rpx 0 30rpx;

		.boxItem {
			display: flex;
			align-items: center;
			padding-bottom: 35rpx;

			image {
				width: 52rpx;
				height: 52rpx;
				border-radius: 55%;
			}

			.boxItem_Title {
				flex: 1;
				margin-left: 15rpx;
			}

			.boxItem_Tit {
				 
				font-weight: bold;
				font-size: 24rpx;
				color: #1E1E1E;

				text {
					color: #FE7228;
					font-size: 28rpx;
				}
			}

			.gybtn {
				background: #02C87D;
				color: #FFFFFF;
				padding: 10rpx 20rpx;
				border-radius: 55rpx;
				margin-left: 20rpx;
				font-size: 26rpx;
			}
		}
	}

	.paybtn {
		background: #02C87D;
		color: #FFFFFF;
		height: 90rpx;
		border-radius: 55rpx;
		margin: 40rpx 30rpx;
		display: flex;
		align-items: center;
		justify-content: center;


	}

	.imagebox {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;

		.imageItem {
			width: 200rpx;
			height: 200rpx;
			margin-top: 20rpx;
			position: relative;


			.clseImg {
				position: absolute;
				top: -15rpx;
				right: -15rpx;
				z-index: 999;
				width: 50rpx;
				height: 50rpx;
			}
		}

		.imageAdd {
			width: 200rpx;
			height: 200rpx;
			background: #f2f2f2;
			border-radius: 24rpx;
			display: flex;
			flex-direction: column;
			align-items: center;
			justify-content: center;
			margin-top: 20rpx;

			text {
				margin-top: 10rpx;
				 
				font-weight: bold;
				font-size: 26rpx;
				color: #1E1E1E;
			}
		}
	}

	.swiperbox {
		margin-top: 30rpx;
		border-radius: 24rpx;
		width: 200rpx;
		height: 200rpx;
	}

	.popbox {
		width: 100%;
		margin-bottom: 80rpx;

		.popboxtit {
			text-align: center;
			font-size: 38rpx;
			font-weight: bold;
			margin-top: 15rpx;
		}

		.popboxText {
			background: #f3f3f3;
			margin: 30rpx;
			padding: 10rpx 30rpx 60rpx;
			border-radius: 24rpx;


		}

		.popboxbtn {
			background: #02C87D;
			color: #FFFFFF;
			height: 90rpx;
			border-radius: 55rpx;
			margin: 40rpx 30rpx;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}
</style>