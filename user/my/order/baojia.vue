<!-- 菜单悬浮的原理: 通过给菜单添加position:sticky实现, 用法超简单, 仅APP端的低端机不兼容 https://caniuse.com/#feat=css-sticky -->
<template>
	<view>
		<!-- 对于mescroll-body: 需设置:sticky="true", 此应避免在mescroll-body标签前面加其他非定位的元素, 否则下拉区域会被挤出, 无法会隐藏.-->
		<!-- 对于mescroll-uni: 则无需设置:sticky="true", 无其他限制和要求 -->
		<!-- sticky吸顶悬浮的菜单, 父元素必须是 mescroll -->
		<view class="sticky-tabs">
			<u-tabs :list="tabs" :is-scroll="false" name="title" inactive-color="#333333" active-color="#333333"
				:bar-style="activestyle" :current="tabIndex" @change="tabChange"></u-tabs>
		</view>



		<!-- 数据列表 -->
		
		<view class="orderInfo" v-for="(item,index) in list" :key="index" @click="bindtakeDetail(item)">
			<view class="orderInfo_head">
				<view class="orderInfo_head_tit" v-if="item.status==1">已雇佣</view>
				<view class="orderInfo_head_tit" v-if="item.status==0">等待雇佣</view>
				<view class="orderInfo_head_tit" v-if="item.status==2">雇佣失败</view>
		
				<view class="orderInfo_head_state">报价时间：{{item.offerTime}}</view>
			</view>
			<view class="orderInfo_line"></view>
			<view class="orderInfo_title">{{item.videoTitle}}</view>
			<view class="orderInfo_tit margin-top-sm" v-if="item.videoDuration">视频时长:{{item.videoDuration}}</view>
			<view class="flex align-center justify-between">
				<view class="orderInfo_tit">交付时间:{{item.deliveryTime}}</view>
				<view class="orderInfo_price" v-if="item.taskType==2">报价</view>
				<view class="orderInfo_price" v-if="item.taskType==3">￥{{item.commission}}</view>
			</view>
			
		</view>
		
		
		
		<empty v-if="orderlist.length == 0"></empty>


		<u-popup v-model="show" mode="center" width="500rpx" height="190px" border-radius="14" :closeable="true">
			<view class="padding-lr" style="margin-top: 30upx;">
				<view class="text-lg text-bold margin-bottom">确认码</view>
				<view class=" padding-lr-sm" style="background: #F5F5F5;">
					<!-- <input type="number" v-memo="codes" placeholder="请输入确认码" @confirm="change()"/> -->
					<u-input v-model="codes" type="number" placeholder="请输入确认码" @confirm="change()" />
				</view>
				<view class="btn3" @click="sure()">确认</view>
			</view>
		</u-popup>


	</view>
</template>

<script>
	import MescrollMixin from "@/components/mescroll-uni/components/mescroll-uni/mescroll-mixins.js";
	import mescrollBody from "@/components/mescroll-uni/components/mescroll-body/mescroll-body.vue";
	import meTabs from "@/components/mescroll-uni/me-tabs/me-tabs.vue";
	import empty from '../../components/empty.vue'

	export default {
		mixins: [MescrollMixin], // 使用mixin
		components: {
			mescrollBody,
			meTabs,
			empty
		},
		data() {
			return {
				activestyle: {
					background: ' #02C87D'
				},
				startTime: '',
				params: {
					year: true,
					month: true,
					day: true,
					hour: false,
					minute: false,
					second: false
				},
				showtime: false,
				orderNumber: '',
				phone: '',
				userName: '',
				SXshow: false,
				show: false,
				codes: '',
				list: [], // 数据列表
				tabs: [{
					id: 0,
					title: '全部',
					status: ''
				}, {
					id: 1,
					title: '待雇佣',
					status: '0'
				}, {
					id: 2,
					title: '已雇佣',
					status: '1'
				}, {
					id: 3,
					title: '雇佣失败',
					status: '2'
				}],
				tabIndex: 0, // tab下标
				game: [],
				page: 1,
				limit: 10,
				userId: 0,
				status: 1,
				nickName: '',
				avatar: '',
				customStyle: {
					color: '#999999',
					border: '2rpx solid #999999',
					// backgroundColor: '#1E1F31',
					border: "8rpx",
					width: '180rpx',
					height: '54rpx',
					margin: "0 0 0 20rpx"
				},
				customStyle1: {
					color: '#02C87D',
					border: '2rpx solid #02C87D',
					// backgroundColor: '#1E1F31',
					border: "8rpx",
					width: '180rpx',
					height: '54rpx',
					margin: "0 0 0 20rpx"
				},
				helpTakeId: '',
				helpOrderId: ''
			}
		},
		onLoad() {
			this.$queue.showLoading("加载中...");
			this.userId = uni.getStorageSync('userId')
			this.nickName = uni.getStorageSync('nickName')

		},
		onShow() {
			this.orderlist()
		},
		methods: {
			// 接单详情
			bindtakeDetail(ite) {
				uni.navigateTo({
					url: '/my/order/baojiaDet?id=' + ite.helpOrderId
				})
			},
			openShaixuan() {
				this.SXshow = !this.SXshow
			},
			confirm(e) {
				this.startTime = e.year + '-' + e.month + ' ' + e.day
			},
			bindx() {
				this.SXshow = false
				this.orderlist()
				this.phone = ''
				this.userName = ''
				this.orderNumber = ''
			},
			orderlist() {
				let curTab = this.tabs[this.tabIndex].status

				let data = {
					status: curTab,
					page: this.page,
					limit: this.limit,
					// taskType:2
				}
				this.$Request.get('/app/help/getMyOfferOrder', data).then(res => {
					if (res.code == 0) {
						for (let i = 0; i < res.data.records.length; i++) {
							if (res.data.records[i].gameName) {
								res.data.records[i].gameName = res.data.records[i].gameName.split(",");
							}
						}
						if (this.page == 1) {
							this.list = res.data.records; //如果是第一页需手动制空列表
						} else {
							this.list = [...this.list, ...res.data.records]; //追加新数据
						}
					}
					uni.hideLoading();
					uni.stopPullDownRefresh()


				})
			},
			// 切换菜单
			tabChange(tab) {
				this.tabIndex = tab
				this.list = []; // 置空列表,显示加载进度条
				this.page = 1
				this.orderlist()
			},
			// 输入验证码
			openCode(e) {
				this.show = true
				this.helpTakeId = e.helpTakeId
				this.helpOrderId = e.helpOrderId
			},
			change(e) {
				this.codes = e
			},
			sure() {
				console.log(this.codes, '000000')
				let data = {
					helpTakeId: this.helpTakeId,
					helpOrderId: this.helpOrderId,
					code: this.codes
				}
				this.$Request.post('/app/help/closeOrder', data).then(res => {
					if (res.code == 0) {
						this.show = false
						this.codes = ''
						this.orderlist()
					} else {
						this.show = false
						this.codes = ''
						uni.showToast({
							title: '确认码不正确！',
							icon: 'none',
							duration: 1000
						})
					}
				})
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
									that.orderlist()
								}
							})
						}
					},
				})
			},
			clickItem: function(options) {
				let data = {
					userId: this.userId,
					focusedUserId: options.ordersUserId,
					userType: 3
				}
				this.$Request.postJson('/app/chat/insertChatConversation ', data).then(res => {
					if (res.code == 0) {
						let id = this.userId == res.data.userId ? res.data.focusedUserId : this.userId
						uni.navigateTo({
							url: '/pages/msg/im?chatConversationId=' + res.data.chatConversationId +
								'&byUserId=' + id
						})
					}
				})
			}
		},
		onReachBottom: function() {
			this.page = this.page + 1;
			this.orderlist()
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.orderlist()
		},
	}
</script>

<style lang="scss">
	/*
	sticky生效条件：
	1、父元素不能overflow:hidden或者overflow:auto属性。(mescroll-body设置:sticky="true"即可, mescroll-uni本身没有设置overflow)
	2、必须指定top、bottom、left、right4个值之一，否则只会处于相对定位
	3、父元素的高度不能低于sticky元素的高度
	4、sticky元素仅在其父元素内生效,所以父元素必须是 mescroll
	*/
	.sticky-tabs {
		z-index: 990;
		position: sticky;
		top: var(--window-top);
		// background-color: #fff;
	}

	// 使用mescroll-uni,则top为0
	.mescroll-uni,
	::v-deep .mescroll-uni {
		.sticky-tabs {
			top: 0;
		}
	}

	.demo-tip {
		padding: 18upx;
		font-size: 24upx;
		text-align: center;
	}

	page {
		background-color: #F7F7F7;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.orderInfo {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;

		.orderInfo_head {
			display: flex;
			align-items: center;
			justify-content: space-between;

			.orderInfo_head_tit {
				 
				font-weight: 800;
				font-size: 28rpx;
				color: #02C87D;
			}

			.orderInfo_head_state {
				font-family: Source Han Sans CN;
				font-weight: 400;
				font-size: 24rpx;
				color: #A29C9C;
			}
		}

		.orderInfo_title {
			 
			font-weight: bold;
			font-size: 30rpx;
			color: #1F1F1F;
			display: -webkit-box;
			-webkit-line-clamp: 2;
			-webkit-box-orient: vertical;
			overflow: hidden;
		}

		.orderInfo_tit {
			 
			font-weight: 500;
			font-size: 24rpx;
			color: #999999;
			margin-top: 10rpx;
		}

		.orderInfo_price {
			 
			font-weight: 800;
			font-size: 32rpx;
			color: #FE2424;
		}

		.orderInfo_line {
			width: 100%;
			height: 1rpx;
			background: #E6E6E6;
			margin: 20rpx 0;
		}

		.btnh {
			width: 150rpx;
			height: 60rpx;
			background: #CCCCCC;
			border-radius: 30rpx;
			 
			font-weight: 500;
			font-size: 26rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-left: 30rpx;
		}

		.btns {
			width: 150rpx;
			height: 60rpx;
			background: #02C87D;
			border-radius: 30rpx;
			 
			font-weight: 500;
			font-size: 26rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-left: 30rpx;
		}
	}
</style>