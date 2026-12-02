<template>
	<view class=" ">
		<u-navbar title="我的" :is-back="false" :background="background" :border-bottom="false"></u-navbar>


		<view class="bgColorTop">
			<view class="userbox">
				<view class=" userboxite">
					<view class="u-m-r-10 " style="margin-left: 10upx;">
						<image :src="avatar" style="width: 100rpx;height: 100rpx;border-radius: 100rpx;"
							@click="goNav('/pages/my/userinfo')"></image>
					</view>
					<view class="u-flex-1 u-m-l-10 text-white" v-if="!isLogin">
						<view class="u-font-18  text-bold" @click="goNav('/pages/my/userinfo')">
							<view class="margin-right-sm" v-if="XCXIsSelect != '否'">
								<view class="margin-left-sm ">{{userName}}</view>
								<view class="margin-left-sm text-sm" style="font-weight: 500;" v-if="invitationCode">
									ID:{{invitationCode}}</view>
							</view>
						</view>
					</view>
					<view v-else class="text-xl u-p-l-20 text-bold" @click="goLogin('/pages/public/login')">
						登录
					</view>
				</view>
				<view class="iconM" v-if="!isLogin" @click="goLogin('/pages/msg/index')">
					<image src="/static/pw/msg.png" style="width: 50rpx;height: 50rpx;"></image>
					<view class="bage">
						<u-badge :count="Allmessage"></u-badge>
					</view>
				</view>
			</view>

			<view class="vipbox">
				<view class="">
					<view class="viptit">会员中心
						<text v-if="!isVip">未开启</text>
					</view>
					<view class="tit">开启会员中心，获取会员权益</view>
				</view>
				<view v-if="!isVip" class="btn-bg" @click="goNav('/my/vip/index')">去开通
				</view>
				<view v-if="isVip" class="btn-bg" @click="goNav('/my/vip/index')">已开通</view>
			</view>

		</view>




		<view class="boxIt" v-if="!isLogin">
			<view class="boxItInfo" @click="goNav('/my/wallet/qianbao')">
				<view>
					<view class="boxItInfo_Title">我的钱包</view>
					<view class="boxItInfo_Tit">点击查看更多</view>
				</view>
				<image src="/static/images/my/qianbao.png" mode="widthFix"></image>
			</view>
			<view class="boxItInfo_line"></view>
			<view class="boxItInfo " @click="goNav('/my/wallet/baozhengjin')" style="flex:2;">
				<view class="">
					<view class="boxItInfo_Title">保证金</view>
					<view class="boxItInfo_Tit">点击查看更多</view>
				</view>
				<image src="/static/images/my/bzj.png" mode="widthFix"></image>
			</view>

		</view>


		<view class="margin bg " style="border-radius: 18upx;padding-top:45rpx;">
			<view class="flex align-center flex-wrap ">
				<view class=" imageIte" @click="goNav('/my/gird/guanzhu')">
					<image src="../../static/images/my/guanzhu.png" mode="widthFix"></image>
					<view>我的关注</view>
				</view>
				<view class=" imageIte" @click="goNav('/my/order/baojia')">
					<image src="../../static/images/my/baojia.png" mode="widthFix"></image>
					<view>我的报价</view>
				</view>

				<view class="imageIte" @click="goNav('/my/detail/dongtai')">
					<image src="../../static/images/my/mydt.png" mode="widthFix"></image>
					<view>我的动态</view>
				</view>
				<view class="imageIte" @click="goNav('/my/renzheng/index')">
					<image src="../../static/images/my/renzheng.png" mode="widthFix"></image>
					<view>认证中心</view>
				</view>
				<view class="imageIte" @click="goNav('/pages/my/invitationUser')" v-if="XCXIsSelect != '否'">
					<image src="../../static/images/my/yao.png" mode="widthFix"></image>
					<view>邀请好友</view>
				</view>
				<view class="imageIte" @click="goNav('/my/team/team')"
					v-if="yijiyongjin != 0 && XCXIsSelect != '否' && tuandui !='否' ">
					<image src="../../static/images/my/team.png" mode="widthFix"></image>
					<view>我的团队</view>
				</view>
				<view class="imageIte" @click="goNav('/my/feedback/index')" v-if="XCXIsSelect != '否'">
					<image src="../../static/images/my/yijian.png" mode="widthFix"></image>
					<view>意见反馈</view>
				</view>

				<view class="imageIte" @click="goNav('/package/pages/feedbackIndex/feedbackIndex')"
					v-if="XCXIsSelect != '否'">
					<image src="../../static/images/my/help.png" mode="widthFix"></image>
					<view>帮助中心</view>
				</view>
				<view class="imageIte" @click="goNav('/my/setting/mimi')" v-if="XCXIsSelect != '否'">
					<image src="../../static/images/my/yinsi.png" mode="widthFix"></image>
					<view>隐私协议</view>
				</view>
				<view class="imageIte" @click="goNav('/my/setting/xieyi')" v-if="XCXIsSelect != '否'">
					<image src="../../static/images/my/yhxy.png" mode="widthFix" style="width: 42rpx;"></image>
					<view>用户协议</view>
				</view>
				<view class="imageIte" @click="goNav('/my/setting/about')" v-if="XCXIsSelect != '否'">
					<image src="../../static/images/my/about.png" mode="widthFix"></image>
					<view>关于我们</view>
				</view>
				<view class="imageIte" @click="goNav('/my/setting/index')">
					<image src="../../static/images/my/set.png" mode="widthFix"></image>
					<view>设置中心</view>
				</view>
			</view>
		</view>

		<u-tabbar :list="tabbarList" :mid-button="true" bg-color="#FFFFFF" active-color="#02C87D"
			inactive-color="#CCCCCC" :border-top="false">
		</u-tabbar>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				background: {
					// 渐变色
					backgroundImage: 'linear-gradient(45deg, #E1FEF1, #FAFDF2)'
				},


				yijiyongjin: 0,
				avatar: '../../static/logo.png',
				isLogin: true,
				userName: '匿名',

				userId: '',
				isVip: false,
				invitationCode: '', //邀请码

				XCXIsSelect: '是',
				renzheng: false,
				isRz: '',

				tuandui: '否',
				arr: [],
				company: false,
				youhuijuan: 0,

				tabbarList: this.$store.state.list,
				timer: '',

				isVipkg: '否',
				arr1: [],
				Allmessage: 0,
				time: '',
			}
		},
		onLoad() {
			this.XCXIsSelect = this.$queue.getData("XCXIsSelect");
			this.tuandui = this.$queue.getData("tuandui");

			let that = this;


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
			that.$Request.getT('/app/common/type/312').then(res => { //订单状态通知
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr.push(res.data.value)
					}
				}
			})
			that.$Request.getT('/app/common/type/621').then(res => { // 派单成功通知	621
				if (res.code == 0) {
					if (res.data && res.data.value) {
						that.arr1.push(res.data.value)
					}
				}

			})

		},
		onHide() {
			clearInterval(this.time)
		},
		onShow() {
			this.isVipkg = this.$queue.getData('isVipkg');
			this.isRz = uni.getStorageSync("isRz")
			if (this.isRz == 2) {
				this.renzheng = false
			} else {
				this.renzheng = true
			}
			this.userId = uni.getStorageSync('userId')
			if (this.userId) {
				this.isLogin = false
				this.getUserInfo()
				this.getRenZheng()

				this.getAmount()
				this.getIsVip()
				let that = this
				that.Allmessage = uni.getStorageSync('Allmessage')
				that.time = setInterval(function() {
					that.$nextTick(function() {
						that.Allmessage = uni.getStorageSync('Allmessage')
					})
				}, 3000)

			} else {
				this.isLogin = true
				this.userName = '匿名'

				this.isVip = false
				this.zujiCount = 0
				this.Allmessage = 0
				this.avatar = '../../static/logo.png'

			}
		},

		methods: {




			// 跳转商户端
			goshop() {
				let shopAppid = this.$queue.getData('shopAppid')

				//#ifdef MP-WEIXIN 

				if (uni.getStorageSync('sendMsg')) {
					wx.requestSubscribeMessage({
						tmplIds: this.arr,
						success(re) {
							var datas = JSON.stringify(re);
							if (datas.indexOf("accept") != -1) {
								// console.log(re)
							}
						},
						fail: (res) => {
							// console.log(res)
						}
					})
				}

				wx.navigateToMiniProgram({
					appId: shopAppid,
					path: '/pages/index/index',
					envVersion: 'release', // 打开正式版
					success(res) {
						// 打开成功
					},
					fail: function(err) {
						console.log(err);
					}
				})
				// #endif 
				//#ifndef MP-WEIXIN
				uni.showModal({
					title: '商家入驻',
					content: '请打开微信搜索【码兄家政师傅端】入驻',
					showCancel: false,
					cancelText: '',
					confirmText: '我知道了',
					success: res => {},
					fail: () => {},
					complete: () => {}
				});
				// #endif 
			},
			// 跳转师傅端
			goshifu() {
				let shifuAppid = this.$queue.getData('shifuAppid')
				//#ifdef MP-WEIXIN 
				if (uni.getStorageSync('sendMsg')) {
					wx.requestSubscribeMessage({
						tmplIds: this.arr,
						success(re) {
							var datas = JSON.stringify(re);
							if (datas.indexOf("accept") != -1) {
								// console.log(re)
							}
						},
						fail: (res) => {
							// console.log(res)
						}
					})
				}
				wx.navigateToMiniProgram({
					appId: shifuAppid,
					path: '/pages/index/index',
					envVersion: 'release', // 打开正式版
					success(res) {
						// 打开成功
					},
					fail: function(err) {
						console.log(err);
					}
				})
				// #endif 
				//#ifndef MP-WEIXIN
				uni.showModal({
					title: '师傅入驻',
					content: '请打开微信搜索【吉日象 l 家庭维修安装修缮保洁师傅端】入驻',
					showCancel: false,
					cancelText: '',
					confirmText: '我知道了',
					success: res => {},
					fail: () => {},
					complete: () => {}
				});
				// #endif 
			},
			goNavTab(url, index) {
				if (this.userId) {
					// #ifdef MP-WEIXIN
					if (uni.getStorageSync('sendMsg')) {
						wx.requestSubscribeMessage({
							tmplIds: this.arr,
							success(re) {
								var datas = JSON.stringify(re);
								if (datas.indexOf("accept") != -1) {
									// console.log(re)
								}
							},
							fail: (res) => {
								// console.log(res)
							}
						})
					}
					// #endif
					uni.setStorageSync('currentTab', index)
					uni.switchTab({
						url
					})

				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.navigateTo({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},
			goNav(e, name) {
				console.log(e)
				if (this.userId) {
					// #ifdef MP-WEIXIN
					if (uni.getStorageSync('sendMsg')) {
						wx.requestSubscribeMessage({
							tmplIds: this.arr,
							success(re) {
								var datas = JSON.stringify(re);
								if (datas.indexOf("accept") != -1) {
									// console.log(re)
								}
							},
							fail: (res) => {
								// console.log(res)
							}
						})
					}
					// #endif
					uni.navigateTo({
						url: e
					})

				} else {
					uni.showModal({
						title: '提示',
						content: '您还未登录,请先登录',
						success: function(res) {
							if (res.confirm) {
								console.log('用户点击确定');
								uni.navigateTo({
									url: '/pages/public/login'
								})
							} else if (res.cancel) {
								console.log('用户点击取消');
							}
						}
					})
				}
			},

			goLogin(e) {
				uni.navigateTo({
					url: e
				})
			},
			getAmount() {
				this.$Request.get("/app/userBrowse/selectAmount").then(res => {
					if (res.code == 0) {
						this.browse = res.data.browse
						this.fans = res.data.fans
						this.follow = res.data.follow
						this.visitor = res.data.visitor
					}
				});
			},
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.yijiyongjin = res.data.zhiRate ? res.data.zhiRate : 0;
						this.userName = res.data.userName
						this.invitationCode = res.data.invitationCode
						this.avatar = res.data.avatar ? res.data.avatar : '../../static/logo.png'
						this.isAuthentication = res.data.isAuthentication
						if (res.data && res.data.companyId) {
							if (res.data.companyId != 0 && res.data.companyId != 'null') {
								this.company = true
							} else {
								this.company = false
							}
						}

						console.log(this.company)
						uni.setStorageSync('companyId', res.data.companyId)
						uni.setStorageSync('userType', res.data.userType)
						uni.setStorageSync('isAuthentication', res.data.isAuthentication)

						uni.setStorageSync('avatar', res.data.avatar)
						uni.setStorageSync('invitationCode', res.data.invitationCode)
						uni.setStorageSync('zhiFuBao', res.data.zhiFuBao)
						uni.setStorageSync('zhiFuBaoName', res.data.zhiFuBaoName)

					}
				});
			},
			// 个人认证数据
			getRenZheng() {
				let classify
				this.$Request.get("/app/userCertification/queryInsert?classify=" + 1).then(res => {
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

			getIsVip() {
				this.$Request.get("/app/UserVip/isUserVip").then(res => {
					if (res.code == 0) {
						this.isVip = res.data
						uni.setStorageSync('isVIP', res.data)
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

	.radius {
		border-radius: 24rpx;
	}

	.bg {
		background: #FFFFFF;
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
		background: linear-gradient(45deg, #d1fef1, #FAFDF2);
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

	.userbox {
		position: relative;
		z-index: 9;
		padding: 30rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;
	}

	.userboxite {
		display: flex;
		flex-direction: row;
		align-items: center;
	}

	.vipbox {
		position: relative;
		z-index: 9;
		padding: 30rpx 30rpx;
		background: linear-gradient(90deg, #383733 0%, #191511 100%);
		border-radius: 32rpx 32rpx 0rpx 0rpx;
		margin: 0 30rpx;
		display: flex;
		align-items: center;
		justify-content: space-between;

		.viptit {
			font-weight: bold;
			font-size: 34rpx;
			color: #F9E1BC;
		}

		.tit {
			 
			font-weight: 400;
			font-size: 24rpx;
			color: #E1CBAA;
			margin-top: 8rpx;
		}

		.btn-bg {
			width: 156rpx;
			height: 60rpx;
			background: linear-gradient(90deg, #F7D4AB 0%, #FBEAC3 100%);
			border-radius: 28px;
			text-align: center;
			 
			font-weight: bold;
			font-size: 26rpx;
			color: #603119;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}

	.boxIt {
		background: #FFFFFF;
		border-radius: 24rpx;
		display: flex;
		margin: 20rpx 30rpx;
		padding: 40rpx 30rpx;

		.boxItInfo_line {
			width: 1rpx;
			height: 90rpx;
			background: #E6E6E6;
			margin: 0 40rpx;
		}

		.boxItInfo {
			display: flex;
			width: 45%;
			align-items: center;
			justify-content: space-between;


			image {
				width: 62rpx;
				height: 62rpx;
			}

			.boxItInfo_Title {
				 
				font-weight: bold;
				font-size: 30rpx;
				color: #333333;
			}

			.boxItInfo_Tit {
				 
				font-weight: 400;
				font-size: 24rpx;
				color: #999999;
				margin-top: 10rpx;
			}
		}
	}

	.imageIte {
		width: 25%;
		text-align: center;
		margin-bottom: 30rpx;
		 
		font-weight: 500;
		font-size: 26rpx;
		color: #1A1A1A;

		image {
			width: 42rpx;
			height: 46rpx;

		}
	}

	.iconM {
		position: relative;

		.bage {
			position: absolute;
			top:-40rpx;
			right: -30rpx;
		}
	}
</style>