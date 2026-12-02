<template>
	<view>
		<!-- 顶部标题栏 -->
		<view class="head">
			<!-- :title-color="isTop?'#000':'#FFFFFF'" -->
			<u-navbar @leftClick="leftClick" :back-icon-color="isTop?'#000':'#FFFFFF'" title-color="#333333"
				:title="title" :background="!isTop?background:backgrounds" :safeAreaInsetTop="true"
				:border-bottom="false">
			</u-navbar>
		</view>
		<!-- 背景图 -->
		<view class="myBgImgs">
			<view>

				<view v-if="swiperImage" style="position: relative;">
					<image lazy-load="true" fade-show="true" :src="swiperImage" style="width: 100%; height:500upx;"
						mode="aspectFill"></image>
					<view class="bgColor" @click="openpopup(swiperImage)"></view>
				</view>
				<view v-else style="position: relative;">
					<image lazy-load="true" fade-show="true" :src="bgImage" style="width: 100%; height:500upx;"
						mode="aspectFill">
					</image>
					<view class="bgColor" @click="openpopup(bgImage)"></view>
				</view>
			</view>
		</view>
		<view class="infoCot">

			<view class="userbg">
				<view class="userInfos-top flex ">
					<view class="userInfos-top-r">
						<image @click="priveImgs(0,[userInfo.avatar])"
							:src="userInfo && userInfo.avatar?userInfo.avatar:logo" mode="aspectFill"></image>
					</view>

				</view>
				<!-- 联系/关注 -->
				<view v-if="userId != byUserId&&isFj!=2" class="userInfos-btns ">
					<view class="userInfos-btns-i" @click="goChat">联系TA</view>
					<!-- 关注 -->
					<view class="userInfos-btns-gz margin-left-sm" @click="guanzhu">
						{{isfollow?'已关注':'+关注'}}
					</view>

				</view>
				<view class="userInfos-name" :style="userId != byUserId&&isFj!=2?'':'margin-top:120rpx'">
					{{userInfo.userName?userInfo.userName:''}}
				</view>
				<!-- 个人简介 -->
				<view class="userInfos-content flex">
					{{userInfo && userInfo.details?userInfo.details:'TA很懒，没有留下介绍'}}
				</view>

				<view class="flex margin-top-sm">
					<view class="infonum">
						<text>{{isFj!=2?userInfo.attention:'0'}}</text>
						关注
					</view>
					<view class="infonum margin-left">
						<text>{{isFj!=2?userInfo.fans:'0'}}</text>
						粉丝
					</view>

				</view>
			</view>
		</view>

		<block>
			<view class="jinyongbix " v-if="isFj==2">
				<image src="../static/jinyong.png" mode="widthFix"></image>
			</view>
		</block>
		<block v-if="isFj!=2">
			<!-- TA的动态 -->
			<view class=" ">
				<view class=" ">
					<Head bgColor="#FFFFFF" :list="myDtList" @click="clickItem" :currents="0">
					</Head>
				</view>
				<view class="empty" v-if="myDtList.length == 0">
					<image src="/static/images/index/empty.png" mode="widthFix"></image>
					<view class="empty-txt">
						暂无数据
					</view>
				</view>
				<u-loadmore v-if="myDtList.length>2" :status="status" />
			</view>
		</block>

		<tki-qrcode ref="qrcode" :val="urls" :size="200" background="#FFFFFF" foreground="#000000" pdground="#000000"
			:onval="true" :loadMake="true" @result="qrR" :show="false"></tki-qrcode>
		<view class="cu-modal" :class="modalName == 'Image' ? 'show' : ''" @tap="hideModal">
			<view class="cu-dialog" v-if="imgSrc && erweimapath && haibaoShow" @tap="hideModal">
				<view class="bg-img">
					<wmPoster @success="posterSuccess" :imgSrc="imgSrc" :avatar="order.imageUrl"
						:isActivity="isActivity" :sex="order.sex" :age="order.age" :userName="order.nickName"
						:hdAdd="order.address" :hdTime="order.activityDate" :Referrer="'我的邀请码:'+invitationCode"
						:QrSrc="erweimapath" :Title="order.content" :LineType="false"></wmPoster>
				</view>
			</view>
		</view>

		<u-popup v-model="bgshow" @close="bgshow = false" mode="bottom" border-radius="24">
			<view class="padding-sm" style="height: 680rpx;padding-bottom: 120rpx;">
				<view class="text-lg text-center padding-bottom-sm">选择背景图</view>
				<scroll-view :scroll-top="0" scroll-y="true" class="scroll-Y">
					<view class="scroll-view-item ">
						<radio-group >
							<view class="flex align-center flex-wrap">


								<view v-for="(item,index) in swiperList" :key="index" class=""
									style="width: 208rpx;height: 208rpx;margin-bottom: 12rpx;position: relative;margin-right:15rpx;margin-left:16rpx"
									@click.stop="saveImg(item.imageUrl)">
									<image :src="item.imageUrl" style="width: 100%;height: 100%;border-radius: 12rpx;"
										mode="aspectFill"></image>
									<view style="position: absolute;top: 10rpx;right: 10rpx;">
										<!-- <u-radio-group v-model="item.radiovalue" @change="groupChange(item)">
										<u-radio :customStyle="{marginBottom: '0px'}">
										</u-radio>
									</u-radio-group> -->

										<radio :value="item.value" :checked="item.radiovalue" style="transform:scale(0.7)" @click.stop="groupChange(item)"/>
									</view>
								</view>
								<view @click="uploadMyImage()" class="flex align-center justify-center radius"
									style="background: #F5F5F5;width: 208rpx;height: 208rpx;margin-bottom: 12rpx;border-radius: 12rpx;margin-right:15rpx;margin-left:16rpx">
									<view class="text-center">
										<image src="../../static/images/index/addimage.png"
											style="width: 54rpx;height: 47rpx;">
										</image>
										<view style="font-size: 24rpx;color: #C2C2C2;">添加展示图</view>
									</view>
								</view>
							</view>
						</radio-group>

					</view>
				</scroll-view>

			</view>
		</u-popup>

		<u-popup :show="isShow" @close="closepp" :round="24" :closeOnClickOverlay="true">
			<view class="" style="background: #F5F5F5;border-radius: 24rpx;padding:40rpx 30rpx 30rpx;">
				<!-- <view class="popupbtn" @click="saveLH()">
						<image src="../static/lahei.png" style="width: 50rpx;height: 50rpx;"></image>
						<text v-if="stateLH">移除黑名单</text>
						<text v-if="!stateLH">加入黑名单</text>
					</view> -->

				<view class="popupbtn" @click="goTousu()">
					<image src="../static/tousu.png" style="width: 50rpx;height: 50rpx;"></image>
					投诉
				</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	import Head from '../../components/Head.vue'
	import empty from '../../components/empty.vue'
	import wmPoster from '@/components/wm-poster/wm-posterhd.vue';
	import configdata from '@/common/config.js';

	export default {
		components: {
			empty,
			Head,
			wmPoster,
		},
		data() {
			return {
				background: {
					backgroundColor: "rgba(255,255,255,0)",
				},
				backgrounds: {
					backgroundColor: "#ffffff",
				},


				status: 'loadmore',
				inactiveStyle: {
					color: '#868484'
				},
				activeStyle: {
					color: '#000000'
				},
				userId: '', //自己的userId
				logo: '../../static/logo.png',
				byUserId: '', //用户userId
				activityCount: 0, //累计参加搭子次数
				catCount: 0, //累计当猫次数
				mouseCount: 0, //累计当鼠次数
				arrestCount: 0, //累计抓捕次数
				userInfo: {}, //用户信息

				isfollow: false, //是否关注


				page: 1,
				pages: 1,
				limit: 10,

				myDtList: [], //动态数据

				isTop: false,
				title: '',
				tuiguang: '', //分享文字
				bgImg: '', //分享背景图
				swiperList: [],
				bgImage: '',
				swiperImage: '',

				urls: '',
				haibaoImg: null,
				haibaoShow: false,
				erweimapath: '',
				modalName: '',
				order: {},
				imgSrc: '',
				bgshow: false,
				isShow: false,
				stateLH: false,
				isActivity: false,

				chatConversationId: '',
				isFj: -1
			}
		},
		onShareAppMessage(res) {
			if (res.from == 'button') {
				return {
					path: '/my/detail/listDetails?invitation=' + this.invitationCode + '&talkId=' + res.target.dataset
						.goodsId, //这是为了传参   onload(data){let id=data.id;} 
					title: res.target.dataset.imType,
					imageUrl: this.bgImg
				}
			} else {
				return {
					path: '/my/gird/zhuye?invitation=' + this.invitationCode + '&userId=' + this
						.byUserId, //这是为了传参   onload(data){let id=data.id;} 
					title: this.tuiguang,
					imageUrl: this.bgImg
				}
			}
		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			return {
				path: '/my/gird/zhuye?invitation=' + this.invitationCode + '&userId=' + this
					.byUserId, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.bgImg
			}
		},
		//判断是否触底
		onPageScroll(e) {
			if (e.scrollTop > 140) {
				this.isTop = true
				this.title = this.userInfo.userName
			} else {
				this.isTop = false
				this.title = ''
			}
		},
		onLoad(option) {
			this.$Request.getT('/app/common/type/116').then(res => { //分享文字
				if (res.code === 0) {
					if (res.data && res.data.value) {
						this.tuiguang = res.data.value;
					}
				}
			});
			this.$Request.getT('/app/common/type/313').then(res => { //分享图片配置 
				if (res.code === 0) {
					if (res.data && res.data.value) {
						this.bgImg = res.data.value;
					}
				}
			});

			// #ifdef MP-WEIXIN
			if (option.scene) {
				const scene = decodeURIComponent(option.scene);
				this.$queue.setData('inviterCode', scene.split(',')[0]);
				this.byUserId = scene.split(',')[1]
			}
			// #endif
			this.invitationCode = uni.getStorageSync('invitationCode')
			this.userId = uni.getStorageSync('userId')
			//获取并储存当前用户的userid
			if (option.userId) {
				if (!this.byUserId) {
					this.byUserId = option.userId
				}

				//获取用户信息
				this.getByUserInfo()
				//查询关注状态



				this.getTaskList();
				//获取动态
				let dats = {
					byUserId: this.byUserId,
					userId: this.userId,
					state: 300
				}
				this.$Request.postJson('/app/message/insertMessage', dats).then(res => { //userId 传对方 byUserId 传你自己
					if (res.code == 0) {}
				});
			}
			if (this.userId) {
				this.getguanzhu()
			}

			this.$Request.getT('/app/common/type/141').then(res => { //H5是否分享app页面
				if (res.code === 0) {
					if (res.data && res.data.value && res.data.value == '是') {
						this.$Request.getT('/app/common/type/25').then(ress => { //app下载地址
							if (ress.code === 0) {
								if (ress.data && ress.data.value) {
									this.urls = ress.data.value;
								}
							}
						});
					} else {
						this.urls = this.$queue.publicYuMing() + '/my/gird/zhuye?invitation=' + this
							.invitationCode + '&userId=' + this.byUserId;
					}
				}
			});
		},
		onShow() {

			this.checkLH();

		},
		onReachBottom: function() {
			if (this.page < this.pages) {
				this.page += 1
				this.status = 'loading'
				this.getTaskList()
			} else {
				this.status = 'nomore'
			}
		},
		onPullDownRefresh: function() {
			this.page = 1
			this.getTaskList()
		},
		methods: {

			gxweizhi() {
				if (this.byUserId == this.userId) {
					let that = this
					uni.getLocation({
						success(ret) {
							that.getLatAndLngAddress(ret.latitude, ret.longitude)
						},
						fail(err) {
							uni.showToast({
								title: '获取位置失败',
								icon: 'none'
							})
						}
					})
				}

			},
			//根据经纬度获取地址
			getLatAndLngAddress(lat, lng) {
				uni.showLoading({
					title: '更新位置中...'
				})
				let data = {
					lat: lat,
					lng: lng,
				}
				this.$Request.get('/app/Login/selectAddress', data).then(res => {
					if (res.code == 0) {
						// this.latitude = lat
						// this.longitude = lng
						// this.address = res.data.addressComponent.address
						// this.province = res.data.addressComponent.province
						// this.city = res.data.addressComponent.city
						// this.district = res.data.addressComponent.county
						let datas = {
							city: res.data.addressComponent.city,
							province: res.data.addressComponent.province
						}
						this.$Request.post('/app/user/updateUserCity', datas).then(ret => {
							if (ret.code == 0) {
								// this.latitude = lat
								// this.longitude = lng
								// this.address = res.data.addressComponent.address
								// this.province = res.data.addressComponent.province
								// this.city = res.data.addressComponent.city
								// this.district = res.data.addressComponent.county
								this.getByUserInfo()

							} else {
								uni.showToast({
									title: ret.msg,
									icon: 'none'
								})
							}
							uni.hideLoading()
						})

					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				})
			},
			closepp() {
				this.isShow = false
			},
			goTousu() {
				if (uni.getStorageSync('token')) {
					this.isShow = false
					uni.navigateTo({
						url: '/my/order/complain?byUserId=' + this.userId + '&platform==2&platformId=' + this
							.byUserId
					});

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
			//加入黑名单
			saveLH() {
				let that = this;
				let content
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					});
					return
				}
				if (that.stateLH) {
					content = '是否将当前用户移出黑名单？';
				} else {
					content = '是否将当前用户加入黑名单？';
				}
				let data = {
					byUserId: this.byUserId
				}
				that.isShow = false
				uni.showModal({
					title: '提示',
					content: content,
					success: function(res) {
						if (res.confirm) {
							console.log('用户点击确定');
							that.$Request.postT('/app/blacklist/insertBlacklist', data).then(res => {
								if (res.code == 0) {
									if (that.stateLH) {
										that.$queue.showToast('已成功将当前用户移除黑名单！')
									} else {
										that.$queue.showToast('已成功将当前用户加入黑名单中，如需移除请前往黑名单中移除！')
									}

									that.checkLH();

								} else {
									that.$queue.showToast(res.msg);
								}
							});
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				})

			},
			checkLH() {
				this.$Request.getT('/app/blacklist/selectBlacklistByUserId?byUserId=' + this.byUserId).then(res => {
					if (res.code == 0 && res.data) {
						this.stateLH = true;
					} else {
						this.stateLH = false;
					}
				});
			},
			openShow() {
				this.isShow = true
			},
			getBgImg() {
				this.$Request.get("/app/banner/selectBannerList", {
					classify: 30
				}).then(res => {
					if (res.code == 0) {
						let arr = []
						res.data.forEach(d => {
							d.radiovalue = false
							d.imageUrl = d.imageUrl
							arr.push(d)
						})
						this.swiperList = arr
						if (res.data.length != 0) {
							this.bgImage = res.data[0].imageUrl
						}


					}
				});
			},
			groupChange(n) {
				console.log('groupChange', n);
				let userBackgroundImage = n.imageUrl
				this.$Request.postJson("/app/user/updateUser", {
					userBackgroundImage: userBackgroundImage
				}).then(res => {
					if (res.code === 0) {
						uni.showToast({
							title: '切换成功',
							icon: "none"
						})
						this.getByUserInfo()
						this.bgshow = false
					} else {
						uni.showToast({
							title: res.msg,
							icon: "none"
						})
					}
				})

			},
			// 查看图片
			saveImg(photoImg) {
				let imgsArray = [];
				imgsArray[0] = photoImg;
				uni.previewImage({
					current: 0,
					urls: imgsArray
				});
			},
			openpopup(bgImage) {

				if (this.userId == this.byUserId) {
					if (uni.getStorageSync('token')) {
						this.getBgImg()
						this.bgshow = true
					} else {
						uni.navigateTo({
							url: '/pages/public/login'
						})
					}

				} else {
					this.saveImg(bgImage)
				}
			},
			uploadMyImage(bgImage) {
				let that = this
				that.bgshow = false
				uni.chooseImage({
					count: 1,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.showLoading({
								title: '加载中'
							});
							uni.uploadFile({ // 上传接口
								// url: that.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									uni.hideLoading();
									let url = JSON.parse(uploadFileRes.data)
									if (url.code == 0) {
										that.$Request.postJson("/app/user/updateUser", {
											userBackgroundImage: url.data
												.toString(),
										}).then(res => {
											if (res.code === 0) {
												uni.showToast({
													title: '上传成功',
													icon: "none"
												})
												that.getByUserInfo()
											} else {
												uni.showToast({
													title: res.msg,
													icon: "none"
												})
											}
										})
									} else {
										uni.showToast({
											title: url.msg,
											icon: 'none',
											duration: 2000
										})
									}

								}
							});
						}
					}
				})
			},

			//预览图片
			priveImgs(index, url) {
				uni.previewImage({
					current: index,
					urls: url
				})
			},
			//跳转搭子详情
			goDetail(e) {
				uni.navigateTo({
					url: '/pages/index/gameDetail?activityId=' + e.activityId
				});
			},
			//点赞
			saveLove(talkId, item) {
				let userId = this.$queue.getData('userId');
				let data = {
					talkId: talkId,
					userId: userId
				}
				this.$Request.postJson('/app/gambit/saveGoodTalk', data).then(res => {
					if (res.status == 0) {
						// this.page = 1;
						// this.getTaskList();
						if (item.goodTalkByUserCount == 1) {
							item.goodTalkByUserCount = 0
						} else {
							item.goodTalkByUserCount = 1
						}

					} else {
						this.$queue.showToast(res.msg);
					}
				});
			},
			// 查看图片
			saveImgs(photoImg, index) {
				uni.previewImage({
					current: index,
					urls: photoImg
				});
			},
			//动态操作
			clickItem: function(options) {
				console.log(options)
				if (options.index == 0) {
					uni.navigateTo({
						url: '/my/detail/listDetails?talkId=' + this.myDtList[options.id].talkId
					});
				} else if (options.index == 2) {
					let token = this.$queue.getData('token');
					if (!token) {
						uni.navigateTo({
							url: '/pages/public/login'
						});
						return;
					}
					this.guanzhu(this.myDtList[options.id].userId, this.myDtList[options.id]);
				} else if (options.index == 3) {
					this.saveLove(this.myDtList[options.id].talkId, this.myDtList[options.id]);
				} else if (options.index == 6) {
					uni.navigateTo({
						url: '/pages/index/gameDetail?activityId=' + this.myDtList[options.id].activityId
					})
				} else if (options.index == 7) { //点击放大查看图片
					this.saveImgs(this.myDtList[options.id].imgleng, options.ind)
				} else if (options.index == 9) { //分享
					console.log(this.myDtList[options.id])
					if (this.myDtList[options.id].activity) {
						this.isActivity = true
					} else {
						this.isActivity = false
					}

					this.$Request.getT('/app/common/type/313').then(res => { //分享图片配置
						if (res.code === 0) {
							if (res.data && res.data.value) {
								this.imgSrc = res.data.value
							}
						}
					});

					this.order = this.myDtList[options.id]
					if (this.order.activity && this.order.activity.activityDate) {
						this.order.activityDate = this.order.activity.activityDate.substring(0, 16)
					} else {
						this.order.activityDate = ''
					}

					let that = this
					// #ifdef APP
					//app分享 跳转小程序
					let userUrl = uni.getStorageSync('userUrl')
					let wxAppid = uni.getStorageSync('wxAppid')
					uni.share({
						provider: "weixin",
						scene: "WXSceneSession", //分享到聊天界面
						type: 5, //weixin  小程序
						imageUrl: that.imgSrc,
						title: that.order.content,
						miniProgram: {
							id: wxAppid, //微信小程序原始id
							// path: 'pages/haodian/index', //点击链接进入的页面
							path: 'my/detail/listDetails?invitation=' + that.invitationCode + '&talkId=' + that
								.myDtList[options.id].talkId,
							type: 0, //微信小程序版本类型，可取值： 0-正式版； 1-测试版； 2-体验版。 默认值为0。
							webUrl: userUrl //兼容低版本的网页链接
						},
						success: function(res) {
							console.log("success:" + JSON.stringify(res));
						},
						fail: function(err) {
							console.log("fail:" + JSON.stringify(err));
						}
					});
					// #endif
					// #ifndef APP
					uni.downloadFile({
						url: that.config("APIHOST1") +
							'/app/invite/mpCreateQr?page=my/detail/listDetails&invitation=' + that
							.invitationCode + ',' + that.myDtList[options.id].talkId,
						success: (res2) => {
							console.log(res2)
							that.erweimapath = res2.tempFilePath
						},
						fail: err => {
							console.log(err)
							uni.hideLoading();
							uni.showToast({
								title: '海报制作失败，图片下载失败',
								icon: 'none'
							});
						},
						complete: com => {
							console.log(com)
							uni.showToast({
								title: com,
								icon: 'none'
							});
						},
					});
					that.showModal()
					// #endif

				} else if (options.index == 11) { //查看位置
					this.openMap(this.myDtList[options.id].latitude, this.myDtList[options.id].longitude, this
						.myDtList[options.id]
						.address)
				} else if (options.index == 12) { //去投诉
					let talkId = this.myDtList[options.id].talkId
					let userId = this.myDtList[options.id].userId
					uni.navigateTo({
						url: '/my/order/complain?byUserId=' + userId + '&platform=3&platformId=' + talkId
					});
				} else if (options.index == 13) { //联系ta
					let byUserId = this.myDtList[options.id].userId
					let userName = this.myDtList[options.id].nickName

					this.goChat(byUserId, userName)
				} else if (options.index == 18) { //跳转圈子
					// console.log(options.id, '99')
					uni.navigateTo({
						url: '/my/circle/detail?circleId=' + this.myDtList[options.id].groupPlanId
					})

				}
			},
			// 一键导航
			openMap(latitude, longitude, address) {
				uni.openLocation({
					latitude: latitude - 0, //要去的纬度-地址       
					longitude: longitude - 0, //要去的经度-地址
					name: address, //地址名称
					address: address, //详细地址名称
					success: function() {
						console.log('导航成功');
					},
					fail: function(error) {
						console.log(error)
					}
				});
			},
			showModal() {
				this.showShare = false
				if (!this.haibaoImg) {
					this.haibaoShow = true;
					this.$queue.showLoading('海报生成中...');
				} else {
					this.modalName = 'Image';
				}
			},
			qrR(path) {
				// #ifdef H5
				this.erweimapath = path;
				// #endif


			},
			posterSuccess(haibaoImg) {
				this.haibaoImg = haibaoImg;
				this.modalName = 'Image';
			},
			hideModal() {
				this.modalName = null;
			},
			//获取我的动态
			getTaskList() {
				let userId = this.$queue.getData('userId') ? this.$queue.getData('userId') : '';
				this.$Request.getT('/app/gambit/selectTalkPage?page=' + (this.page - 1) + '&size=' + this.limit +
					'&byUserId=' +
					userId + '&userId=' + this.byUserId + '&followUserId=' + 0).then(res => {
					uni.stopPullDownRefresh()
					if (res.status == 0) {
						this.pages = res.data.page.pages
						if (this.page + 1 < this.pages) {
							this.status = 'loadmore'
						} else {
							this.status = 'nomore'
						}
						var time = []
						res.data.list.forEach(d => {

							d.createTime = this.getDateDiff(d.createTime);
							if (d.createTime === time) {
								d.createTime = '';
							} else {
								time = d.createTime;
							}

							if (d.distance) {
								if (d.distance >= 1000) {
									d.distance = Number(d.distance / 1000).toFixed(2) + 'km'
								} else {
									d.distance = Number(d.distance).toFixed(2) + 'm'
								}
							} else {
								d.distance = 0
							}
							let imgarr = []
							d.imgleng = []
							if (d.img) {
								d.img.split(',').forEach((dite, ind) => {
									if (dite) {
										imgarr.push(dite)
										d.imgleng.push(dite)
									}
								})
								d.img = imgarr.splice(0, 3)
							}
							if (d.isWangZhe) {
								d.isWangZhe = d.isWangZhe.split(',')
							}
						})
						if (this.page = 1) {
							this.myDtList = res.data.list
						} else {
							this.myDtList = [...this.myDtList, ...res.data.list]
						}
					}
					uni.hideLoading();
				});
			},
			//返回上一页
			leftClick() {
				// var page = pages[pages.length - 2];
				var pages = getCurrentPages();
				console.log(pages)
				if (pages.length > 1) {
					uni.navigateBack()
				} else {
					uni.switchTab({
						url: '/pages/haodian/index'
					})
				}
				// uni.navigateBack()
			},


			//查询关注状态
			getguanzhu() {
				this.$Request.getT("/app/userFollow/selectFollowUser?followUserId=" + this.byUserId).then(res => {
					if (res.code == 0) {
						this.isfollow = res.data
					}
				});
			},
			//关注/取消关注
			guanzhu() {
				if (uni.getStorageSync('token')) {
					this.$Request.get("/app/userFollow/insert", {
						followUserId: this.byUserId
					}).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
							this.getguanzhu()
							this.getTaskList()()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},

			//联系ta
			goChat() {
				if (uni.getStorageSync('token')) {
					this.$Request.postJson("/app/chat/insertChatConversation", {
						focusedUserId: this.byUserId,
						userId: this.userId
					}).then(res => {
						if (res.code == 0) {
							this.chatConversationId = res.data.chatConversationId
							let userName
							if (this.userInfo && this.userInfo.userName) {
								userName = this.userInfo.userName
							} else {
								userName = '聊天'
							}
							uni.navigateTo({
								url: '/pages/msg/chat?chatConversationId=' + res.data
									.chatConversationId +
									'&byUserId=' + this.byUserId + '&byNickName=' + this.userInfo
									.userName
							})

						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},
			//获取用户信息
			getByUserInfo() {
				this.$Request.getT("/app/user/selectUserDetailsByUserId?userId=" + this.byUserId).then(res => {
					if (res.code == 0) {
						this.isFj = res.data.status
						//存储用户信息
						this.userInfo = res.data

						if (res.data.userBackgroundImage) {
							this.swiperImage = res.data.userBackgroundImage
						} else {
							this.getBgImg()
						}

					}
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
					result = data.substring(0, 16);
				} else if (diffWeek > 1) { //周
					result = data.substring(0, 16);
				} else if (diffDay > 1) { //天
					result = data.substring(0, 16);
				} else if (diffHour > 72) { //小时
					// result = parseInt(diffHour) + "小时前";
					result = timePublish.getFullYear() + "-";
					result += timePublish.getMonth() + "-";
					result += timePublish.getDate();
				} else if (diffHour > 1) { //小时
					result = parseInt(diffHour) + "小时前发布";
				} else if (diffMinute > 1) { //分钟
					result = parseInt(diffMinute) + "分钟前发布";
				} else {
					result = "刚刚发布";
				}
				return result;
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
		},


	}
</script>

<style lang="scss">
	page {
		background: #F2F5FA;
	}

	.empty {
		width: 100%;
		text-align: center;
		margin-top: 10rpx;
		background-color: transparent;

		.empty-txt {
			width: 100%;
			text-align: center;
		}
	}

	.manActive {
		color: #FFFFFF !important;
		background-color: #48A0F9 !important;
	}

	.wmanActive {
		background-color: #F948B9 !important;
		color: #FFFFFF !important;
	}

	.myBgImgs {
		width: 100%;
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		z-index: 0;

		image {
			width: 100%;
		}

		.bgColor {
			width: 100%;
			height: 500upx;
			background: linear-gradient(to bottom, transparent 30%, #F2F5FA 100%);
			position: absolute;
			top: 0;
			left: 0;
			right: 0;
			z-index: 9;
		}
	}

	.infoCot {
		margin-top: 200rpx;
		position: relative;
		z-index: 99;
	}


	.userbg {
		background: #FFFFFF;
		border-radius: 24rpx;
		padding: 30rpx;
		position: relative;
		margin: 0 30rpx;

		.userInfos-name {
			font-family: Source Han Sans CN;
			font-weight: 500;
			font-size: 38rpx;
			color: #292929;
			margin-top: 60rpx;
		}

		.userInfos-content {
			 
			font-weight: 500;
			font-size: 28rpx;
			color: #666666;
		}

		.infonum {
			 
			font-weight: 500;
			font-size: 26rpx;
			color: #999999;
			display: flex;
			align-items: center;

			text {
				 
				font-weight: 800;
				font-size: 35rpx;
				color: #1E1E1E;
				margin-right: 10rpx;
			}
		}
	}

	.userInfos-top {
		position: absolute;
		left: 40rpx;
		top: -40rpx;

		.userInfos-top-r {
			width: 168rpx;
			height: 168rpx;
			background: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
			border-radius: 50%;

			image {
				width: 158rpx;
				height: 158rpx;
				border-radius: 50%;

			}
		}

	}

	.userInfos-top-lox {
		padding: 0 30rpx;
		// margin-top: -70rpx;
		background: #FFFFFF;
	}

	.userInfos-top-l {



		.userInfos-top-l-b-x {
			padding: 0rpx 15rpx;
			border-radius: 55rpx;

			height: 38rpx;
			font-family: Microsoft YaHei;
			font-weight: 400;
			font-size: 22rpx;
			color: #FFFFFF;
		}

		.userInfos-top-l-b-xs {
			padding: 4rpx 10rpx;
			border-radius: 55rpx;
			font-size: 22rpx;
		}


	}


	.userInfos-btns {
		display: flex;
		align-items: center;
		justify-content: flex-end;

		.userInfos-btns-gz {
			width: 150rpx;
			height: 60rpx;
			background: #02C87D;
			border-radius: 30rpx;
			 
			font-weight: bold;
			font-size: 24rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}

		.userInfos-btns-i {
			width: 150rpx;
			height: 60rpx;
			background: #000000;
			border-radius: 30rpx;
			 
			font-weight: bold;
			font-size: 24rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
		}
	}


	.userInfos-tabs {
		// margin: 0rpx 0 20rpx 0;
		// padding-bottom: 40rpx;
		background: linear-gradient(to bottom, #FFFFFF 60%, #EAF0F8);
		display: flex;
		align-items: center;
		justify-content: space-between;

		.userInfos-hei {
			width: 20%;
			height: 80rpx;
			margin-right: 30rpx;
			display: flex;
			align-items: center;
			justify-content: flex-end;


			// 拉黑  投诉
			// .titbox {
			// 	width: 200rpx;
			// 	background: #FFFFFF;
			// 	box-shadow: 0px 2px 22px #c3c3c3;
			// 	padding: 15rpx 25rpx;
			// 	border-radius: 24rpx;
			// 	position: absolute;
			// 	top: 90rpx;
			// 	right: 0rpx;
			// 	z-index: 99;


			// 	.bco {
			// 		// display: flex;
			// 		// align-items: center;
			// 		position: relative;
			// 	}

			// 	.line {
			// 		width: 100%;
			// 		height: 1rpx;
			// 		background: #c8c8c8;
			// 		margin: 10rpx auto;
			// 	}


			// }

		}
	}




	.userInfos-list-phone {
		width: 210rpx;
		height: 210rpx;
		border-radius: 14rpx;
		margin-bottom: 20rpx;

		image {
			width: 210rpx;
			height: 210rpx;
			border-radius: 14rpx;

		}
	}

	.listitem {
		// margin: 20rpx 30rpx 10rpx;
		margin-bottom: 20rpx;
		background-color: #FAFAFA;
		border-radius: 16rpx;
		width: 686rpx;
		display: flex;
		padding: 20rpx;

		.item_center {
			width: 500rpx;
		}

		.item_icon {
			width: 94rpx;
			height: 40rpx;
			margin-left: 20rpx;
		}

		.item_name {
			width: 350rpx;
			font-size: 32rpx;
			 
			font-weight: bold;
			color: #171717;
			// text-overflow: ellipsis;
			// overflow: hidden;
			// white-space: nowrap;
		}

		.item_time {
			font-size: 20rpx;
			 
			font-weight: 500;
			color: #999999;
		}

		.item_juese {
			font-size: 24rpx;
			 
			font-weight: 500;
			color: #171717;
		}

		image {
			width: 122rpx;
			height: 94rpx;
			border-radius: 4rpx;
		}
	}

	.popupbtn {
		background: #FFFFFF;
		color: #333333;
		border-radius: 20upx;
		padding: 25upx 30upx;
		margin-bottom: 20rpx;
		display: flex;
		align-items: center;

		image {
			margin-right: 10rpx;
		}
	}

	.scroll-Y {
		height: 500rpx;
	}

	.scroll-view-item {
		height: 500rpx;
	}

	.jinyongbix {
		width: 448rpx;
		height: 397rpx;
		margin: 200rpx auto 0;

		image {
			width: 100%;
			height: 100%;
		}
	}
</style>