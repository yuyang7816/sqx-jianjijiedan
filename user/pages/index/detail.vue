<template>
	<view>
		<view class="box">
			<view class="boxTitle">{{orderInfo.videoTitle}}</view>
			<view class="boxTit" v-if="orderInfo.videoDuration">视频时长：{{orderInfo.videoDuration}}</view>
			<view class="boxTit">交付时间：{{orderInfo.deliveryTime}}</view>
			<view class="boxTit" v-if="orderInfo.taskType==2">期望金额：￥{{orderInfo.money}}</view>
			<view class="boxPrice" v-if="orderInfo.taskType==2">报价</view>
			<view class="boxPrice" v-if="orderInfo.taskType==3">￥{{orderInfo.commission}}</view>
		</view>


		<view class="boxInfo" v-if="orderInfo.biddingList&&orderInfo.biddingList.length!=0&&orderInfo.taskType==2">
			<view class="boxItem" v-for="(item,index) in orderInfo.biddingList" :key="index">
				<image :src="item.avatar?item.avatar:'/static/logo.png'"></image>
				<view class="boxItem_Title">{{item.userName}}</view>
				<view class="boxItem_Tit">已报价<text>￥{{item.offerMoney}}</text></view>

			</view>
		</view>
		<view class=" box">
			<view class="boxTitle">需求描述</view>
			<view class="boxTit">{{orderInfo.content}}</view>
		</view>

		<view class=" box">
			<view class="boxTitle">接单步骤</view>
			<view class="bosxInfo">
				<view class="boxInfo_Item">
					<image src="/static/images/index/jsrw.png"></image>
					<view class="boxInfo_ItemTit">接受任务</view>
				</view>
				<view class="jticon">
					<image src="/static/images/index/jt.png"></image>
				</view>
				<view class="boxInfo_Item">
					<image src="/static/images/index/jfrw.png"></image>
					<view class="boxInfo_ItemTit">交付任务</view>
				</view>
				<view class="jticon">
					<image src="/static/images/index/jt.png"></image>
				</view>
				<view class="boxInfo_Item">
					<image src="/static/images/index/ystg.png"></image>
					<view class="boxInfo_ItemTit">验收通过</view>
				</view>
				<view class="jticon">
					<image src="/static/images/index/jt.png"></image>
				</view>
				<view class="boxInfo_Item">
					<image src="/static/images/index/yj.png"></image>
					<view class="boxInfo_ItemTit">结算佣金</view>
				</view>
			</view>
		</view>

		<view class="taber" v-if="myUserId!=orderInfo.userId&&isBj">
			<!-- <view class="taber_Icon padding-left" @click="goMsg(1)">
				<image src="/static/images/index/phne.png" mode="widthFix" style="width: 36rpx;"></image>
				<view>电话</view>
			</view>
			<view class="taber_Icon" @click="goMsg(2)">
				<image src="/static/images/index/sxin.png" mode="widthFix"></image>
				<view>私信</view>
			</view> -->
			<view class="taber_btn" @click="openShow(1)" v-if="orderInfo.taskType==3">立即接单</view>
			<view class="taber_btn" @click="openShow(2)" v-if="orderInfo.taskType==2">立即报价</view>
		</view>

		<u-popup v-model="show" mode="center" border-radius="24">
			<view class="popup">
				<view class="popupTitle">{{title}}</view>
				<view class="popupTit">{{content}}</view>
				<view class="popupLine"></view>
				<view class="popupBot">
					<view class="popupBot_qx" v-if="showCancel" @click="show = false">{{cancel}}</view>
					<view class="popupBot_sure" @click="clickItem">{{confirm}}</view>

				</view>
			</view>
		</u-popup>


		<u-popup v-model="showBj" mode="center" border-radius="14" width="600rpx" :closeable="true">
			<view class="margin">
				<view class="text-center text-lg text-bold margin-top">报价</view>
				<view style="margin-top:40upx;">
					<input placeholder="请输入报价金额" name="input" v-model="offerMoney" type="text"
						style="background: #F2F2F2;height:100upx;padding:30upx" @input="inputprice"> </input>
				</view>
				<view class="btn1" @click="offerBaojia">报价</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				show: false,
				showCancel: true,
				title: '提示',
				content: '接单后才能联系发布人',
				cancel: '取消',
				confirm: '确认',
				isIndex: '',

				helpOrderId: '',
				orderInfo: {},

				isRz: 0,
				isSafetyMoney: 0,
				showBj: false,
				offerMoney: '',
				myUserId: '',
				isBj: true,

			}
		},
		onLoad(option) {
			if (option.helpOrderId) {
				this.helpOrderId = option.helpOrderId
				this.getDetail()
			}
			this.getRenZheng()
			this.getUserInfo()
		},
		onShow() {
			this.myUserId = uni.getStorageSync('userId')
		},
		methods: {
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.isSafetyMoney = res.data.isSafetyMoney
					}
				});
			},
			// 弹框确认事件
			clickItem() {
				if (this.isIndex == 1) { //关闭弹框
					this.show = false
				} else if (this.isIndex == 2) { //跳转实名认证
					this.show = false
					uni.navigateTo({
						url: '/my/renzheng/index'
					})
				} else if (this.isIndex == 3) { //缴纳保证金
					this.show = false
					uni.navigateTo({
						url: '/my/wallet/baozhengjin'
					})
				}
			},
			getDetail() {
				let userId = uni.getStorageSync('userId')
				let data = {
					helpOrderId: this.helpOrderId,
					userId: userId
				}
				this.$Request.getT('/app/help/selectHelpOrderDetails', data).then(res => {
					if (res.code === 0) {
						this.orderInfo = res.data
						if (res.data.biddingList.length != 0) {
							res.data.biddingList.forEach(d => {
								if (d.userId == userId) {
									this.isBj = false
									return
								}
							})
						}

					}
				});
			},
			// 联系用户
			goMsg(ind) { //1 电话  2私信
				if (this.orderInfo.status == 2 || this.orderInfo.status == 3) {

				} else {
					this.content = '接单后才能联系发布人'
					this.showCancel = false
					this.confirm = '好的'
					this.isIndex = 1
					this.show = true

				}
			},
			openShow(index) { //1 接单
				if (this.isRz == 0) {
					this.content = '您还未实名认证，请先去实名认证'
					this.showCancel = true
					this.isIndex = 2
					this.confirm = '去认证'
					this.show = true
					return
				}
				if (this.isRz == 1) {
					this.content = '实名认证审核中'
					this.showCancel = false
					this.isIndex = 2
					this.confirm = '去查看'
					this.show = true
					return
				}
				if (this.isRz == 3) {
					this.content = '实名认证被拒绝，请先去实名认证'
					this.showCancel = true
					this.isIndex = 2
					this.confirm = '去认证'
					this.show = true

					return
				}
				if (this.isSafetyMoney != 1) {
					this.content = '您还未缴纳保证金，请先去缴纳保证金'
					this.showCancel = false
					this.isIndex = 3
					this.confirm = '去缴纳'
					this.show = true

					return
				}

				if (index == 1) {
					this.jiedan()
				} else {
					this.showBj = true
				}
				// this.content = '接单后才能联系发布人'
			},

			// 接单
			jiedan() {
				uni.showLoading({
					title: '接单中...'
				})
				let data = {
					orderId: this.helpOrderId,
				}
				this.$Request.postJson('/app/help/saveHelpTake', data).then(res => {
					if (res.code === 0) {
						uni.showToast({
							title: '接单成功',
							icon: 'none'
						})
						uni.setStorageSync('current', 1)
						setTimeout(function() {
							uni.switchTab({
								url: '/pages/order/index'
							})
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.hideLoading()
				});
			},
			offerBaojia() {
				let that = this
				if (!that.offerMoney) {
					uni.showToast({
						title: '请输入报价金额',
						icon: 'none'
					})
					return
				}
				if (that.offerMoney <= 0) {
					uni.showToast({
						title: '报价金额不能低于0元',
						icon: 'none'
					})
					return
				}
				if (that.offerMoney < that.orderInfo.money) {
					uni.showToast({
						title: '报价金额不能低于'+that.orderInfo.money+'元',
						icon: 'none'
					})
					return
				}
				that.show = false
				uni.showLoading({
					title: '报价中...'
				})
				let data = {
					id: that.helpOrderId,
					offerMoney: that.offerMoney,
					userType: 3
				}
				that.$Request.post("/app/help/offerOrder", data).then(res => {
					if (res.code == 0) {
						that.offerMoney = ''
						uni.showToast({
							title: '报价成功'
						})
						uni.setStorageSync('current', 1)
						setTimeout(function() {
							uni.redirectTo({
								url: '/my/order/baojia'
							})
						}, 1000)
					} else {
						that.offerMoney = ''
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					uni.hideLoading()
				});
			},
			// 认证数据
			getRenZheng() {
				let classify
				this.$Request.get("/app/userCertification/queryInsert").then(res => {
					console.log(res)
					if (res.code == 0) {
						if (res.data == null) {
							this.isRz = 0
							uni.setStorageSync("isRz", this.isRz)
						} else if (res.data.status == 0) {
							this.isRz = 1
							uni.setStorageSync("isRz", this.isRz)
						} else if (res.data.status == 1) {
							this.isRz = 2
							uni.setStorageSync("isRz", this.isRz)
						} else if (res.data.status == 2) {
							this.isRz = 3
							uni.setStorageSync("isRz", this.isRz)
						}
					}
				});
			},
		},

	}
</script>

<style lang="scss">
	page {
		background: #F2F2F7;
	}

	.box {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;

		.boxTitle {
			font-weight: bold;
			font-size: 32rpx;
			color: #1F1F1F;
		}

		.boxTit {
			font-size: 26rpx;
			color: #333333;
			margin-top: 10rpx;
		}

		.boxPrice {
			font-family: Source Han Sans CN;
			font-weight: 800;
			font-size: 38rpx;
			color: #FF7049;
			margin-top: 15rpx;
		}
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
		}
	}

	.bosxInfo {
		display: flex;
		justify-content: space-between;
		margin-top: 30rpx;

		.jticon {
			width: 70rpx;
			height: 16rpx;

			image {
				width: 70rpx;
				height: 16rpx;
			}
		}

		.boxInfo_Item {
			text-align: center;

			image {
				width: 40rpx;
				height: 42rpx;
			}

			.boxInfo_ItemTit {
				 
				font-weight: 500;
				font-size: 22rpx;
				color: #333333;
			}
		}
	}

	.taber {
		background: #FFFFFF;
		padding: 15rpx 30rpx;
		display: flex;
		justify-content: space-between;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;


		.taber_Icon {
			 
			font-weight: 500;
			font-size: 24rpx;
			color: #242424;
			text-align: center;

			image {
				width: 48rpx;
				height: 48rpx;
			}
		}

		.taber_btn {
			flex: 1;
			// width: 438rpx;
			height: 90rpx;
			background: #02C87D;
			border-radius: 45rpx;
			 
			font-weight: bold;
			font-size: 32rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}

	.popup {
		width: 440rpx;
		// height: 280rpx;
		background: linear-gradient(175deg, #E7FFF6 0%, #FFFFFF 100%);
		border-radius: 32rpx;

		.popupTitle {
			 
			font-weight: bold;
			font-size: 30rpx;
			color: #1F1F1F;
			text-align: center;
			padding-top: 30rpx;
		}

		.popupTit {
			 
			font-weight: 500;
			font-size: 28rpx;
			color: #1F1F1F;
			padding: 30rpx 40rpx;
			text-align: center;
		}

		.popupLine {
			width: 100%;
			height: 1rpx;
			background: #F2F2F2;
		}

		.popupBot {
			display: flex;
			align-items: center;

			height: 76rpx;

			.popupBot_qx {
				 
				font-weight: 500;
				font-size: 26rpx;
				color: #999999;
				flex: 1;
				text-align: center;
			}

			.popupBot_sure {
				 
				font-weight: 500;
				font-size: 26rpx;
				color: #02C87D;
				flex: 1;
				text-align: center;
			}
		}
	}

	.btn1 {
		width: 100%;
		height: 90rpx;
		background: #02C87D;
		border-radius: 45rpx;
		 
		font-weight: bold;
		font-size: 32rpx;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
		margin-top: 30rpx;
	}
</style>