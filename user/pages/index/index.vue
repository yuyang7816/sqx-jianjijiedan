<template>
	<view class=" u-skeleton">
		<!-- #ifndef H5 -->
		<u-navbar :is-back="false" :is-fixed="true" title="首页" :border-bottom="false"
			:background="!fixeds?background:backgrounds" :placeholder="true"></u-navbar>
		<!-- #endif -->

		<!-- #ifdef H5 -->
		<u-sticky offset-top="0" h5-nav-height="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<u-sticky :offset-top="customNavHeight">
			<!-- #endif -->
				<view class="search " :class="fixeds?'bg':''">
					<view class="searchbox" @click="goSearch" :class="fixeds?'searchboxs':''">
						<u-icon name="search" color="#1A1A1A" size="32"></u-icon>
						<text>请输入需求描述</text>
					</view>
				</view>
			</u-sticky>

			<view class="fw  bgColorTop u-skeleton-fillet" v-if="swiperList.length!=0">
				<view class="fw-box">
					<swiper class="screen-swiper" style="height:200rpx;" :circular="true" :autoplay="true"
						interval="2500" duration="800">
						<swiper-item v-for="(item,index) in swiperList" :key="index" @click="goNav(item)">
							<image :src="item.imageUrl" mode="aspectFill" class="radius"></image>
						</swiper-item>
					</swiper>
				</view>
			</view>

			<view class="indexHead">
				<view class="indexHeadTit">剪辑需求</view>

				<view class="indexHead_xs">
					<view class="xsItem" v-for="(item,index) in sxTab" :key="index" @click="clickSx(item,index)"
						:class="sxIndex==index?'xsItemAct':''">
						<view class="xsItemTit">{{item.name}}</view>
						<view class="xsItemIcon">
							<image src="/static/images/index/up.png" v-if="item.isUp"></image>
							<image src="/static/images/index/ups.png" v-if="!item.isUp"></image>
							<image src="/static/images/index/down.png" v-if="item.isDown" style="margin-top: 4rpx;">
							</image>
							<image src="/static/images/index/downs.png" v-if="!item.isDown" style="margin-top: 4rpx;">
							</image>
						</view>
					</view>
				</view>
			</view>

			<view class="listItem" v-for="(item,index) in list" :key="index" @click="goDetail(item)">
				<view class="listItem_title">{{item.videoTitle}}</view>
				<view class="listItem_tit" v-if="item.videoDuration">视频时长:{{item.videoDuration}}</view>
				<view class="flex align-center justify-between">
					<view class="listItem_tit">交付时间:{{item.deliveryTime}}</view>
					<view class="listItem_price" v-if="item.taskType==2">报价</view>
					<view class="listItem_price" v-if="item.taskType==3">￥{{item.commission}}</view>
				</view>
				<view class="listItem_line"></view>
				<view class="flex align-center justify-between">
					<view class="listItem_tit">{{item.createTime}}</view>
					<view class="listItem_btn" v-if="item.taskType==2&&myUserId!=item.userId">我要报价</view>
					<view class="listItem_btn" v-if="item.taskType==3&&myUserId!=item.userId">我要接单</view>
				</view>
			</view>
			<u-loadmore :status="status" v-if="list.length!=0" />
			<empty v-if="list.length==0"></empty>


			<u-tabbar :list="tabbarList" :mid-button="true" bg-color="#FFFFFF" active-color="#02C87D"
				inactive-color="#CCCCCC" :border-top="false" icon-size="50">
			</u-tabbar>

			<u-skeleton :loading="loading" :animation="true" elColor='#999999' bgColor='#FFFFFF'></u-skeleton>
			<u-popup v-model="popusAuthorization" :showBg="false" mode="center">
				<view class="contentview">
					<view class="title">隐私保护指引</view>
					<view class="des" @click="openPrivacyContract">
						在使用当前小程序服务之前，请仔细阅读<text
							style="color: #02C87D;">{{privacyContractName}}</text>。如你同意{{privacyContractName}}，请点击“同意”开始使用。
					</view>
					<view class="btns">
						<button class="item reject" @click="exitMiniProgram">拒绝</button>
						<button id="agree-btn" class="item agree" open-type="agreePrivacyAuthorization"
							@agreeprivacyauthorization="handleAgreePrivacyAuthorization">同意</button>
					</view>
				</view>
			</u-popup>
	</view>
</template>

<script>
	import empty from '@/components/empty.vue'
	export default {
		components: {
			empty,
		},
		//判断粘性布局是否触顶
		onPageScroll(e) {
			if (Number(e.scrollTop) >= 70) {
				this.fixeds = true
			} else {
				this.fixeds = false
			}
		},
		data() {
			return {
				background: {
					backgroundColor: '#DEFFF8',
				},
				backgrounds: {
					backgroundColor: '#FFFFFF',
				},
				fixeds: false,
				privacyContractName: '',
				popusAuthorization: false,

				loading: false, // 是否显示骨架屏组件
				swiperList: [],
				list: [],
				page: 1,
				limit: 10,
				pages: 1,
				status: 'loadmore',

				backgroundImage: '',
				tuiguang: '',
				invitationCode: '',
				token: '',
				XCXIsSelect: '是',
				myId: uni.getStorageSync('userId') ? uni.getStorageSync('userId') : '',
				showModal: true,
				arr: [],



				tabbarList: this.$store.state.list,
				statusBarHeight: '',
				customNavHeight: 120,

				sxTab: [{
					id: 1,
					name: '价格',
					isUp: true,
					isDown: true
				}, {
					id: 2,
					name: '时间',
					isUp: true,
					isDown: true
				}],
				sxIndex: -1,
				isRz: 0,
				isSafetyMoney: 0,
				myUserId: ''


			}
		},
		onShareAppMessage(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.backgroundImage
			}
		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			return {
				path: '/pages/index/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.backgroundImage
			}
		},

		onLoad(e) {
			this.$nextTick(() => {
				this.loading = false
			})
			// #ifdef MP-WEIXIN 
			//因为手机状态栏高度的偏差，需要对条件粘性布局进行调整
			//获取手机系统信息

			let systemInfo = uni.getSystemInfoSync();
			//获取手机系统状态栏高度
			this.statusBarHeight = systemInfo.statusBarHeight;
			// 判断系统状态栏高度是否小于47
			if (this.statusBarHeight <= 47) {
				// 如果小于，则粘性布局距离顶部的距离等于导航栏的高度（88）-47跟系统导航栏的差
				this.customNavHeight = 88 - (47 - this.statusBarHeight)+80
			} else {
				this.customNavHeight = 150
			}
			
			// #endif

			// #ifdef MP-WEIXIN
			try {
				wx.getPrivacySetting({
					success: res => {
						console.log("是否需要授权：", res.needAuthorization, "隐私协议的名称为：", res.privacyContractName)
						if (res.needAuthorization) {
							this.privacyContractName = res.privacyContractName;
							// this.$refs.popusAuthorization.open();
							this.popusAuthorization = true
						}
					},
					fail: () => {},
					complete: () => {},
				})
			} catch (e) {
				//TODO handle the exception
			}
			// #endif
			let that = this

			that.$Request.getT('/app/common/type/116').then(res => {
				if (res.code === 0) {
					if (res.data && res.data.value) {
						that.tuiguang = res.data.value;
					}
				}
			});


			// #ifdef MP-WEIXIN
			if (e.scene) {
				const scene = decodeURIComponent(e.scene);
				that.$queue.setData('inviterCode', scene.split(',')[0]);
			}
			// #endif

			// 获取邀请码保存到本地
			if (e.invitation) {
				that.$queue.setData('inviterCode', e.invitation);
			}
			that.myUserId = uni.getStorageSync('userId')
			that.$Request.getT('/app/common/type/249').then(res => { //私聊消息通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			that.$Request.getT('/app/common/type/236').then(res => { //退款通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})

		},

		onShow() {
			let that = this


			that.XCXIsSelect = that.$queue.getData('XCXIsSelect');
			that.getBannerList()
			that.getlist() //获取底部列表
			that.getBackImageList();

			that.token = uni.getStorageSync('token')
			if (uni.getStorageSync('token')) {
				that.getUserInfo();
				that.getIsVip()
				that.getRenZheng()
			}
			that.myId = uni.getStorageSync('userId')

			// #ifdef MP-WEIXIN
			//订阅
			if (that.myId) {
				if (that.showModal) {
					that.openMsg()
				}
			}
			// #endif

		},
		methods: {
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
			goDetail(item) {
				let token = uni.getStorageSync('token')
				if (token) {
					if (this.isRz == 0) {
						uni.showModal({
							title: '提示',
							content: '您还未实名认证，请先去实名认证',
							success: function(res) {
								if (res.confirm) {
									console.log('用户点击确定');
									uni.navigateTo({
										url: '/my/renzheng/index'
									})
								} else if (res.cancel) {
									console.log('用户点击取消');
								}
							}
						})
						return
					}
					if (this.isRz == 1) {
						uni.showModal({
							title: '提示',
							content: '实名认证审核中',
							showCancel: false,
							success: function(res) {
								if (res.confirm) {
									console.log('用户点击确定');
									uni.navigateTo({
										url: '/my/renzheng/index'
									})
								} else if (res.cancel) {
									console.log('用户点击取消');
								}
							}
						})
						return
					}
					if (this.isRz == 3) {
						uni.showModal({
							title: '提示',
							content: '实名认证被拒绝，请先去实名认证',
							success: function(res) {
								if (res.confirm) {
									console.log('用户点击确定');
									uni.navigateTo({
										url: '/my/renzheng/index'
									})
								} else if (res.cancel) {
									console.log('用户点击取消');
								}
							}
						})
						return
					}
					if (this.isSafetyMoney != 1) {
						uni.showModal({
							title: '提示',
							content: '您还未缴纳保证金，请先去缴纳保证金',
							success: function(res) {
								if (res.confirm) {
									console.log('用户点击确定');
									uni.navigateTo({
										url: '/my/wallet/baozhengjin'
									})
								} else if (res.cancel) {
									console.log('用户点击取消');
								}
							}
						})
						return
					}
					uni.navigateTo({
						url: '/pages/index/detail?helpOrderId=' + item.id
					})
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},
			// 切换筛选
			clickSx(ite, index) {
				this.sxTab.forEach((d, ind) => {
					if (ind == index) {
						if (d.isUp) {
							d.isUp = false
							d.isDown = true
						} else {
							d.isUp = true
							d.isDown = false
						}
					} else {
						d.isUp = true
						d.isDown = true
					}
				})

				this.sxIndex = index
				this.page = 1
				this.getlist()
			},

			// 打开隐私协议页面
			openPrivacyContract() {
				let that = this;
				wx.openPrivacyContract({
					fail: () => {
						that.$queue.showToast('遇到错误无法打开！');
					}
				})
			},
			// 拒绝隐私协议
			exitMiniProgram() {
				// 直接退出小程序
				wx.exitMiniProgram()
			},
			// 同意隐私协议
			handleAgreePrivacyAuthorization() {
				// this.$refs.popusAuthorization.close();
				this.popusAuthorization = false
			},


			getBackImageList() {
				this.$Request.getT('/app/banner/selectBannerList?state=-1&classify=5').then(res => {
					if (res.code === 0) {
						this.backgroundImage = res.data[0].imageUrl;
					}
				});
			},
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.invitationCode = res.data.invitationCode
						this.isSafetyMoney = res.data.isSafetyMoney
						uni.setStorageSync('isAuthentication', res.data.isAuthentication)
						uni.setStorageSync('avatar', res.data.avatar)
						uni.setStorageSync('invitationCode', res.data.invitationCode)
						uni.setStorageSync('zhiFuBao', res.data.zhiFuBao)
						uni.setStorageSync('zhiFuBaoName', res.data.zhiFuBaoName)
					}
				});
			},


			// 开启订阅消息
			openMsg() {
				var that = this
				uni.getSetting({
					withSubscriptions: true, //是否获取用户订阅消息的订阅状态，默认false不返回
					success(ret) {
						if (ret.subscriptionsSetting.itemSettings) {
							uni.setStorageSync('sendMsg', true)
							uni.openSetting({ // 打开设置页 
								success(rea) {
									console.log(rea.authSetting)
								}
							});
						} else { // 用户没有点击“总是保持以上，不再询问”则每次都会调起订阅消息
							uni.setStorageSync('sendMsg', false)
							uni.showModal({
								title: '提示',
								content: '为了更好的体验,请绑定消息推送',
								confirmText: '确定',
								cancelText: '取消',
								success: function(res) {
									if (res.confirm) {
										wx.requestSubscribeMessage({
											tmplIds: that.arr,
											success(re) {
												var datas = JSON.stringify(re);
												if (datas.indexOf("accept") != -1) {
													uni.setStorageSync('sendMsg', true)
												}
											},
											fail: (res) => {
												console.log(res)
											}
										})
										that.showModal = false
									} else if (res.cancel) {
										that.showModal = true
									}
								}
							})
						}
					}
				})
			},
			getIsVip() {
				this.$Request.get("/app/UserVip/isUserVip").then(res => {
					if (res.code == 0) {
						this.isVip = res.data
						uni.setStorageSync('isVIP', res.data)
					}
				});
			},

			//获取轮播图
			getBannerList() {
				this.$Request.get("/app/banner/selectBannerList", {
					classify: 1
				}).then(res => {
					if (res.code == 0) {
						this.swiperList = res.data
					}
				});
			},

			// 传进数组和指定个数，进行拆分
			chunk: function(array, size) {
				//获取数组的长度，如果你传入的不是数组，那么获取到的就是undefined
				const length = array.length
				//判断不是数组，或者size没有设置，size小于1，就返回空数组
				if (!length || !size || size < 1) {
					return []
				}
				//核心部分
				let index = 0 //用来表示切割元素的范围start
				let resIndex = 0 //用来递增表示输出数组的下标

				//根据length和size算出输出数组的长度，并且创建它。
				let result = new Array(Math.ceil(length / size))
				//进行循环
				while (index < length) {
					//循环过程中设置result[0]和result[1]的值。该值根据array.slice切割得到。
					result[resIndex++] = array.slice(index, (index += size))
				}
				//输出新数组
				return result
			},

			//获取列表
			getlist() {
				this.status = 'loading';
				let sort = ''
				if (this.sxIndex == 0) {
					sort = this.sxTab[this.sxIndex].isUp ? 2 : 1
				} else if (this.sxIndex == 1) {
					sort = this.sxTab[this.sxIndex].isUp ? 4 : 3
				}
				console.log(sort)
				this.$Request.get("/app/help/selectNewHelpOrderList", {
					page: this.page,
					limit: this.limit,
					sort: sort, //1 佣金最大 2佣金最小 3时间最新 4时间最远
					status: 1,
				}).then(res => {
					if (res.code == 0) {
						this.pages = res.data.totalPage
						if (this.pages > this.page) {
							this.status = 'loading';
						} else {
							this.status = 'nomore';
						}
						res.data.list.forEach(d => {
							d.createTime = this.getDateDiff(d.createTime);
						})
						if (this.page == 1) {
							this.list = res.data.list
						} else {
							this.list = [...this.list, ...res.data.list]
						}
					}
					uni.stopPullDownRefresh();
				});
			},

			// 跳转游戏列表
			goNav(item) {
				// #ifdef MP-WEIXIN
				if (uni.getStorageSync('sendMsg')) {
					console.log('授权+1')
					wx.requestSubscribeMessage({
						tmplIds: this.arr,
						success(re) {
							var datas = JSON.stringify(re);
							if (datas.indexOf("accept") != -1) {
								console.log(re)
							}
						},
						fail: (res) => {
							console.log(res)
						}
					})
				}
				// #endif

				if (item.name === '跳转小程序') {
					// #ifdef MP-WEIXIN
					let wxitem = item.describes.split('~');
					uni.navigateToMiniProgram({
						appId: wxitem[0],
						path: wxitem[1],
						envVersion: 'release',
						success(res) {
							// 打开成功
							console.log(res);
						}
					})
					return;
					// #endif
				}

				if (item.url === '全部服务') {
					uni.switchTab({
						url: '/pages/classification/classification'
					})
					return;
				}
				if (item.url.indexOf('/pages/') !== -1 || item.url.indexOf('/my/') !== -1 || item.url.indexOf(
						'/package/') !== -1) {
					uni.navigateTo({
						url: item.url
					});
				} else {
					//#ifndef H5
					uni.navigateTo({
						url: '/pages/index/webView?url=' + item.url
					});
					//#endif
					//#ifdef H5
					window.location.href = item.url;
					//#endif
				}
			},

			// 跳转搜索
			goSearch() {
				if (uni.getStorageSync('sendMsg')) {
					console.log('授权+1')
					wx.requestSubscribeMessage({
						tmplIds: this.arr,
						success(re) {
							// console.log(JSON.stringify(re), 111111111111)
							var datas = JSON.stringify(re);
							if (datas.indexOf("accept") != -1) {
								console.log(re)
							}
						},
						fail: (res) => {
							console.log(res)
						}
					})
				}
				uni.navigateTo({
					url: '/pages/index/search/index'
				});
			},
			getDateDiff(data) {
				// 传进来的data必须是日期格式，不能是时间戳
				//var str = data;
				//将字符串转换成时间格式
				var timePublish = new Date(data);
				var timeNow = new Date();

				var minute = 1000 * 60;
				var hour = minute * 60;
				var day = hour * 24;
				var month = day * 30;
				var result = "2";

				var diffValue = timeNow - timePublish;
				var diffMonth = diffValue / month;
				var diffWeek = diffValue / (7 * day);
				var diffDay = diffValue / day;
				var diffHour = diffValue / hour;
				var diffMinute = diffValue / minute;

				if (diffMonth > 3) {
					result = timePublish.getFullYear() + "-";
					result += timePublish.getMonth() + "-";
					result += timePublish.getDate();
				} else if (diffMonth > 1) { //月
					// result = data.substring(0, 16);
					result = parseInt(diffMonth) + "月前发布";
				} else if (diffWeek > 1) { //周
					// result = data.substring(0, 16);

					result = parseInt(diffWeek) + "周前发布";
				} else if (diffDay > 1) { //天
					// result = data.substring(0, 16);

					result = parseInt(diffDay) + "天前发布";
				} else if (diffHour > 1) { //小时
					result = parseInt(diffHour) + "小时前发布";
				} else if (diffMinute > 1) { //分钟
					result = parseInt(diffMinute) + "分钟前发布";
				} else {
					result = "刚刚发布";
				}
				return result;
			},
		},
		onReachBottom: function() {
			if (this.pages >= this.page) {
				this.page = this.page + 1;
				this.getlist();
			} else {
				uni.showToast({
					title: '已经到底了~',
					icon: 'none'
				})
			}

		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getlist();
		},
	}
</script>

<style lang="scss">
	page {
		background-color: #F7F7F7;
	}

	.bgColorTop {
		width: 100%;
		background: #ffffff;
		position: relative;
	}

	.bgColorTop::before {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(0deg, #EFF9F8 0%, #DEFFF8 100%);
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
		background: linear-gradient(to bottom, transparent, #F7F7F7);
		/* 垂直渐变，结束颜色为透明 */
		z-index: 2;
		/* 确保在水平渐变之上 */
	}

	.search {
		background: #DEFFF8;
		padding: 20rpx 30rpx;

		.searchbox {
			background: #FFFFFF;
			border-radius: 10rpx;
			height: 68rpx;
			display: flex;
			align-items: center;
			padding: 0 30rpx;

			text {
				font-weight: 400;
				font-size: 24rpx;
				color: #999999;
				margin-left: 10rpx;
			}
		}
	}

	.searchboxs {
		background: #f4f4f4 !important;
	}

	.bg {
		background: #ffffff;
	}

	.radius {
		border-radius: 24rpx;
	}

	.fw {
		width: 100%;
		display: flex;
		justify-content: center;
		align-items: flex-end;
		position: relative;
		z-index: 9;
		padding: 0rpx 0 20rpx;

		.fw-box {
			width: 686rpx;
			border-radius: 24rpx;
			position: relative;
			z-index: 9;

		}
	}

	.indexHead {
		margin: 20rpx 30rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;

		.indexHeadTit {
			 
			font-weight: 800;
			font-size:32rpx;
			color: #1A1A1A;
		}

		.indexHead_xs {
			display: flex;

			.xsItemAct {}

			.xsItem {
				display: flex;
				margin-left: 50rpx;
			}

			.xsItemTit {
				 
				font-weight: 500;
				font-size: 28rpx;
				color: #999999;
			}

			.xsItemIcon {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
				margin-left: 10rpx;

				image {
					width: 14rpx;
					height: 9rpx;

				}
			}
		}
	}

	.listItem {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;

		.listItem_title {
			 
			font-weight: bold;
			font-size: 32rpx;
			color: #1F1F1F;
			display: -webkit-box;
			-webkit-line-clamp: 2;
			-webkit-box-orient: vertical;
			overflow: hidden;
		}

		.listItem_tit {
			 
			font-weight: 500;
			font-size: 24rpx;
			color: #999999;
		}

		.listItem_price {
			 
			font-weight: 800;
			font-size: 32rpx;
			color: #FE2424;
		}

		.listItem_line {
			width: 100%;
			height: 1rpx;
			background: #E6E6E6;
			margin: 20rpx;
		}

		.listItem_btn {
			width: 160rpx;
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
</style>