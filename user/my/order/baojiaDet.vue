<template>
	<view style="padding-bottom: 180upx;">
		<view class="box">
			<view class="boxTitle">{{orderInfo.videoTitle}}</view>
			<view class="boxTit" v-if="orderInfo.videoDuration">视频时长：{{orderInfo.videoDuration}}</view>
			<view class="boxTit">交付时间：{{orderInfo.deliveryTime}}</view>
<view class="boxTit" v-if="orderInfo.taskType==2">期望金额：￥{{orderInfo.money}}</view>
			<view class="boxPrice" v-if="orderInfo.taskType==2">报价</view>
			<view class="boxPrice" v-if="orderInfo.taskType==3">￥{{orderInfo.commission}}</view>
		</view>

		<view class="boxInfo" v-if="orderInfo.biddingList&&orderInfo.biddingList.length!=0">
			<view class="boxItem" v-for="(item,index) in orderInfo.biddingList" :key="index">
				<image :src="item.avatar?item.avatar:'/static/logo.png'"></image>
				<view class="boxItem_Title">{{item.userName}}</view>
				<view class="boxItem_Tit">已报价<text>￥{{item.riderMoney}}</text></view>
			</view>
		</view>

		<view class="box" v-if="orderInfo.helpTake">
			<view class="info">
				<view class="infoUser">
					<image :src="orderInfo.user?orderInfo.user.avatar:'/static/logo.png'"></image>
					{{orderInfo.user.userName}}
				</view>
				<view class="btnMsg" @click="bindphone(orderInfo.user.phone)"
					v-if="orderInfo.status==2||orderInfo.status==3">联系TA</view>
			</view>
		
		</view>
		
		<view class="box">
			<view class="boxTitle">需求描述</view>
			<view class="boxTit">{{orderInfo.content}}</view>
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

		<view class="tbabtn" v-if="biddingList.length!=0&&biddingList.status==0">
			<view class="btnh" @click.stop="cancelOrder()" v-if="biddingList.status==0">取消报价</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				helpOrderId: '',
				orderInfo: {},
				biddingList: {}

			}

		},
		onLoad(option) {
			console.log(option)
			this.helpOrderId = option.id
			if (this.helpOrderId) {
				this.getorderDet()
			}
		},
		methods: {
			// 复制订单编号
			copyOrder(order) {
				let that = this;
				uni.setClipboardData({
					data: order,
					success: function() {
						that.$queue.showToast('复制成功')
					}
				})
			},
			// 拨打电话
			bindphone(phone) {
				uni.makePhoneCall({
					phoneNumber: phone //仅为示例
				});
			},
			getorderDet() {
				this.$queue.showLoading("加载中...");

				let data = {
					helpOrderId: this.helpOrderId,
					userId: uni.getStorageSync('userId'),
				}
				this.$Request.get("/app/help/selectHelpOrderDetails", data).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						this.orderInfo = res.data

						if (res.data.biddingList && res.data.biddingList.length != 0) {
							this.biddingList = res.data.biddingList[0]
						}
					}
				});
			},
			// 取消订单
			cancelOrder(e) {
				let that = this
				uni.showModal({
					title: '提示',
					content: '确定取消报价吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								id: that.orderInfo.biddingList[0].biddingId
							}
							that.$Request.post('/app/help/endBidding', data).then(res => {
								if (res.code == 0) {
									uni.navigateBack()
								}
							})
						}
					},
				})
			},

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
		 
		font-weight: 500;
		font-size: 28rpx;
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
			font-size: 26rpx;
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
		margin: 30rpx;
	}

	.btnh {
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
		margin-top: 60rpx;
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
</style>