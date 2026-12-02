<template>
	<view class="">
		<view class="help_send">
			<view class="novbox">
				<view class="novboxItem">
					<view class="novboxItem_title">接单模式</view>
					<view class="novboxItem_info">
						报价
						<image src="../static/hright.png"></image>
					</view>
				</view>
				<view class="novboxItem" style="border-bottom: none;">
					<view class="novboxItem_title">剪辑类型</view>
					<view class="novboxItem_info" @click="gofuwu()">
						{{classifyTitle}}
						<text class="margin-left-xs" v-if="classifyName">
							/ {{classifyName}}
						</text>
						<image src="../static/hright.png"></image>
					</view>
				</view>
			</view>

			<view class="novbox">
				<view class="novboxItem">
					<view class="novboxItem_title">剪辑标题</view>
					<view class="novboxItem_info">
						<u-input v-model="videoTitle" input-align="right" placeholder="输入标题" />
					</view>
				</view>
				<view class="novboxItem" v-if="type==1">
					<view class="novboxItem_title">视频时长</view>
					<view class="novboxItem_info">
						<u-input v-model="videoDuration" input-align="right" placeholder="例：20秒/5分钟" />
					</view>
				</view>
				<view class="novboxItem">
					<view class="novboxItem_title">交付时间</view>
					<view class="novboxItem_info" @click="showdata = true">
						<view v-if="deliveryTime">{{deliveryTime}}</view>
						<view v-else style="color: #c0c4cc;">选择交付时间</view>
						<image src="../static/hright.png"></image>
					</view>
				</view>
				<view class="novboxItem" style="border-bottom: none;">
					<view class="novboxItem_title">期望价格</view>
					<view class="novboxItem_info">
						<u-input v-model="price" input-align="right" placeholder="请设置期望价格" />
						<view class="tit">元</view>
					</view>
				</view>
			</view>
		</view>

		<view class="novRemk ">
			<view class="novRemk_title">需求描述</view>
			<view class="novRemk_info">
				<u-input v-model="content" type="textarea" height="200" placeholder="请您具体描述一下您需要服务的内容"
					:clearable="false" maxlength="100" placeholder-style="color:#8C8C8C;font-size:26rpx" />
			</view>
		</view>


		<view class="taber">
			<view class="taberBtn" @click="orderPay()">提交订单</view>
		</view>


		<u-popup v-model="showdata" mode="bottom">
			<view>
				<scroll-view scroll-y="true">
					<itsCalendar :sta_num="0" :dayIndex="dayIndex" :hostIndex="hostIndex" :hostAll="hostAll"
						:end_num="24" :int_num="msTimeDate" :msTimeList="msTimeList" @getTime="TimeData">
					</itsCalendar>
				</scroll-view>
			</view>
		</u-popup>


	</view>
</template>

<script>
	import configdata from '@/common/config.js';
	import itsCalendar from '../components/its-calendar/its-calendar.vue';
	export default {
		components: {
			itsCalendar
		},
		data() {
			return {
				classifyTitle: '',
				classifyName: '',
				classifyId: '',
				money: 0,
				commission: 0,
				taskType: 3, //'1悬赏 2报价 3一口价'
				videoTitle: '', //视频标题
				videoDuration: '', //视频时长
				deliveryTime: '', //交付时间
				price: '', //报价金额
				content: '', //需求描述

				showdata: false,
				msTimeDate: 0,
				msTimeList: [],
				dayIndex: 0,
				hostIndex: '',
				hostAll: {},
				type: '', //类型 1视频 2图片


			}
		},
		onLoad(option) {
			if (this.$queue.getData('msTimeDate')) {
				this.msTimeDate = parseInt(this.$queue.getData('msTimeDate'));
			} else {
				this.msTimeDate = 60;
			}

			if (option.classifyTitle) {
				this.classifyTitle = option.classifyTitle
			}
			if (option.classifyName) {
				this.classifyName = option.classifyName
			}
			if (option.classifyId) {
				this.classifyId = option.classifyId
			}
			if (option.money) {
				this.money = option.money
				this.commission = option.money
			}
			if (option.type) {
				this.type = option.type
			}

		},
		onShow() {

		},
		methods: {
			// 选择时间
			TimeData(e) {
				// console.log(e, e.days)
				var date = new Date();
				var year = date.getFullYear();
				this.dayIndex = e.dayIndex
				this.hostIndex = e.timeStamp
				this.hostAll = e.hostAll
				this.deliveryTime = year + '-' + e.days + ' ' + e.hours
				this.showdata = false
			},
			orderPay() {

				if (!this.videoTitle) {
					uni.showToast({
						title: '请输入视频标题',
						icon: 'none',
						duration: 1000
					})
					return
				}
				if (this.type == 1) {
					if (!this.videoDuration) {
						uni.showToast({
							title: '请输入视频时长',
							icon: 'none',
							duration: 1000
						})
						return
					}
				}

				if (!this.deliveryTime) {
					uni.showToast({
						title: '请选择交付时间 ',
						icon: 'none',
						duration: 1000
					})
					return
				}
				if (!this.price) {
					uni.showToast({
						title: '请设置期望价格 ',
						icon: 'none',
						duration: 1000
					})
					return
				}

				if (!this.content) {
					uni.showToast({
						title: '请填写您要服务的具体要求',
						icon: 'none',
						duration: 1000
					})
					return
				}
				console.log(Number(this.price)<Number(this.money),Number(this.price),Number(this.money))
				if(Number(this.price)<Number(this.money)){
					uni.showToast({
						title: "期望金额不能低于"+this.money+'元',
						mask: false,
						duration: 1500,
						icon: "none"
					});
					return
				}
				if (this.$queue.getChatSearchKeys(this.content)) {
					uni.showToast({
						title: "输入内容带有非法关键字请重新输入",
						mask: false,
						duration: 1500,
						icon: "none"
					});

					return;
				}
				
				
				let that = this;
				//classify  1app  2公众号 3小程序
				let classify = 1;
				// #ifdef H5
				classify = 2;
				// #endif
				// #ifdef MP-WEIXIN
				classify = 3;
				// #endif
				let data = {
					taskType: 2, //任务类型 1悬赏 2竞价 3一口价
					classify: classify,
					videoTitle: that.videoTitle, //视频标题
					content: that.content, //需求描述
					deliveryTime: that.deliveryTime, //交付时间
					commission: that.price,
					fixedClassifyId: that.classifyId,
					videoDuration: that.videoDuration,
					type: that.type
				}
				that.$queue.showLoading('提交中...')
				that.$Request.postJson("/app/help/saveHelpOrder", data).then(ret => {
					if (ret.code == 0) {
						uni.showToast({
							title: '发布成功',
							icon: 'none'
						})
						setTimeout(function() {
							uni.hideLoading();
							uni.switchTab({
								url: '/pages/order/index'
							})
						}, 1000)
					} else {
						uni.hideLoading();
						uni.showToast({
							title: ret.msg,
							icon: 'none'
						})
					}
				})
			},
		}
	}
</script>

<style lang="scss">
	page {
		background: #F5F5F5;
	}

	.help_send {
		background: linear-gradient(0deg, #F5F5F5 30%, #D6FFEB 100%);
		padding: 30rpx 30rpx 0;
	}

	.novbox {
		background: #FFFFFF;
		border-radius: 24rpx;
		padding: 0 30rpx;
		margin-top: 20rpx;

		.novboxItem {
			display: flex;
			align-items: center;
			justify-content: space-between;
			border-bottom: 1px solid #F2F2F2;
			padding: 30rpx 0;

			.novboxItem_title {
				 
				font-weight: bold;
				font-size: 30rpx;
				color: #0D0D0D;
			}

			.novboxItem_info {
				display: flex;
				align-items: center;

				image {
					width: 14rpx;
					height: 24rpx;
					margin-left: 10rpx;
				}

				.tit {
					 
					font-weight: bold;
					font-size: 30rpx;
					color: #0D0D0D;
					margin-left: 10rpx;
				}
			}
		}

	}



	.novRemk {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;

		.novRemk_title {
			 
			font-weight: bold;
			font-size: 30rpx;
			color: #0D0D0D;
		}

		.novRemk_info {}

		.novRemk_infopla {
			 
			font-weight: 400;
			font-size: 26rpx;
			color: #666666;
		}
	}

	.taber {
		// background: #FFFFFF;
		padding: 20rpx 30rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;

		.taberPrice {

			 
			font-weight: 800;
			font-size: 32rpx;
			color: #333333;

			text {
				font-size: 40rpx;
				color: #F1413D;
			}
		}

		.taberBtn {
			width: 100%;
			height: 100rpx;
			background: #02C87D;
			border-radius: 24rpx;
			 
			font-weight: 500;
			font-size: 28rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}
</style>