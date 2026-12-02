<template>
	<view class="">
		<u-navbar title="我的钱包" :background="background" title-color="#FFFFFF" back-icon-color="#FFFFFF"
			:border-bottom="false"></u-navbar>

		<view class="bgColor">
			<image src="/my/static/qbbg.png" mode="widthFix"></image>
		</view>

		<view class="qbbox">
			<view class="qbbox_title">我的资产(元)</view>
			<view class="qbbox_num"><text>￥</text>{{money?money:'0'}}</view>

			<view class="qbbox_btn">
				<view class="qbbox_btntx" @click="goQianbao(2)">提现</view>
				<view class="qbbox_btncz" @click="goQianbao(1)">充值</view>
			</view>
		</view>

		<view class="box">
			<view class="boxItm" @click="goNav('/my/wallet/mymoneydetail')">
				<image src="/my/static/qbmx.png"></image>
				<view class="boxItmTit">钱包明细</view>
				<u-icon name="arrow-right" color="#999999" size="28"></u-icon>
			</view>
			<view class="boxItm padding-tb-xl" @click="goNav('/my/wallet/zhifubao')">
				<image src="/my/static/txzh.png"></image>
				<view class="boxItmTit">提现账号</view>
				<u-icon name="arrow-right" color="#999999" size="28"></u-icon>
			</view>
			<view class="boxItm" @click="goNav('/my/wallet/cashList')">
				<image src="/my/static/txjl.png"></image>
				<view class="boxItmTit">提现记录</view>
				<u-icon name="arrow-right" color="#999999" size="28"></u-icon>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				money: 0,
				background: {
					backgroundColor: "transparent",
				},
			}
		},
		onLoad() {
			this.getMoney()
		},
		onShow() {

		},
		methods: {
			// 我的余额
			getMoney() {
				this.$Request.get("/app/userMoney/selectMyMoney").then(res => {
					if (res.code == 0 && res.data) {
						console.log(res.data.money)
						this.money = res.data.money
					}
				});
			},
			goQianbao(index) {
				uni.navigateTo({
					url: '/my/wallet/index?index=' + index
				})
			},
			goNav(url) {
				uni.navigateTo({
					url
				})
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #F6FAFF;
	}

	.bgColor {
		width: 100%;
		height: 300rpx;
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		z-index: 9;

		image {
			width: 100%;
			height: 100%;
		}
	}

	.qbbox {
		height: 358rpx;
		background: #FFFFFF;
		margin: 20rpx 30rpx;
		padding: 30rpx;
		position: relative;
		z-index: 999;
		border-radius: 26rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-direction: column;

		.qbbox_title {
			 
			font-weight: 500;
			font-size: 30rpx;
			color: #101010;
		}

		.qbbox_num {
			font-family: Adobe Heiti Std;
			font-weight: bold;
			font-size: 80rpx;
			color: #0A0A0A;
			padding: 20rpx 0;

			text {
				font-size: 50rpx;
			}
		}

		.qbbox_btn {
			display: flex;

			.qbbox_btntx {
				width: 160rpx;
				height: 70rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				border: 1px solid #00C557;
				color: #00C557;
				border-radius: 55rpx;
				margin-right: 15rpx;
			}

			.qbbox_btncz {
				width: 160rpx;
				height: 70rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				background: #00C557;
				color: #FFFFFF;
				border-radius: 55rpx;
				margin-left: 15rpx;
			}
		}
	}

	.box {
		background: #FFFFFF;
		border-radius: 24rpx;
		padding: 30rpx;
		margin: 20rpx 30rpx;

		.boxItm {
			display: flex;
			align-items: center;

			image {
				width: 48rpx;
				height: 48rpx;
			}

			.boxItmTit {
				flex: 1;
				margin-left: 20rpx;
				 
				font-weight: 500;
				font-size: 32rpx;
				color: #333333;
			}
		}
	}
</style>