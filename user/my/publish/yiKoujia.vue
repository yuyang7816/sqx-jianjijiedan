<template>
	<view class="">
		<view class="help_send">
			<view class="novbox">
				<view class="novboxItem">
					<view class="novboxItem_title">接单模式</view>
					<view class="novboxItem_info">
						一口价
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
					<view class="novboxItem_title">剪辑时长</view>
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
			<view class="taberPrice">
				合计
				<text style="font-size: 28rpx;">￥</text><text>{{money}}</text>
			</view>
			<view class="taberBtn" @click="orderPay()">发布并支付</view>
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

		<u-popup v-model="showPay" mode="bottom" border-radius="14" :closeable="true">
			<view
				style="width: 100%;text-align: center;font-size:38rpx;font-weight: bold;margin-top:15rpx;margin-bottom: 80rpx;">
				选择支付方式
			</view>
			<view style="display: flex;height: 100upx;align-items: center;padding: 20upx 30rpx;"
				v-for="(item,index) in openLists" :key='index'>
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
			<view
				style="width: 690rpx;height: 80rpx;background:#02C87D;color:#FFFFFF;text-align: center;line-height: 80rpx;border-radius: 50rpx;margin: 30rpx;"
				@tap="pay()">确认支付</view>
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

				showPay: false,
				openWay: 0,
				openLists: [],
				type: '', //类型 1视频 2图片
				isVIP: false,
				VipRate: 0

			}
		},
		onLoad(option) {
			if (this.$queue.getData('msTimeDate')) {
				this.msTimeDate = parseInt(this.$queue.getData('msTimeDate'));
			} else {
				this.msTimeDate = 60;
			}

			// 会员折扣	853
			this.$Request.get('/app/common/type/853').then(res => {
				if (res.code == 0) {
					this.VipRate = res.data.value
				}
			});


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
				this.commission = option.money


			}
			if (option.type) {
				this.type = option.type
			}

			// #ifdef APP-PLUS
			this.openLists = [{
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
			this.openLists = [{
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

			//公众号是否自动登录  237
			this.$Request.get('/app/common/type/237').then(res => {
				if (res.data && res.data.value && res.data.value == '是') {
					let ua = navigator.userAgent.toLowerCase();
					if (ua.indexOf('micromessenger') !== -1) {
						this.openLists = [{
							image: '../../static/images/my/zhifubao.png',
							text: '支付宝',
							id: 1
						}, {
							image: '../../static/images/my/icon_weixin.png',
							text: '微信',
							id: 2
						}, {
							image: '../../static/images/lingqian.png',
							text: '零钱',
							id: 3
						}];
						this.openWay = 2;
					} else {
						this.openLists = [{
							image: '../../static/images/zhifubao.png',
							text: '支付宝',
							id: 1
						}, {
							image: '../../static/images/lingqian.png',
							text: '零钱',
							id: 3
						}];
						this.openWay = 1;
					}
				} else {
					this.openLists = [{
						image: '../../static/images/zhifubao.png',
						text: '支付宝',
						id: 1
					}, {
						image: '../../static/images/lingqian.png',
						text: '零钱',
						id: 3
					}];
					this.openWay = 1;
				}
			})
			// #endif
		},
		onShow() {
			this.getVipTime()
		},
		methods: {
			/* 获取会员信息 */
			getVipTime() {
				this.$Request.get("/app/UserVip/selectUserVip").then(res => {
					if (res.code == 0 && res.data && res.data.isVip == 1) {
						this.isVIP = true
						this.money = parseFloat(this.commission * this.VipRate).toFixed(2)
					} else {
						this.isVIP = false
						this.money = this.commission
					}

				});
			},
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

				if (!this.content) {
					uni.showToast({
						title: '请填写您要服务的具体要求',
						icon: 'none',
						duration: 1000
					})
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
				this.showPay = true
			},
			selectWay: function(id) {
				this.openWay = id;
			},
			pay() {

				if (this.paySel) {
					return;
				}
				let that = this;
				that.paySel = true;
				//classify  1app  2公众号 3小程序
				let classify = 1;
				// #ifdef H5
				classify = 2;
				// #endif
				// #ifdef MP-WEIXIN
				classify = 3;
				// #endif
				that.showPay = false;

				let datas = {
					taskType: 3, //任务类型 1悬赏 2竞价 3一口价
					classify: classify,
					videoTitle: that.videoTitle, //视频标题
					content: that.content, //需求描述
					deliveryTime: that.deliveryTime, //交付时间
					commission: that.money,
					fixedClassifyId: that.classifyId,
					videoDuration: that.videoDuration,
					type: that.type
				}
				let urlName = ''
				if (that.helpServiceId) {
					urlName = '/app/help/saveHelpServiceOrder'
					datas.helpServiceId = that.helpServiceId
				} else {
					urlName = '/app/help/saveHelpOrder'
				}
				that.$Request.postJson(urlName, datas).then(ret => {
					if (ret.code == 0) {
						let orderId = ret.data.id
						if (that.openWay == 2) {
							uni.showModal({
								title: '付款提示',
								content: '确认支付' + that.money + '元吗?',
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
						} else if (that.openWay == 1) {
							uni.showModal({
								title: '付款提示',
								content: '确认支付' + that.money + '元吗?',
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
								content: '确认支付' + that.money + '元吗?',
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
					} else {
						that.paySel = false;
						uni.showToast({
							title: ret.msg,
							icon: 'none'
						})
					}
				})

			},
			callPay: function(response, orderId) {
				if (typeof WeixinJSBridge === "undefined") {
					if (document.addEventListener) {
						document.addEventListener('WeixinJSBridgeReady', this.onBridgeReady(response, orderId), false);
					} else if (document.attachEvent) {
						document.attachEvent('WeixinJSBridgeReady', this.onBridgeReady(response, orderId));
						document.attachEvent('onWeixinJSBridgeReady', this.onBridgeReady(response, orderId));
					}
				} else {
					this.onBridgeReady(response, orderId);
				}
			},
			onBridgeReady: function(response, orderId) {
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
							// 使用以上方式判断前端返回,微信团队郑重提示：
							//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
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
							uni.hideLoading();
							setTimeout(() => {
								uni.switchTab({
									url: '/pages/order/index'
								})
							}, 1000)
						}
						WeixinJSBridge.log(response.err_msg);
					}
				);
			},
			setPayment(name, order, orderId) {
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
							uni.switchTab({
								url: '/pages/order/index'
							})
						}, 1000)
					},
					fail: function(err) {
						that.paySel = false;
						uni.hideLoading();
						setTimeout(() => {
							uni.switchTab({
								url: '/pages/order/index'
							})
						}, 1000)
					}
				});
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
		background: #FFFFFF;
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
			width: 260rpx;
			height: 78rpx;
			background: #02C87D;
			border-radius: 39rpx;
			 
			font-weight: 500;
			font-size: 28rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}
</style>