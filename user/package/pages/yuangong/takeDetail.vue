<template>
	<view style="padding-bottom: 180upx;">

		<view class="bg margin-lr radius margin-top-sm flex padding">
			<image :src="orderList.fixedClassImg" style="width: 149upx;height: 149upx;border-radius: 8upx;"></image>
			<view class="margin-left-sm  ">
				<view class="flex align-center justify-between text-lg text-bold " style="width: 470upx;">
					<view class="  ">{{orderList.serviceName}}</view>
					<view style="color: #02C87D;" v-if="orderList.taskType==1">悬赏任务￥
						<text v-if="orderList.paySumMoney">{{orderList.sumRateMoney}}</text>
						<text v-else>{{orderList.rateMoney}}</text>
					</view>
					<view style="color: #02C87D;" v-if="orderList.taskType==2">报价任务￥
						<text v-if="orderList.paySumMoney">{{orderList.sumRateMoney}}</text>
						<text v-else>{{orderList.rateMoney}}</text>
					</view>
					<view style="color: #02C87D;" v-if="orderList.taskType==3">一口价任务￥
						<text v-if="orderList.paySumMoney">{{orderList.sumRateMoney}}</text>
						<text v-else>{{orderList.rateMoney}}</text>
					</view>
				</view>
				<view class="margin-tb-xs" style="color: #999999;">{{orderList.fixedClassifyName}}</view>
				<view>上门时间：{{orderList.deliveryTime}}</view>
			</view>
		</view>

		<view class="bg margin-lr radius margin-top-sm padding">
			<view>服务内容</view>
			<view class="margin-top">{{orderList.content}}</view>
			<view class="flex flex-wrap">
				<view v-for="(ite,ind) in orderList.image" :key="ind" class="margin-top margin-right-sm"
					@click="saveImg(orderList.image,ind)">
					<image :src="ite" style="width: 160upx; height: 160upx;border-radius: 5upx;"></image>
				</view>
			</view>
		</view>

		<view class="flex align-center justify-between bg margin padding radius">
			<view>
				<view class="text-lg text-bold margin-bottom-xs flex align-center">{{orderList.name}}
					<view @click="bindphone(orderList.phone)">
						{{orderList.mobie}}
						<u-icon name="phone"></u-icon>
					</view>
				</view>
				<view style="color: #999999;"
					@tap="bindGps(orderList.latitude,orderList.longitude,orderList.detailsAddress)">
					{{orderList.detailsAddress}}
				</view>
			</view>
			<image src="../../../static/images/index/right.png" style="width: 15upx;height: 28upx;"></image>
		</view>

		<view class="bg margin-lr radius margin-top-sm padding">
			<view class="flex ">
				<view>联系发单人</view>
				<!-- <view style="color: #02C87D;text-align: right;">{{orderList.createTime}}</view> -->
			</view>
			<view class="flex margin-top-sm">
				<view v-if="orderList.user">
					<image :src="orderList.user.avatar?orderList.user.avatar:'../../../static/logo.png'"
						style="width: 88upx;height: 88upx;border-radius: 50upx;"></image>
				</view>
				<view class="margin-left-xs" style="width: 100%;" v-if="orderList.user">
					<view>{{orderList.user.userName}}</view>
					<view class="flex align-center justify-between">
						<view class="wensheng text-cut"
							@tap="bindGps(orderList.latitude,orderList.longitude,orderList.detailsAddress)">
							{{orderList.detailsAddress}}
							<u-icon name="map"></u-icon>
						</view>
						<view class="flex align-center">
							<view @click="goMsg(orderList.user.userId,orderList.user.userName)">
								<image src="../static/xiaoxi.png" style="width: 60upx;height: 60upx;"></image>
							</view>
							<view @click="bindphone(orderList.user.phone)">
								<image src="../static/phone.png" style="width: 60upx;height: 60upx;margin-left: 25upx;">
								</image>
							</view>
						</view>
						<!-- <view class="lianxi" @click="bindphone(orderList.phone)">联系TA</view> -->
						<!-- <view class="lianxi" @click="goMsg(orderList.user.userId,orderList.user.userName)">联系TA</view> -->
					</view>
				</view>
			</view>
		</view>

		<view class="bg padding radius margin-top margin-lr" v-if="orderList.status==3||orderList.status==4">
			<view class="text-lg text-bold margin-bottom">服务前照片</view>
			<view class="flex flex-wrap justify-between">
				<view class="flex margin-bottom-sm"
					style="width: 48%;height: 200rpx;margin-right: 5rpx;position: relative;"
					v-for="(image,index) in orderList.helpTake.startTaskImg" :key="index"
					@click="saveImg(orderList.helpTake.startTaskImg,index)">
					<image :src="image" style="width: 100%;height: 100%;border-radius: 10upx;" mode="aspectFill">
					</image>
				</view>
			</view>
		</view>
		<view class="bg padding radius margin-top margin-lr" v-if="orderList.status==4">
			<view class="text-lg text-bold margin-bottom">服务后照片</view>
			<view class="flex flex-wrap justify-between">
				<view class="flex margin-bottom-sm"
					style="width: 48%;height: 200rpx;margin-right: 5rpx;position: relative;"
					v-for="(image,index) in orderList.helpTake.endTaskImg" :key="index"
					@click="saveImg( orderList.helpTake.endTaskImg,index)">
					<image :src="image" style="width: 100%;height: 100%;border-radius: 10upx;" mode="aspectFill">
					</image>
				</view>
			</view>
		</view>

		<view class="bg padding radius margin-top margin-lr" v-if="orderList.status==3">
			<view class="text-lg text-bold margin-bottom">服务后照片</view>
			<view class="flex flex-wrap">
				<view v-if="endImgs.length">
					<view class="flex margin-right-sm flex-wrap">
						<view class="flex" style="width: 200rpx;height: 200rpx;margin-right: 5rpx;position: relative;"
							v-for="(image,index) in endImgs" :key="index">
							<image :src="image" style="width: 100%;height: 100%;"></image>
							<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;"
								@click="removeImg(index,2)">
								<u-icon name="close-circle-fill" color="#2979ff" size="50rpx"></u-icon>
							</view>
						</view>
					</view>
				</view>
				<view class="flex align-center justify-center padding-tb "
					style="background: #f5f5f5;width: 200rpx;height: 200rpx;">
					<view class="text-center" @click="addImage(2)">
						<image src="../static/photo.png" style="width:60upx;height: 50upx;"></image>
						<view class="text-sm">上传照片</view>
					</view>
				</view>
			</view>
		</view>
		<view class="bg padding radius margin-top margin-lr" v-if="orderList.status==2">
			<view class="text-lg text-bold margin-bottom">服务前照片</view>
			<view class="flex flex-wrap">
				<view v-if="startImgs.length">
					<view class="flex margin-right-sm flex-wrap">
						<view class="flex" style="width: 200rpx;height: 200rpx;margin-right: 5rpx;position: relative;"
							v-for="(image,index) in startImgs" :key="index">
							<image :src="image" style="width: 100%;height: 100%;"></image>
							<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;"
								@click="removeImg(index,1)">
								<u-icon name="close-circle-fill" color="#2979ff" size="50rpx"></u-icon>
							</view>

						</view>
					</view>
				</view>
				<view class="flex align-center justify-center padding-tb "
					style="background: #f5f5f5;width: 200rpx;height: 200rpx;">
					<view class="text-center" @click="addImage(1)">
						<image src="../static/photo.png" style="width:60upx;height: 50upx;"></image>
						<view class="text-sm">上传照片</view>
					</view>
				</view>
			</view>
		</view>


		<view class="bg margin-lr radius margin-top-sm padding">
			<view class="text-lg text-bold">订单信息</view>
			<!-- <view class="flex justify-between align-center margin-top">
				<view>订单类型</view>
				<view>{{orderList.serviceName}}</view>
			</view> -->
			<view class="flex justify-between margin-top-lg" v-if="orderList.refundSumMoney">
				<view class="text-bold" style="width: 140upx;">退款总金额 </view>
				<view  class="text-white">{{orderList.refundSumMoney}}元</view>
			</view>
			<view class="flex justify-between margin-top-lg" v-if="orderList.paySumMoney">
				<view class="text-bold" style="width: 140upx;">支付总金额 </view>
				<view  class="text-white">{{orderList.sumRateMoney}}元</view>
			</view>
			
			<view class="flex justify-between align-center margin-top">
				<view>下单时间</view>
				<view>{{orderList.createTime}}</view>
			</view>
			<view class="flex justify-between align-center margin-top">
				<view>订单编号</view>
				<view @click="copyOrder(orderList.orderNo)">{{orderList.orderNo}}
					<u-icon name="order"></u-icon>
				</view>
			</view>
		</view>
		<view class="tabber" v-if="orderList.status ==2||orderList.status ==3">
			<view class="btn2 margin-right" @click.stop="openCode(orderList)" v-if="orderList.status ==3">完成服务</view>
			<view class="btn2" @click.stop="tkMoney= true" v-if="orderList.status ==3">退款</view>
			<!-- <view class="btn2" @click.stop="openCode(orderList)" v-if="orderList.status ==4">输入确认码</view> -->

			<view class="btn1 margin-right" @click.stop="cancelOrder(orderList)" v-if="orderList.status ==2">取消订单</view>
			<view class="btn2" @click.stop="cancelOrder1(orderList)" v-if="orderList.status ==2">开始服务</view>
		</view>
		<u-popup v-model="show" mode="center" width="500rpx" height="190px" border-radius="14" :closeable="true">
			<view class="padding-lr" style="margin-top: 30upx;">
				<view class="text-lg text-bold margin-bottom">确认码</view>
				<view class=" padding-lr-sm" style="background: #F5F5F5;">
					<u-input v-model="codes" type="number" placeholder="请输入确认码" @confirm="change()" />
					<!-- <input type="number" v-memo="code" placeholder="请输入确认码"/> -->
				</view>
				<view class="btn3" @click="sure()">确认</view>
			</view>
		</u-popup>

		<!-- 退款弹框 -->
		<u-popup v-model="tkMoney" mode="center" border-radius="14">
			<view class=" padding">
				<view class="flex justify-between align-center">
					<view style="font-size:38upx;color:#333333" class="text-bold">退款</view>
					<view @click="bindclose()">
						<image src="/static/images/msg/close.png" style="width:44upx;height:44upx;"></image>
					</view>
				</view>
				<view class="margin-top text-26" style="color: red;">可退款金额：<text class="text-xl">{{refundMoney}}</text>元
				</view>
				<view style="margin-top:30upx;border-radius: 16rpx;background: #F2F2F2;">
					<input placeholder="请输入退款金额" name="input" maxlength="10" v-model="tkPrice" type="number"
						style="height:100upx;padding:30upx"></input>
				</view>
				<view class="btn3" @click="tuikuan()" v-if="refundMoney>0" style="width: 520rpx;">确定</view>
				<view class="btn3" style="background: #eaeaea;color:#585858;width: 520rpx;" v-else>确定</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	import configdata from '@/common/config.js';
	export default {
		data() {
			return {
				helpOrderId: '',
				orderList: [],
				show: false,
				codes: '',
				helpTakeId: '',
				startImgs: [],
				startImg: '',
				endImgs: [],
				endImg: '',
				longitude: '',
				latitude: '',
				city: '',

				tkMoney: false,
				tkPrice: '',
				refundMoney: 0
			}

		},
		onLoad(option) {
			console.log(option)
			//定位
			let that = this
			uni.getLocation({
				type: 'wgs84',
				success: function(res) {
					console.log('当前位置的经度1：' + res.longitude);
					console.log('当前位置的纬度2：' + res.latitude);
					that.longitude = res.longitude
					that.latitude = res.latitude
					that.getcity()
				}
			});
			that.helpOrderId = option.id
			if (that.helpOrderId) {
				that.getorderlist()
				that.getOrderRefundMoney()
			}
		},
		methods: {
			tuikuan() {
				if (!this.tkPrice) {
					uni.showToast({
						title: '请输入退款金额',
						icon: 'none'
					})
					return
				}

				if (this.tkPrice > this.refundMoney) {
					uni.showToast({
						title: '退款金额不能大于' + this.refundMoney + '元',
						icon: 'none'
					})
					return
				}
				let data = {
					ordersId: this.helpOrderId,
					orderType: 1,
					money: this.tkPrice
				}
				this.$Request.postT("/app/orders/refundMoney", data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '提交成功',
							icon: 'none'
						})
						this.tkMoney = false
						this.getorderlist()
						this.getOrderRefundMoney()
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
					this.tkPrice = ''
				});
			},
			//获取订单可退款金额   1任务 2家政
			getOrderRefundMoney() {
				let data = {
					ordersId: this.helpOrderId,
					orderType: 1
				}
				this.$Request.getT("/app/orders/selectRefundMoney", data).then(res => {
					if (res.code == 0) {
						this.refundMoney = res.data
					}
				});

			},
			bindclose() {
				this.tkMoney = false
				this.tkPrice = ''
			},
			getcity() {
				let data = {
					lat: this.latitude,
					lng: this.longitude
				}
				this.$Request.get('/app/Login/selectAddress', data).then(res => {
					if (res.code == 0) {
						this.city = res.data
					}
				})
			},
			goMsg(byUserId, teamName) {
				// console.log(teamName)
				// return
				let data = {
					userId: uni.getStorageSync('userId'),
					focusedUserId: byUserId,
					userType: 1
				}
				this.$Request.postJson('/app/chat/insertChatConversation ', data).then(res => {
					if (res.code == 0) {
						let id = byUserId == res.data.userId ? res.data.focusedUserId : byUserId
						uni.navigateTo({
							url: '/pages/msg/chat?chatConversationId=' + res.data.chatConversationId +
								'&byUserId=' + id + '&byNickName=' + teamName
						})
					}
				})
			},
			copyOrder(order) {
				let that = this;
				uni.setClipboardData({
					data: order,
					success: function() {
						that.$queue.showToast('复制成功')
					}
				})
			},
			getorderlist() {
				this.$queue.showLoading("加载中...");
				let userId = uni.getStorageSync('userId')
				let data = {
					helpOrderId: this.helpOrderId,
					userIds: userId
				}
				this.$Request.get("/app/help/selectHelpOrderDetails", data).then(res => {
					uni.hideLoading();
					if (res.code == 0) {
						this.orderList = res.data
						if (this.orderList.serviceName) {
							this.orderList.serviceName = this.orderList.serviceName.split('/')
							this.orderList.serviceName = this.orderList.serviceName[0]
						}
						if (this.orderList.image) {
							this.orderList.image = this.orderList.image.split(',')
						}
						if (this.orderList.phone) {
							let mobie = this.orderList.phone
							this.orderList.mobie = mobie.substring(0, 3) + "****" + mobie.substring(
								7)
						}
						if (this.orderList.helpTake && this.orderList.helpTake.startTaskImg) {
							this.orderList.helpTake.startTaskImg = this.orderList.helpTake.startTaskImg.split(',')
						}
						if (this.orderList.helpTake && this.orderList.helpTake.endTaskImg) {
							this.orderList.helpTake.endTaskImg = this.orderList.helpTake.endTaskImg.split(',')
						}

					}
				});
			},
			// 输入验证码
			openCode(e) {
				if (this.endImgs.length == 0) {
					uni.showToast({
						title: '请上传服务后照片',
						icon: 'none'
					})
					return
				}
				if (this.endImgs.length <= 3) {
					uni.showToast({
						title: '图片最少四张',
						icon: 'none'
					})
					return
				}
				this.codeNum = ''
				this.show = true
				this.helpTakeId = e.helpTakeId
				this.helpOrderId = e.id
			},
			change(e) {
				this.codes = e
			},
			sure() {
				if (!this.codes) {
					uni.showToast({
						title: '请输入确认码',
						icon: 'none'
					})
					return
				}
				this.endImg = this.endImgs
				this.endImg = this.endImg.toString()
				this.show = false
				let data = {
					helpTakeId: this.helpTakeId,
					helpOrderId: this.helpOrderId,
					code: this.codes,
					endTaskImg: this.endImg,
					endTaskLongitude: this.longitude,
					endTaskLatitude: this.latitude,
					endTaskAddress: this.city,
				}
				this.$Request.post('/app/help/closeOrder', data).then(res => {
					if (res.code == 0) {
						this.codes = ''
						uni.navigateBack()
					} else {
						this.show = false
						this.codes = ''
						uni.showToast({
							title: res.msg,
							icon: 'none',
							duration: 1000
						})
					}
				})
			},
			// 一键导航
			bindGps(latitude, longitude, name) {
				uni.openLocation({
					latitude: latitude - 0, //要去的纬度-地址       
					longitude: longitude - 0, //要去的经度-地址
					name: name, //地址名称
					address: name, //详细地址名称
					success: function() {
						console.log('导航成功');
					},
					fail: function(error) {
						console.log(error)
					}
				});
			},
			// 拨打电话
			bindphone(phone) {
				let that = this

				uni.showModal({
					title: '提示',
					content: '是否拨打电话',
					success: function(res) {
						if (res.confirm) {
							console.log('用户点击确定', that.phone);
							uni.makePhoneCall({
								phoneNumber: phone //仅为示例
							});
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
			},
			// 查看图片
			saveImg(imgs, index) {
				if (this.LBSelect) {
					if (index == this.LBIndex - 1) {
						return;
					}
				}
				// console.log(imgs)
				let that = this;
				let imgArr = imgs
				// imgArr.push(imgs);
				// //预览图片
				uni.previewImage({
					urls: imgArr,
					current: imgArr[index]
				});
			},
			// 取消订单
			cancelOrder(e) {
				let that = this
				uni.showModal({
					title: '提示',
					content: '确定取消订单吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								id: e.helpTakeId
							}
							that.$Request.post('/app/help/endHelpTake', data).then(res => {
								if (res.code == 0) {
									uni.navigateBack()
								}
							})
						}
					},
				})
			}, //开始服务
			cancelOrder1(e) {
				let that = this
				if (that.startImgs.length == 0) {
					uni.showToast({
						title: '请上传服务前照片',
						icon: 'none'
					})
					return
				}
				if (that.startImgs.length <= 3) {
					uni.showToast({
						title: '图片最少四张',
						icon: 'none'
					})
					return
				}
				that.startImg = that.startImgs
				that.startImg = that.startImg.toString()
				that.reverTrue = false
				uni.showModal({
					title: '提示',
					content: '确定开始服务吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								helpOrderId: e.id,
								startTaskImg: that.startImg,
								startTaskLongitude: that.longitude,
								startTaskLatitude: that.latitude,
								startTaskAddress: that.city,
							}

							that.$Request.post('/app/help/startHelperOrder', data).then(res => {
								if (res.code == 0) {
									uni.navigateBack()
								}
							})
						}
					},
				})
			},
			removeImg(index, state) {
				if (state == 1) {
					this.startImgs.splice(index, 1)
				} else if (state == 2) {
					this.endImgs.splice(index, 1)
				}
			},
			// 图片上传
			addImage(e) {
				let that = this
				uni.chooseImage({
					count: 6,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								// url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									if (e == 1) {
										console.log(JSON.parse(uploadFileRes.data).data)
										that.startImgs.push(JSON.parse(uploadFileRes.data).data)
									} else if (e == 2) {
										that.endImgs.push(JSON.parse(uploadFileRes.data).data)
									}
									uni.hideLoading();
								}
							});
						}
					}
				})
			},
			config: function(name) {
				var info = null;
				if (name) {
					var name2 = name.split("."); //字符分割
					if (name2.length > 1) {
						info = configdata[name2[0]][name2[1]] || null;
					} else {
						info = configdata[name] || null;
					}
					if (info == null) {
						let web_config = cache.get("web_config");
						if (web_config) {
							if (name2.length > 1) {
								info = web_config[name2[0]][name2[1]] || null;
							} else {
								info = web_config[name] || null;
							}
						}
					}
				}
				return info;
			},
		}
	}
</script>

<style>
	page {
		background: #F2F2F2;
	}

	.bg {
		background: #FFFFFF;
	}

	.box {
		flex: 1;
		text-align: center;
	}

	.active {
		background: #F2F5FF;
	}



	.btn {
		background-color: #02C87D;
		border-radius: 8upx;
		width: 90%;
		margin: 0 auto;
		color: #FFFFFF;
		text-align: center;
		padding: 25upx 0;
		position: fixed;
		bottom: 30upx;
		left: 0upx;
		right: 0upx;

	}

	.lianxi {
		background: #02C87D;
		color: #FFFFFF;
		display: inline-table;
		border-radius: 8upx;
		padding: 10upx 15upx;
	}

	.tabber {
		position: fixed;
		bottom: 0upx;
		left: 0upx;
		right: 0upx;
		background: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: flex-end;
		padding: 20upx 30upx;
	}

	.btn1 {
		width: 330upx;
		height: 78upx;
		background: #D9D9D9;
		border-radius: 16upx;
		color: #FFFFFF;
		text-align: center;
		line-height: 78upx;
	}

	.btn2 {
		width: 330upx;
		height: 78upx;
		background: #02C87D;
		border-radius: 16upx;
		color: #FFFFFF;
		text-align: center;
		line-height: 78upx;
	}

	.btn3 {
		background: #02C87D;
		border-radius: 16upx;
		text-align: center;
		color: #FFFFFF;
		padding: 20rpx 10rpx;
		margin-top: 60rpx;
	}

	.wensheng {
		width: 380rpx;
	}
</style>