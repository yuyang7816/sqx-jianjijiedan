<template>
	<view style="position: relative;">
		<view class="bgjb">
		</view>
		<view class="flex align-center justify-between feads">
			<view class="flex align-center">
				<view :class="tabIndex == 0 ? 'bgjb_title' : 'bgjb_titles'" @click="qiehuan(0)">推荐</view>
				<view :class="tabIndex == 1 ? 'bgjb_title' : 'bgjb_titles'" @click="qiehuan(1)">关注</view>
			</view>
			<view class="fb_btn" @click="goFt" v-if="XCXIsSelect!='否'">发动态</view>
		</view>
		<view class="list flex  justify-center">
			<view class="list-box">
				<view class="list-box-item">
					<Head v-if="list.length>0" :list="list" @click="clickItem" :currents="0"></Head>
					<!-- 暂无数据 -->
					<block v-if="list.length == 0">
						<view class="flex justify-center" style="margin-top: 200rpx;">
							<image src="/static/images/index/empty.png" style="width: 500rpx;height: 500rpx;">
							</image>
						</view>
						<view class="flex justify-center"
							style="font-size: 32rpx;color: #999999;margin-top: 20rpx;font-weight: 700;">
							暂无数据
						</view>
					</block>

					<u-loadmore :status="status" v-if="list.length!=0" />
				</view>
			</view>
		</view>


		<u-tabbar :list="tabbarList" :mid-button="true" bg-color="#FFFFFF" active-color="#02C87D"
			inactive-color="#CCCCCC" :border-top="false">
		</u-tabbar>
	</view>
</template>

<script>
	import Head from '../../components/Head.vue'
	import empty from '../../components/empty.vue'
	import configdata from '@/common/config.js';
	export default {
		components: {
			empty,
			Head,
		},
		data() {
			return {
				tabbarList: this.$store.state.list,

				shangxianSelect: '否',
				tabIndex: 0,
				tabBars: [{
						name: '全部',
						id: 'hot',
						state: '-1'
					}, {
						name: '关注',
						id: 'yule',
						state: '1'
					}

				],
				gambitId: 0,
				title: '',
				content: '',
				contentImg: '',

				list: [],
				followUserId: 0,

				scrollTop: false,
				page: 0,
				size: 10,
				pages: 0,
				loadingType: 0,
				scrollTop: false,
				status: 'loadmore',

				XCXIsSelect: '否',


				invitationCode: '',
			}
		},
		onShareAppMessage(res) {
			console.log(res)
			if (res.from == 'button') {
				return {
					path: '/my/detail/listDetails?invitation=' + this.invitationCode + '&talkId=' + res.target.dataset
						.goodsId, //这是为了传参   onload(data){let id=data.id;} 
					title: res.target.dataset.imType,
					imageUrl: this.bgImg
				}
			} else {
				return {
					path: '/pages/haodian/index?invitation=' + this
						.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
					title: this.tuiguang,
					imageUrl: this.bgImg
				}
			}

		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			console.log(res)
			return {
				path: '/pages/haodian/index?invitation=' + this.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.tuiguang,
				imageUrl: this.bgImg
			}
		},
		onLoad(d) {
			uni.hideLoading()


			this.XCXIsSelect = this.$queue.getData("XCXIsSelect");
			uni.showLoading({
				title: '加载中...'
			});


		},
		onShow() {
			this.invitationCode = uni.getStorageSync('invitationCode')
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


			// let token = this.$queue.getData('token');
			// if (!token) {
			// 	this.goLoginInfo();
			// 	return;
			// }
			// #ifdef MP-WEIXIN
			this.shangxianSelect = this.$queue.getData('shangxianSelect');
			// #endif
			// #ifndef MP-WEIXIN
			this.shangxianSelect = '是';
			// #endif
			this.page = 0;
			this.getList('');


		},
		onPageScroll: function(e) {
			this.scrollTop = e.scrollTop > 200;
		},
		methods: {
			qiehuan(index) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}
				this.tabIndex = index
				this.page = 0
				this.getList('');
			},
			goFt() {
				let token = this.$queue.getData('token');
				if (token) {
					uni.navigateTo({
						url: '/my/detail/releaseone'
					})
				} else {
					this.goLoginInfo();
				}
			},

			clickItem: function(options) {
				let token = this.$queue.getData('token');
				if (!token) {
					this.goLoginInfo();
					return;
				}
				console.log(options)
				if (options.index == 0) {
					uni.navigateTo({
						url: '/my/detail/listDetails?talkId=' + this.list[options.id].talkId
					});
				} else if (options.index == 1) {
					let token = this.$queue.getData('token');
					if (token) {
						//去关注页面
						uni.navigateTo({
							url: '/my/gird/zhuye?userId=' + this.list[options.id].userId
						});

					} else {
						this.goLoginInfo();
					}
				} else if (options.index == 2) {
					let token = this.$queue.getData('token');
					if (!token) {
						this.goLoginInfo();
						return;
					}
					this.guanzhu(this.list[options.id].userId, this.list[options.id]);
				} else if (options.index == 3) {
					this.saveLove(this.list[options.id].talkId);
				} else if (options.index == 7) { //点击放大查看图片
					this.saveImg(this.list[options.id].imgleng, options.ind)
				} else if (options.index == 13) { //联系ta
					let byUserId = this.list[options.id].userId
					let userName = this.list[options.id].nickName

					this.goChat(byUserId, userName)
				} else if (options.index == 99) { //万能跳转
					console.log(options.id, '99')
					this.goNavs(options.id)

				}
			},

			//联系ta
			goChat(byUserId, userName) {
				if (uni.getStorageSync('token')) {
					this.receiveUserId = byUserId
					let userId = uni.getStorageSync('userId')
					this.$Request.postJson("/app/chat/insertChatConversation", {
						focusedUserId: byUserId,
						userId: userId,

					}).then(res => {
						if (res.code == 0) {
							this.chatConversationId = res.data.chatConversationId
							uni.navigateTo({
								url: '/pages/msg/chat?chatConversationId=' + res.data
									.chatConversationId +
									'&byUserId=' + byUserId + '&byNickName=' + userName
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
			//关注
			guanzhu(userId, item) {
				this.$Request.get("/app/userFollow/insert", {
					followUserId: userId
				}).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
						if (item.followCount == 1) {
							item.followCount = 0
						} else {
							item.followCount = 1
						}
					}
				});
			},
			saveLove(talkId) {
				let userId = this.$queue.getData('userId');
				let data = {
					talkId: talkId,
					userId: userId
				}
				this.$Request.postJson('/app/gambit/saveGoodTalk', data).then(res => {
					if (res.status == 0) {
						this.page = 0;
						this.getList('');
					} else {
						this.$queue.showToast(res.msg);
					}
				});
			},
			getList(type) {
				let userId = this.$queue.getData('userId') ? this.$queue.getData('userId') : ''
				let followUserId = '';
				let isRecommend = ''
				if (this.tabIndex != 0) {
					followUserId = userId;
				} else {
					isRecommend = 1
				}
				let city = uni.getStorageSync('city')
				this.status = 'loading';
				this.$Request.getT('/app/gambit/selectTalkPage?page=' + this.page + '&size=' + this.size + '&byUserId=' +
					userId + '&followUserId=' + followUserId + '&city=' + city + '&isRecommend=' + isRecommend).then(
					res => {
						if (res.status == 0) {
							this.pages = res.data.page.pages
							if (this.page == 0 || res.status) {
								this.list = [];
							}
							res.data.list.forEach(d => {
								if (d.distance) {
									if (d.distance >= 1000) {
										d.distance = Number(d.distance / 1000).toFixed(2) + 'km'
									} else {
										d.distance = Number(d.distance).toFixed(2) + 'm'
									}
								} else {
									d.distance = 0
								}
								let img = []
								if (d.img) {
									img = d.img.split(',');
									d.imgleng = d.img.split(',');
									d.img = img.splice(0, 3)
								}
								this.list.push(d);
							})
							if (this.page <= this.totaSize) {
								this.status = 'loading';
							} else {
								this.status = 'nomore';
							}
						}
						uni.hideLoading();
						uni.stopPullDownRefresh();
					});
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
			//统一登录跳转
			goLoginInfo() {
				uni.navigateTo({
					url: '/pages/public/login'
				});
			},
			bindfb() {
				let token = this.$queue.getData('token');
				if (token) {
					uni.navigateTo({
						url: '/package/pages/releaseone/releaseone'
					})
				} else {
					this.goLoginInfo();
				}
			}
		},
		onReachBottom: function() {
			if (this.page < this.pages) {
				this.page = this.page + 1;
				this.getList();
			}
		},
		onPullDownRefresh: function() {
			this.page = 0;
			this.getList();

		}
	}
</script>

<style lang="scss">
	page {
		background: #F5F5F5;
	}

	.bgjb_title {
		 
		font-weight: 800;
		font-size: 40rpx;
		color: #333333;
		margin-right: 80rpx;
	}

	.bgjb_titles {
		 
		font-weight: 500;
		font-size: 34rpx;
		color: #999999;
		margin-right: 40rpx;
	}

	.list {
		width: 100%;
		height: auto;
		z-index: 1;
		position: relative;
		/* #ifdef H5 */
		top: 110rpx;
		/* #endif */
		/* #ifndef H5 */
		top: 190rpx;
		/* #endif */

		.list-box {
			width: 100%;
			height: 100%;

			.list-box-item {
				width: 100%;
				height: auto;
				border-radius: 20rpx;
			}
		}
	}

	.fb_btn {
		width: 170rpx;
		height: 70rpx;
		background: linear-gradient(0deg, #0ED288, #79DFBD);
		border-radius: 35rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		text-align: center;
		 
		font-weight: 500;
		font-size: 32rpx;
		color: #FFFFFF;
		/* #ifndef H5 */
		margin-right: 150rpx;
		/* #endif */
	}


	.bgjb {
		width: 100%;
		background: linear-gradient(90deg, #E5FFEE 0%, #F4FFF8 100%);
		height: 346rpx;
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		z-index: 0;

	}


	.bgjb::before {
		content: '';
		position: absolute;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		background: linear-gradient(90deg, #E5FFEE 0%, #F4FFF8 100%);
		z-index: 1;
		/* 确保在垂直渐变之上 */
	}

	.bgjb::after {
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

	.feads {
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		width: 100%;
		// position: relative;
		z-index: 999;
		padding: 30rpx 40rpx 20rpx 40rpx;
		background: linear-gradient(90deg, #E5FFEE 0%, #F4FFF8 100%);
		/* #ifndef H5 */
		padding-top: 88rpx;
		/* #endif */
	}
</style>