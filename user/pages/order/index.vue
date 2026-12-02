<template>
	<view class="">
		<u-sticky>
			<!-- 只能有一个根元素 -->
			<view class="sticky">
				<view class="">
					<u-tabs :list="list" :is-scroll="false" active-color="#212423" inactive-color="#666666"
						:bar-style="barStyle" :current="current" @change="change"></u-tabs>
				</view>
				<view class="orderHead" v-if="current==0">
					<u-tabs :list="statelist" active-color="#212423"
						inactive-color="#666666" :bar-style="barStyle" :current="stateIndex" @change="bindTab"></u-tabs>

					<!-- <view class="orderHead_Item" v-for="(item,index) in statelist" :key="index"
						@click="bindTab(1,index)" :class="stateIndex==index?'orderHead_ItemAct':''">
						<view class="orderHead_Item_tit">{{item.name}}</view>
						<image src="/static/images/orderState.png" v-if="stateIndex==index"></image>
					</view> -->
				</view>
				<view class="orderHead" v-if="current==1">
					<u-tabs :list="statelists" active-color="#212423"
						inactive-color="#666666" :bar-style="barStyle" :current="stateIndexs" @change="bindTabs"></u-tabs>
					<!-- <view class="orderHead_Item" v-for="(item,index) in statelists" :key="index"
						@click="bindTab(2,index)" :class="stateIndexs==index?'orderHead_ItemAct':''">
						<view class="orderHead_Item_tit">{{item.name}}</view>
						<image src="/static/images/orderState.png" v-if="stateIndexs==index"></image>
					</view> -->
				</view>

			</view>
		</u-sticky>


		<view class="">
			<view class="orderInfo" v-for="(item,index) in orderlist" :key="index" @click="goDetail(item)">
				<view class="orderInfo_head">
					<view class="" v-if="current==0">
						<view class="orderInfo_head_tit" v-if="item.status==0">待支付</view>
						<view class="orderInfo_head_tit" v-if="item.status==1">待接单</view>
						<view class="orderInfo_head_tit" v-if="item.status==2">进行中</view>
						<view class="orderInfo_head_tit" v-if="item.status==3">待审核</view>
						<view class="orderInfo_head_tit" v-if="item.status==4">已完成</view>
						<view class="orderInfo_head_tit" v-if="item.status==5">已取消</view>
						<view class="orderInfo_head_tit" v-if="item.status==6">重新拍</view>
					</view>

					<view class="" v-if="current==1">
						<view class="orderInfo_head_tit" v-if="item.status==1">进行中</view>
						<view class="orderInfo_head_tit" v-if="item.status==2">待审核</view>
						<view class="orderInfo_head_tit" v-if="item.status==3">已完成</view>
						<view class="orderInfo_head_tit" v-if="item.status==4">已取消</view>
						<view class="orderInfo_head_tit" v-if="item.status==5">重新拍</view>
					</view>

					<view class="orderInfo_head_state">发布时间：{{item.createTime}}</view>
				</view>
				<view class="orderInfo_line"></view>
				<view class="orderInfo_title">{{item.videoTitle}}</view>
				<view class="orderInfo_tit margin-top-sm" v-if="item.videoDuration">视频时长:{{item.videoDuration}}</view>
				<view class="flex align-center justify-between">
					<view class="orderInfo_tit">交付时间:{{item.deliveryTime}}</view>
					<view class="orderInfo_price" v-if="item.taskType==2">￥{{item.payMoney}}</view>
					<view class="orderInfo_price" v-if="item.taskType==3&&current==1">￥{{item.commission}}</view>
					<view class="orderInfo_price" v-if="item.taskType==3&&current==0">￥{{item.payMoney}}</view>

				</view>
				<view class="orderInfo_line"
					v-if="current==0&&(item.status==1||item.status==2||item.status==3||item.status===0)"></view>
				<view class="orderInfo_line" v-if="current==1&&(item.status==1||item.status==2)"></view>
				<view class="flex align-center justify-end" v-if="current==0">
					<view class="btnh" v-if="item.status==1" @click.stop="cancelOrder(item)">取消订单</view>
					<view class="btns" v-if="item.status==2||item.status==3" @click.stop="goMsg(item.helpTake.user)">
						联系TA</view>
					<view class="btnh" v-if="item.status==3">重拍</view>
					<view class="btns" v-if="item.status===0">去支付</view>
				</view>

				<view class="flex align-center justify-end" v-if="current==1">
					<view class="btnh" v-if="item.status==1" @click.stop="cancelOrder(item)">取消订单</view>
					<view class="btns" v-if="item.status==1||item.status==2" @click.stop="goMsg(item)">
						联系TA</view>

				</view>
			</view>
		</view>
		<u-loadmore :status="status" v-if="orderlist.length!=0" />

		<empty v-if="orderlist.length==0"></empty>
		<u-tabbar :list="tabbarList" :mid-button="true" bg-color="#FFFFFF" active-color="#02C87D"
			inactive-color="#CCCCCC" :border-top="false">
		</u-tabbar>

	</view>
</template>

<script>
	import empty from '@/components/empty.vue'
	export default {
		components: {
			empty,
		},
		data() {
			return {
				tabbarList: this.$store.state.list,
				list: [{
					name: '我的发布'
				}, {
					name: '我的接单'
				}],
				current: 0,
				barStyle: {
					'background': '#02C87D'
				},

				statelist: [{
					id: '',
					name: '全部'
				}, {
					id: 0,
					name: '待支付'
				}, {
					id: 1,
					name: '待接单'
				}, {
					id: 2,
					name: '进行中'
				}, {
					id: 3,
					name: '待审核'
				}, {
					id: 6,
					name: '重新拍'
				}, {
					id: 4,
					name: '已完成'
				}, {
					id: 5,
					name: '已取消'
				}],
				stateIndex: 0,
				statelists: [{
					id: '',
					name: '全部'
				}, {
					id: 1,
					name: '进行中'
				}, {
					id: 2,
					name: '待审核'
				}, {
					id: 3,
					name: '已完成'
				}, {
					id: 4,
					name: '已取消'
				}, {
					id: 5,
					name: '重新拍'
				}],
				stateIndexs: 0,
				page: 1,
				pages: 1,
				limit: 10,
				orderlist: [],
				status: 'loadmore',

			}
		},
		onLoad() {

		},
		onShow() {
			if (uni.getStorageSync('token')) {
				if (uni.getStorageSync('current')) {
					this.current = uni.getStorageSync('current')
					uni.removeStorageSync('current')
				} else {
					this.current = 0
				}
				this.stateIndex = 0
				this.stateIndexs = 0
				this.getlist()
			}
		},
		methods: {
			// 私聊
			goMsg(ite) {
				let data = {
					userId: uni.getStorageSync('userId'),
					focusedUserId: ite.userId,
					userType: 1
				}
				this.$Request.postJson('/app/chat/insertChatConversation ', data).then(res => {
					if (res.code == 0) {
						let id = ite.userId == res.data.userId ? res.data.focusedUserId : ite.userId
						uni.navigateTo({
							url: '/pages/msg/chat?chatConversationId=' + res.data.chatConversationId +
								'&byUserId=' + id + '&byNickName=' + ite.userName
						})
					}
				})
			},
			// 联系ta 拨打电话
			bindphone(phone) {
				uni.makePhoneCall({
					phoneNumber: phone //仅为示例
				});
			},
			change(index) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}
				this.current = index;
				this.stateIndex = 0
				this.stateIndexs = 0
				this.getlist()
			},
			goDetail(item) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}
				if (this.current == 0) {
					uni.navigateTo({
						url: '/my/order/detail?helpOrderId=' + item.id + '&current=1'
					})
				} else {
					uni.navigateTo({
						url: '/my/order/detail?helpOrderId=' + item.helpOrderId + '&current=2'
					})
				}

			},
			// tab切换
			bindTab(index) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}
				this.stateIndex = index
				this.page = 1
				this.getlist()
			},
			// tab切换
			bindTabs(index) {
				if (!uni.getStorageSync('token')) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}
				this.stateIndexs = index
				this.page = 1
				this.getlist()
			
			
			},
			// 获取订单列表
			getlist() {
				this.$queue.showLoading("加载中...");
				this.status = 'loading';
				if (this.current == 0) {
					let curTab = this.statelist[this.stateIndex].id
					let userId = uni.getStorageSync('userId')
					let data = {
						status: curTab,
						page: this.page,
						limit: this.limit,
						userId: userId
					}
					this.$Request.get('/app/help/selectCreateHelpOrder', data).then(res => {
						if (res.code == 0) {
							this.pages = res.data.totalPage
							if (this.pages > this.page) {
								this.status = 'loading';
							} else {
								this.status = 'nomore';
							}
							if (this.page == 1) {
								this.orderlist = res.data.list;
							} else {
								this.orderlist = [...this.orderlist, ...res.data.list];
							}
						}
						uni.hideLoading();
						uni.stopPullDownRefresh()
					})
				} else {
					let curTab = this.statelists[this.stateIndexs].id
					let userId = uni.getStorageSync('userId')
					let data = {
						status: curTab,
						page: this.page,
						limit: this.limit,
						userId: userId
					}
					this.$Request.get('/app/help/selectRunHelpOrder', data).then(res => {
						if (res.code == 0) {
							this.pages = res.data.totalPage
							if (this.pages > this.page) {
								this.status = 'loading';
							} else {
								this.status = 'nomore';
							}
							if (this.page == 1) {
								this.orderlist = res.data.list;
							} else {
								this.orderlist = [...this.orderlist, ...res.data.list];
							}
						}
						uni.hideLoading();
						uni.stopPullDownRefresh()
					})
				}
			},
			// 取消订单
			cancelOrder(e) {
				if (this.current == 0) {
					let data = {
						helpOrderId: e.id,
					}
					this.$Request.post('/app/help/outHelpOrder', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '取消成功',
								icon: 'none'
							})
							this.current = 0;
							this.stateIndex = 0
							this.getlist()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				} else {
					let data = {
						id: e.helpTakeId,
					}
					this.$Request.post('/app/help/endHelpTake', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '取消成功',
								icon: 'none'
							})
							this.current = 1;
							this.stateIndexs = 0
							this.getlist()
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}

			},
		},
		onReachBottom: function() {
			if (uni.getStorageSync('token')) {
				if (this.pages >= this.page) {
					this.page = this.page + 1;
					this.getlist();
				} else {
					uni.showToast({
						title: '已经到底了~',
						icon: 'none'
					})
				}
			}

		},
		onPullDownRefresh: function() {
			if (uni.getStorageSync('token')) {
				this.page = 1;
				this.getlist();
			} else {
				uni.stopPullDownRefresh()
			}
		},
	}
</script>

<style lang="scss">
	page {
		background: #F5F5F5;
	}

	.orderHead {
		// display: flex;
		// justify-content: space-between;
		// align-items: baseline;
		padding: 15rpx 0;
		background: #FFFFFF;

		.orderHead_ItemAct {
			.orderHead_Item_tit {
				font-weight: 800 !important;
			}
		}

		.orderHead_Item {
			display: flex;
			align-items: center;
			justify-content: center;
			flex-direction: column;

			.orderHead_Item_tit {
				 
				font-weight: 500;
				font-size: 28rpx;
				color: #404040;
			}


			image {
				width: 32rpx;
				height: 10rpx;
				margin-top: 8rpx;
			}
		}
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
				
				font-weight: 400;
				font-size: 24rpx;
				color: #A29C9C;
			}
		}

		.orderInfo_title {
			
			font-weight: bold;
			font-size: 32rpx;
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