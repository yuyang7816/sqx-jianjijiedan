<template>
	<view class="help_send">
		<view class="bgColorTop">
			<view class="part_two">
				<view class="flex align-center justify-between margin-top-sm" style="padding: 20rpx 25rpx;">
					<view class="pay_name">服务类型</view>
					<view class="flex" @click="gofuwu()">
						<view class="flex align-center" v-if="classifyTitle">
							<image :src="classImg" mode="widthFix"
								style="width: 60rpx;height: 60rpx;margin-right: 8rpx;border-radius: 12rpx;"></image>
							{{classifyTitle}}
							<view class="flex align-center margin-left-xs" v-if="classifyName">
								/ {{classifyName}}
							</view>
						</view>
						<view class="margin-right-xs" v-else>请选择服务类型</view>
						<u-icon name="arrow-right" color="#000000"></u-icon>
					</view>
				</view>
			</view>

			<view class="part_one">
				<view class="pay_tit" style="padding-left: 10upx;">
					<view class="pay_name padding-top">请您填写要服务的事情</view>
					<view class="pay_set">
						<u-input v-model="content" type="textarea" height="200" :placeholder="placontent"
							:clearable="false" maxlength="100" placeholder-style="color:#666666;font-size:26rpx" />
					</view>

					<view class="text-white   radius margin-tb-sm">
						<view class="pay_name">服务要求图</view>
						<view class="flex" style="overflow: hidden;flex-direction: initial;flex-wrap: wrap;">
							<view v-if="Imgo.length">
								<view class="margin-top-sm flex margin-right-sm flex-wrap radius">
									<view class="flex"
										style="width: 150rpx;height: 150rpx;margin-right: 5rpx;position: relative;"
										v-for="(image,index) in Imgo" :key="index">
										<image :src="image" style="width: 100%;height: 100%;border-radius: 8rpx;">
										</image>
										<view style="z-index: 9;position: absolute;top: -15rpx;right: -15rpx;"
											@click="removeImg(index)">
											<u-icon name="close-circle-fill" color="#02C87D" size="40rpx"></u-icon>
										</view>

									</view>
								</view>
							</view>
							<view class="margin-top-sm" @click="addImages(2)" v-if="Imgo.length<=5">
								<view style="width: 150rpx;height: 150rpx;background: #f5f5f5;"
									class="flex justify-center align-center radius">
									<view>
										<view class="text-center">
											<image src="../static/photo.png" style="width: 54upx;height: 47upx;">
											</image>
										</view>
										<view class="text-center text-sm">添加图片</view>
									</view>
								</view>
							</view>

						</view>
					</view>
					<view v-if="guize" class="text-bold" v-html="guize"></view>
				</view>
			</view>
		</view>

		<view class="part_two ">
			<view class="padding-lr padding-top flex align-center justify-between">
				<view class="pay_name ">服务地址</view>
				<view class="service_box flex-sub margin-left" @click="goAddress()"
					:class="!detailsAddress?'justify-between':'justify-end'">
					<view>
						<view class="" v-if="detailsAddress">
							<view class="">{{cityaddress}} {{detailsAddress}}</view>
							<view>{{name}} {{phone}}</view>
						</view>
						<view class="service_ddpla" v-else>请选择地址</view>
					</view>
					<view class="service_icon">
						<u-icon name="arrow-right" color="#000000"></u-icon>
					</view>
				</view>
			</view>
			<view class="padding-lr-sm padding-bottom-sm padding-top-xs text-red">{{addTip}}</view>
		</view>
		<view class="part_two">
			<view class="flex justify-between " style="padding: 30rpx 25rpx 0rpx 25rpx;">
				<view class="pay_name">上门时间</view>
				<view class="flex justify-between " @click="showdata = true">
					<view>
						<text class="margin-right-xs" v-if="deliveryTime">{{deliveryTime}}</text>
						<text class="margin-right-xs service_ddpla" v-else>请选择上门时间</text>
						<u-icon name="arrow-right" color="#000000"></u-icon>
					</view>
				</view>
			</view>
			<u-line color="#E6E6E6" />
			<view class="flex justify-between " style="padding: 0rpx 25rpx 30rpx 25rpx;">
				<view class="pay_name">悬赏金额</view>
				<view class="flex align-center justify-between text-right">
					<input type="number" v-model="commission" placeholder-style="font-size:28upx" placeholder="请设置任务赏金"
						style="width: 100%;" placeholder-class="service_ddpla" @input="inputyhj" />
					<text style="color: #000;margin-left:10upx;">元</text>
				</view>
			</view>
		</view>

		<view class="part_two">
			<view class="flex justify-between " style="padding: 30rpx 25rpx 30rpx 25rpx;">
				<view class="pay_name">优惠券</view>
				<view class="flex justify-between " @click="getMyList()">
					<view>
						<text class="margin-right-xs" v-if="couponName">
							<!-- -{{couponName}} -->
							优惠劵减{{couponName}}元
						</text>
						<text class="margin-right-xs service_ddpla"
							v-else>{{youhuiList.length==0?'暂无可用优惠券':'请选择优惠券'}}</text>
						<u-icon name="arrow-right" color="#000000"></u-icon>
					</view>
				</view>
			</view>
		</view>



		<view class="content_sure">
			<u-checkbox-group>
				<u-checkbox v-model="check" shape="circle" active-color="#02C87D">同意并接受<text style="color: #333333;"
						@click.stop="goxieyi()">《发布协议》</text></u-checkbox>
			</u-checkbox-group>
		</view>
		<view class="tabbar">
			<view class="tabbar_price">
				合计:
				<text v-if="!couponId">￥{{commission?commission:'0'}}</text>
				<text v-else>￥{{totalPrice?totalPrice:'0'}}</text>
			</view>
			<view class="tabbar_btn">
				<view class="but" @click="orderPay()">立即下单</view>
			</view>
		</view>
		<!-- 取件时间弹框 -->
		<!-- <u-picker v-model="showdata" mode="time" :params="params" @confirm="statusChange"></u-picker> -->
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

		<u-popup v-model="showYouhuijuan" mode="bottom" border-radius="14" height="900rpx" :closeable="true">
			<view style="padding-bottom: 30rpx;">
				<view
					style="width: 100%;text-align: center;font-size:38rpx;font-weight: bold;padding-top:15rpx;padding-bottom:40rpx;">
					优惠券
				</view>
				<view class="margin-right text-right" @click="qingkong">
					<view class="noyouhui">不使用优惠券</view>
				</view>
				<view class="listbox" v-for="(item,ind) in youhuiList" :key="ind">
					<view class="flex align-start justify-between padding-lr">
						<view>
							<view style="color: #000000;font-size: 30upx;">{{item.couponName}}</view>
							<view style="color: #999999;font-size: 24upx;margin-top: 10upx;" v-if="item.expirationTime">
								有效期至{{item.expirationTime}}
							</view>
							<view style="color: #999999;font-size: 24upx;margin-top: 10upx;" v-else>永久有效
							</view>
						</view>
						<view style="color: #FD3C44;font-size: 30upx;">¥<text
								style="font-size: 48upx;font-weight: bold;">{{item.money}}</text></view>
					</view>
					<view style="width: 100%;border-top:1rpx dashed #E6E6E6;margin: 30upx 0upx;"></view>
					<view class="flex align-center justify-between padding-lr">
						<view v-if="item.minMoney">满{{item.minMoney}}元可用</view>
						<view v-else>无门槛使用</view>
						<view class="yhbtn" @click="youhuiPay(item)">立即使用</view>
					</view>
				</view>
				<empty v-if="youhuiList.length==0" style="height:300rpx"></empty>
			</view>
		</u-popup>

		<u-popup v-model="showdata" mode="bottom">
			<view>
				<scroll-view scroll-y="true">
					<itsCalendar :sta_num="0" :end_num="24" :dayIndex="dayIndex" :hostIndex="hostIndex"
						:hostAll="hostAll" :int_num="msTimeDate" :msTimeList="msTimeList" @getTime="TimeData">
					</itsCalendar>
				</scroll-view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	import configdata from '@/common/config.js';
	import empty from '@/components/empty.vue'
	import itsCalendar from '../components/its-calendar/its-calendar.vue';
	export default {
		components: {
			empty,
			itsCalendar
		},
		data() {
			return {
				checked: false,
				check: true,
				code: '',
				phone: '',
				name: '',
				detailsAddress: '',
				latitude: '',
				longitude: '',
				province: '',
				city: '',
				district: '',
				deliveryTime: '',
				commission: '',
				content: '',
				paySel: false,
				clearable: false,
				showdata: false,
				type: 'text',
				border: true,
				params: {
					year: true,
					month: true,
					day: true,
					hour: true,
					minute: false,
					second: false
				},
				cityaddress: '',

				minMoney: 0,
				gameId: '',
				showPay: false,
				openWay: 0,
				openLists: [{
					image: '../../static/images/zhifubao.png',
					text: '支付宝',
					id: 1
				}, {
					image: '../../static/images/icon_weixin.png',
					text: '微信',
					id: 2
				}],
				classifyTitle: '',
				classifyName: '',
				classifyId: '',
				classImg: '',

				money: '',
				Imgo: [],
				image: '',

				showYouhuijuan: false,
				youhuiList: [],
				couponId: '',
				couponName: '',
				youhuiMoney: 0,
				msTimeDate: 0,
				msTimeList: [],
				dayIndex: 0,
				hostIndex: '',
				hostAll: {},
				placontent: '',
				guize: '',
				addTip: '',
				totalPrice: 0

			}
		},
		onLoad(option) {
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
				// this.commission = option.money
			}
			if (option.classImg) {
				this.classImg = option.classImg
			}
			// this.getMinMoney();
			if (this.$queue.getData('msTimeDate')) {
				this.msTimeDate = parseInt(this.$queue.getData('msTimeDate'));
			} else {
				this.msTimeDate = 60;
			}
			// 服务内容配置	640
			this.$Request.get('/app/common/type/640').then(res => {
				if (res.code == 0) {
					this.placontent = res.data.value
				}
			});
			// 悬赏规则配置	639
			this.$Request.get('/app/common/type/639').then(res => {
				if (res.code == 0) {
					this.guize = res.data.value
				}
			});
			// 下单地址提示文字配置	643
			this.$Request.get('/app/common/type/643').then(res => {
				if (res.code == 0) {
					this.addTip = res.data.value
				}
			});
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
			this.addressId = this.$queue.getData('EditAddress');
			if (this.addressId) {
				this.getAddressList(this.addressId);
			} else {
				this.addressMy()
			}
		},
		methods: {
			inputyhj(e) {
				console.log(e.detail.value)
				this.couponId = ''
				this.couponName = ''
				// this.money = e.detail.value
				// this.commission = e.detail.value
				// this.getMyList()
			},
			qingkong() {
				this.couponId = ''
				this.couponName = ''
				// this.commission = this.money
				this.showYouhuijuan = false
			},
			youhuiPay(e) {
				if (this.couponId) {
					// uni.showToast({
					// 	title: '优惠券不能重复使用',
					// 	icon: 'none'
					// })
					// return
					// this.commission = this.money
					this.totalPrice = this.commission
					if (Number(this.totalPrice) >= Number(e.minMoney)) {
						this.totalPrice = parseFloat(this.totalPrice - e.money).toFixed(2)
					} else {
						uni.showToast({
							title: '使用优惠券，下单金额必须大于' + e.minMoney + '元',
							icon: 'none'
						})
						return
					}

					this.youhuiMoney = e.money
					this.openWay = 3
					this.couponId = e.id
					this.couponName = e.money
					this.showYouhuijuan = false
				} else {
					this.totalPrice = this.commission
					if (Number(this.totalPrice) >= Number(e.minMoney)) {
						this.totalPrice = parseFloat(this.totalPrice - e.money).toFixed(2)
					} else {
						uni.showToast({
							title: '使用优惠券，下单金额必须大于' + e.minMoney + '元',
							icon: 'none'
						})
						return
					}
					this.youhuiMoney = e.money
					this.openWay = 3
					this.couponId = e.id
					this.couponName = e.money
					this.showYouhuijuan = false
				}

				console.log(this.couponId)

			},
			getMyList() {
				if (!this.commission) {
					uni.showToast({
						title: '请设置任务赏金',
						icon: 'none'
					})
					return
				}
				let data = {
					status: 0,
					money: this.commission
				}
				this.$Request.getT('/app/couponUser/getMyCouponList', data).then(res => {
					if (res.code == 0) {
						this.youhuiList = res.data.records
						if (this.youhuiList.length > 0) {
							this.showYouhuijuan = true
						} else {
							uni.showToast({
								title: '暂无可用优惠券',
								icon: 'none'
							})
						}
					}
				});
			},
			// 详情图删除
			removeImg(index) {
				console.log(index)
				this.Imgo.splice(index, 1)
			},
			gofuwu() {
				uni.navigateTo({
					url: '/package/pages/classification/index?renwu=3'
				})
			},
			selectWay: function(id) {
				this.openWay = id;
			},
			//获取最低佣金
			getMinMoney() {
				this.$Request.getT('/app/common/type/202').then(res => {
					if (res.code == 0) {
						this.minMoney = parseFloat(res.data.value);
						this.money = parseFloat(res.data.value)
					}
				});
			},
			// 家政协议
			goxieyi() {
				uni.navigateTo({
					url: '/my/setting/renwu'
				})
			},
			// 选择上门时间
			TimeData(e) {
				console.log(e, e.days)
				var date = new Date();
				var year = date.getFullYear();
				this.dayIndex = e.dayIndex
				this.hostIndex = e.timeStamp
				this.hostAll = e.hostAll
				this.deliveryTime = year + '-' + e.days + ' ' + e.hours
				this.showdata = false
			},
			// statusChange(e) {
			// 	console.log(e)
			// 	var myDate = new Date();
			// 	if (e.month > myDate.getMonth() + 1) {
			// 		this.deliveryTime = e.year + '-' + e.month + '-' + e.day + ' ' + e.hour + ':00'
			// 	} else {
			// 		if (e.day > myDate.getDate()) {
			// 			this.deliveryTime = e.year + '-' + e.month + '-' + e.day + ' ' + e
			// 				.hour + ':00'
			// 		} else {
			// 			if (e.hour - myDate.getHours() >= 1) {
			// 				this.deliveryTime = e.year + '-' + e.month + '-' + e.day + ' ' +
			// 					e.hour + ':00'
			// 			} else {
			// 				uni.showToast({
			// 					title: '选择时间大于当前一小时',
			// 					icon: 'none',
			// 					duration: 1000
			// 				})
			// 			}
			// 		}
			// 	}
			// },
			//选择地址
			goAddress() {
				uni.navigateTo({
					url: '/my/address/address?id=1'
				})
			},
			// 根据地址id查询地址
			getAddressList(addressId) {
				if (addressId) {
					this.$Request.getT('/app/address/selectAddressByAddressId?addressId=' + this.addressId).then(res => {
						console.log(res)
						if (res.code == 0 && res.data) {
							this.name = res.data.name;
							this.phone = res.data.phone;
							this.cityaddress = res.data.province + res.data.city + res.data.district;
							this.detailsAddress = res.data.detailsAddress;
							// this.forms.isDefault = res.data.isDefault;
							// this.forms.userId = res.data.userId;
							this.latitude = res.data.latitude;
							this.longitude = res.data.longitude;
							this.province = res.data.province
							this.city = res.data.city
							this.district = res.data.district
							uni.removeStorageSync("EditAddress")
						}
						// uni.hideLoading();
					});
				} else {
					uni.navigateTo({
						url: '/my/address/address?id=1'
					})
				}
			},
			// 获取默认地址
			addressMy() {
				this.$Request.getT('/app/address/selectAddressById').then(res => {
					console.log(res)
					if (res.code == 0 && res.data) {
						this.name = res.data.name;
						this.phone = res.data.phone;
						this.cityaddress = res.data.province + res.data.city + res.data.district;
						this.detailsAddress = res.data.detailsAddress;
						this.isDefault = res.data.isDefault;
						this.userId = res.data.userId;
						this.latitude = res.data.latitude;
						this.longitude = res.data.longitude;
						this.province = res.data.province
						this.city = res.data.city
						this.district = res.data.district
						this.addressId = res.data.addressId
						// this.$queue.setData('EditAddress', res.data.addressId);
					}
				});
			},
			tabs(index) {
				this.current = index;
			},
			// switch打开或者关闭时触发，值为true或者false
			// 即使不监听此事件，this.checked此时也会相应的变成true或者false
			change(status) {
				// console.log(status);
			},
			bindtake() {
				uni.navigateTo({
					url: '/pages/closeaddress/closeaddress'
				})
			},
			bindclose() {
				uni.navigateTo({
					url: '/pages/takeaddress/takeaddress'
				})
			},
			confirm(e) {
				console.log(e)
			},
			onshowdata() {
				this.showdata = true
			},
			binddata() {
				this.showdata = false
			},
			onshowinfo() {
				this.showinfo = true
			},
			bindinfo() {
				this.showinfo = false
			},
			selectFoods(e, i) {
				console.log(e.id)
				if (e.id == 1) {
					this.selected_foods1 = i
				}
				if (e.id == 2) {
					this.selected_foods2 = i
				}
				if (e.id == 3) {
					this.selected_foods3 = i
				}
			},
			onshowvalua() {
				this.showvalua = true
			},
			bindvalua() {
				this.showvalua = false
			},
			onshowmoney() {
				this.showmoney = true
			},
			orderPay() {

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
				if (this.Imgo.length == 0) {
					uni.showToast({
						title: '请上传服务要求图',
						icon: 'none',
						duration: 1000
					})
					return
				}
				if (!this.detailsAddress) {
					uni.showToast({
						title: '请选择服务地址',
						icon: 'none',
						duration: 1000
					})
					return
				}
				if (!this.deliveryTime) {
					uni.showToast({
						title: '请选择上门时间 ',
						icon: 'none',
						duration: 1000
					})
					return
				}
				if (!this.commission) {
					uni.showToast({
						title: '请填写悬赏金额',
						icon: 'none',
						duration: 1000
					})
					return
				}
				// console.log(this.money , this.commission,'============',Number( this.money) > Number(this.commission))

				// if (Number(this.money) > Number(this.commission)) {
				// 	uni.showToast({
				// 		title: '任务赏金不能低于' + this.money + '元',
				// 		icon: 'none',
				// 		duration: 2000
				// 	})
				// 	return
				// }

				if (Number(this.money) > Number(this.commission)) {
					uni.showToast({
						title: '任务赏金不能低于' + this.money + '元',
						icon: 'none',
						duration: 2000
					})
					return
				}

				if (!this.check) {
					uni.showToast({
						title: '请勾选发布协议',
						icon: 'none',
						duration: 1000
					})
					return
				}
				this.showPay = true
			},
			pay() {
				this.image = this.Imgo
				this.image = this.image.toString();
				if (this.paySel) {
					return;
				}
				let that = this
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
					taskType: 1, //任务类型 1悬赏 2竞价 3一口价
					fixedClassifyId: classify,
					serviceName: that.classifyName,
					content: that.content,
					image: that.image,
					deliveryTime: that.deliveryTime,
					commission: that.commission,
					name: that.name,
					phone: that.phone,
					detailsAddress: that.cityaddress + that.detailsAddress,
					latitude: that.latitude,
					longitude: that.longitude,
					province: that.province,
					city: that.city,
					district: that.district,
					fixedClassifyId: that.classifyId,
					couponId: that.couponId
				}
				let price =  that.couponId ? that.totalPrice: that.commission 
				that.$Request.postJson("/app/help/saveHelpOrder", datas).then(ret => {
					if (ret.code == 0) {
						let orderId = ret.data.id
						if (that.openWay == 2) {
							uni.showModal({
								title: '付款提示',
								content: '确认支付' +price +'元吗?',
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
														uni.removeStorageSync(
															'EditAddress')
														uni.showLoading({
															title: '支付成功'
														});
														uni.hideLoading();
														setTimeout(function() {
															uni.redirectTo({
																url: '/my/order/index?tabIndex=0'
															})

														}, 1000)
													},
													fail: function(err) {
														that.paySel = false;
														uni.hideLoading();
														that.$queue.showToast(
															'支付失败');
														setTimeout(() => {
															uni.redirectTo({
																url: '/my/renwu/renwuDetail?id=' +
																	orderId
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
												setTimeout(function() {
													uni.redirectTo({
														url: '/my/order/index?tabIndex=0'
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
													uni.redirectTo({
														url: '/my/renwu/renwuDetail?id=' +
															orderId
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
													uni.redirectTo({
														url: '/my/renwu/renwuDetail?id=' +
															orderId
													})
												}, 1000)
											}
										});
										// #endif
									} else if (re.cancel) {
										that.paySel = false;
										
										setTimeout(function() {
											uni.redirectTo({
												url: '/my/order/index?tabIndex=0'
											})

										}, 1000)
									}
								},
								complete(e) {
									that.paySel = false;
								}
							})
						} else if (that.openWay == 1) {
							uni.showModal({
								title: '付款提示',
								content: '确认支付' + price+'元吗?',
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
													uni.redirectTo({
														url: '/my/renwu/renwuDetail?id=' +
															orderId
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
													uni.redirectTo({
														url: '/my/renwu/renwuDetail?id=' +
															orderId
													})
												}, 1000)
											}
										});
										// #endif

									} else if (re.cancel) {
										that.paySel = false;
										
										setTimeout(function() {
											uni.redirectTo({
												url: '/my/order/index?tabIndex=0'
											})

										}, 1000)
									}
								},
								complete(e) {
									that.paySel = false;
								}
							})
						} else if (that.openWay == 3) { //零钱
							uni.showModal({
								title: '付款提示',
								content: '确认支付' +price +'元吗?',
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
															uni.redirectTo({
																url: '/my/order/index?tabIndex=0'
															})
														}, 1000)

													} else {
														that.paySel = false;
														uni.showToast({
															title: red.msg,
															icon: 'none'
														})
														setTimeout(() => {
															uni.redirectTo({
																url: '/my/renwu/renwuDetail?id=' +
																	orderId
															})
														}, 1000)
													}
												});

									} else if (re.cancel) {
										that.paySel = false;
										uni.redirectTo({
											url: '/my/order/index?tabIndex=0'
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
								uni.redirectTo({
									url: '/my/order/index?tabIndex=0'
								})
							}, 1000)
						} else {
							that.paySel = false;
							uni.hideLoading();
							setTimeout(() => {
								uni.redirectTo({
									url: '/my/renwu/renwuDetail?id=' +
										orderId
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
							uni.redirectTo({
								url: '/my/order/index?tabIndex=0'
							})
						}, 1000)
					},
					fail: function(err) {
						that.paySel = false;
						uni.hideLoading();
						setTimeout(() => {
							uni.redirectTo({
								url: '/my/renwu/renwuDetail?id=' +
									orderId
							})
						}, 1000)
					}
				});
			},
			// 图片上传
			addImages(e) {
				let that = this
				let count = 6 - that.Imgo.length
				uni.chooseImage({
					count: count,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							that.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								url: that.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								// url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									if (e == 2) {
										that.Imgo.push(JSON.parse(uploadFileRes.data).data)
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
			}
		}
	}
</script>

<style>
	page {
		background: #F8F8F8;
	}

	.bgColorTop {
		width: 100%;
		background: #ffffff;
		position: relative;
		padding-top: 20rpx;
	}

	.bgColorTop::before {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(0deg, #DEEFE7 0%, #36BF7B 100%);
		z-index: 1;
		/* 确保在垂直渐变之上 */
	}

	.bgColorTop::after {
		content: "";
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(to bottom, transparent, #F5F5F5);
		/* 垂直渐变，结束颜色为透明 */
		z-index: 2;
		/* 确保在水平渐变之上 */
	}

	/* 取件时间弹框 */
	.popup_data {
		height: 600upx;
		width: 100%;
		position: relative;
	}

	.data_title {
		width: 92%;
		margin: 0 auto;
		font-size: 34upx;
		line-height: 110upx;
		font-weight: bold;
		letter-spacing: 2upx;
		position: relative;
		top: 0upx;
		z-index: 99991;
	}

	.data_btn {
		position: absolute;
		bottom: 30upx;
		width: 100%;
		z-index: 99992;
	}

	.btn {
		width: 96%;
		margin: 0 auto;
		height: 45upx;
		color: white;
		background: #FF7F00;
		border-radius: 22upx;
		text-align: center;
		line-height: 90upx;
		letter-spacing: 2upx;
	}

	.u-close {
		position: absolute;
		z-index: 999999 !important;
	}

	.u-picker-body {
		height: 355upx !important;
	}



	.u-line {
		width: 96% !important;
		border-bottom-width: 3upx !important;
		margin: 0 auto !important;
		margin-top: 24upx !important;
		margin-bottom: 24upx !important;
	}


	.help_send {
		width: 100%;
		padding-bottom: 120upx;
		/* 	position: fixed;
		bottom: 120upx;
		left: 0upx;
		right: 0upx; */
	}

	.content {
		/* 	margin-top: -380upx;
		position: relative;
		z-index: 999; */
	}

	.part_one {
		width: 96%;
		margin: 0 auto;
		/* height: 225rpx; */
		background: #ffffff;
		border-radius: 20upx;
		margin-top: 20upx;
		position: relative;
		z-index: 9;
	}

	.pay_tit {
		width: 96%;
		margin: 0 auto;
		background: #ffffff;
		position: relative;
		padding-bottom: 20rpx;
	}

	.pay_name {
		font-size: 30upx;
		font-weight: bold;
		/* width: 95%;
		margin: 0 auto; */
		letter-spacing: 2upx;

	}

	.pay_set {
		color: #333333;
		font-size: 24upx;
		background: #F5F5F5;
		padding: 0upx 15upx;
		margin-top: 20upx;
	}

	.part_two {
		width: 96%;
		margin: 0 auto;
		/* height: 235rpx; */
		background: #ffffff;
		border-radius: 20upx;
		margin-top: 20upx;
		position: relative;
		z-index: 9;
	}

	.u-form {
		margin-top: -22rpx;
	}

	.service_box {
		display: flex;
		align-items: center;

	}

	.service_address {
		/* flex: 1; */
		margin-left: 14upx;
	}

	.service_name {
		width: 100%;
		margin-top: 30upx;
		margin-bottom: 16upx;
	}

	.service_ddpla {
		 
		font-weight: 500;
		font-size: 26rpx;
		color: #999999;
	}

	.service_icon {
		/* flex: 1; */
		display: flex;
		justify-content: flex-end;
		align-items: center;
		color: #CCCCCC;
	}

	.u-form-item__body {
		position: relative !important;
	}

	.u-form-item--left {
		position: absolute !important;
		top: 30upx;
		left: 30upx;
		font-size: 28upx;
		font-weight: bold;
		letter-spacing: 2upx;
	}

	.u-form-item--right__content {
		margin-right: 20upx !important;
	}

	.u-form-item {
		line-height: 20upx !important;
	}

	.u-form-item {
		padding: 10rpx 0 !important;
	}

	.u-input__input {
		font-size: 44rupx !important;
	}

	.content_sure {
		width: 96%;
		margin: 0 auto;
		margin-top: 20upx;
	}

	.u-checkbox__label {
		font-size: 24upx !important;
		letter-spacing: 2upx;
		color: #888888 !important;
	}

	.tabbar {
		width: 100%;
		height: 100upx;
		background: #ffffff;
		position: fixed;
		bottom: 0upx;
		left: 0upx;
		right: 0upx;
		display: flex;
		justify-content: space-between;
	}

	.tabbar_price {
		display: flex;
		justify-content: left;
		align-items: center;
		font-size: 28upx;
		font-weight: bold;
		margin-left: 40upx;
	}

	.tabbar_price text {
		color: #FF3333;
		font-size: 36upx;
		font-weight: 500;
	}

	.tabbar_btn {
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.but {
		background: #02C87D;
		padding: 20rpx 65rpx;
		text-align: center;
		border-radius: 60rpx;
		color: white;
		font-size: 28rpx;
		margin-right: 30rpx;
	}

	.actclass {
		background-color: #FFD9B3;
	}

	.u-icon__icon {
		position: relative;
		color: #CFCDCF !important;
	}

	.u-input__textarea {
		background: #f5f4f5 !important;
		border-radius: 7rpx !important;
		height: 190rpx !important;
		padding: 15rpx 10rpx !important;

	}

	.u-border-bottom:after {
		border: none;
	}

	.pay_btn {
		width: 96%;
		margin: 0 auto;
		text-align: center;
		background: #2FB57A;
		height: 80rpx;
		border-radius: 16rpx;
		color: #ffffff;
		line-height: 80rpx;

	}

	.listbox {
		background: #F5F5F5;
		margin: 30rpx 30rpx;
		border-radius: 24rpx;
		padding: 30rpx 0;
	}

	.yhbtn {
		color: #FD3C44;
		border: 1rpx solid #FD3C44;
		border-radius: 55upx;
		padding: 8upx 25upx;
	}

	.noyouhui {
		color: #FD3C44;
		border: 1rpx solid #FD3C44;
		border-radius: 15upx;
		display: inline-block;
		padding: 5rpx 20rpx;
	}
</style>