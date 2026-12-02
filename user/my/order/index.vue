<!-- 菜单悬浮的原理: 通过给菜单添加position:sticky实现, 用法超简单, 仅APP端的低端机不兼容 https://caniuse.com/#feat=css-sticky -->
<template>
	<view style="padding-bottom: 80rpx;">
		<view class="sticky-tabs">
			<u-tabs :list="tabs" :is-scroll="true" name="title" inactive-color="#333333" active-color="#333333"
				:bar-style="activestyle" :current="tabIndex" @change="tabChange"></u-tabs>
		</view>

		<!-- 数据列表 -->
		<view v-for="(item,index) in goods" :key='index' @click.stop="bindtakeDetail(item.id)">
			<view class="bg margin-lr radius margin-top-sm ">
				<view class="flex justify-between align-center padding-lr padding-top-sm">
					<view style="color: #02C87D;" v-if="item.status == 0">待付款</view>
					<view style="color: #02C87D;" v-if="item.status == 1">待接单</view>
					<view style="color: #02C87D;" v-if="item.status == 2">待服务</view>
					<view style="color: #02C87D;" v-if="item.status == 3">进行中</view>
					<view style="color: #02C87D;" v-if="item.status == 4">已完成</view>
					<view style="color: #02C87D;" v-if="item.status == 5">已取消</view>
					<view>{{item.createTime}}</view>
				</view>
				<view class="padding-lr flex align-center margin-top-sm">
					<image :src="item.fixedClassImg" style="width: 149upx;height: 149upx;border-radius: 8upx;">
					</image>
					<view class="margin-left-xs" style="width: 460rpx;">
						<view class="text-bold">{{item.serviceName}}</view>
						<view class="flex  margin-top-xs" style="color: #999999;">服务地址：{{item.detailsAddress}}</view>
						<!-- <view class="flex margin-top-xs" style="color: #999999;">预约时间：{{item.deliveryTime}}</view> -->
					</view>
				</view>
				<!-- <view style="border-top: 1rpx solid #F2F2F2;margin-top: 30upx;"></view> -->
				<view class="padding-lr padding-top-sm">
					<view v-if="item.taskType==1">悬赏任务
						<text class="text-sm">￥</text>
						<text v-if="item.paySumMoney">{{item.paySumMoney}}</text>
						<text v-else>{{item.money}}</text>
					</view>
					<view v-if="item.taskType==2">报价任务</view>
					<view v-if="item.taskType==3">一口价任务
						<text class="text-sm">￥</text>
						<text v-if="item.paySumMoney">{{item.paySumMoney}}</text>
						<text v-else>{{item.money}}</text>
					</view>
					<view v-if="item.taskType==4">师傅任务
						<text class="text-sm">￥</text>
						<text v-if="item.paySumMoney">{{item.paySumMoney}}</text>
						<text v-else>{{item.money}}</text>
					</view>
				</view>
				<view class="flex justify-end  align-center padding-tb-sm padding-lr flex-wrap">
					<view class="btn margin-right" @click.stop="bindtakeDetail(item.id)" v-if="item.status ==0">去支付
					</view>
					<view class="btn1" @click.stop="cancelOrder(item)" v-if="item.status ==1||item.status ==0">取消订单
					</view>
				
					<view class="btn1" @click.stop="deteOrder(item)" v-if="item.status == 5">删除订单</view>
					<view class="btn"
						@click.stop="goNav('/my/order/feedback?indentNumber='+item.orderNo+'&evaluateType=1')"
						v-if="item.status == 4&&item.commentCount!=1">去评价</view>
					<view class="btn1 margin-left"
						@click.stop="goNav('/my/order/complain?byUserId='+item.helpTake.user.userId+'&platform=3')"
						v-if="item.status == 4">去投诉</view>
					<view class="btn margin-right" v-if="item.status == 3" @click.stop="bindtakeDetail(item.id)">补费
					</view>
				
					<view class="btn1" v-if="item.status == 3" @click.stop="openCode(item)">查看确认码</view>
					<!-- <view class="btn1 margin-left" v-if="item.status ==1||item.status == 2||item.status == 0"  @click.stop="bindtakeDetail(item.id)">修改信息</view> -->
					<view class="btn1 margin-left "  @click.stop="bindtakeDetail(item.id)">订单详情</view>
				</view>
			</view>
		</view>

		<empty v-if="goods.length == 0"></empty>

		<u-popup v-model="show" mode="center" width="500rpx"  border-radius="14" :closeable="true">
			<view class="padding-lr" style="margin-top: 30upx;">
				<view class="text-lg text-bold ">确认码</view>
				<view class=" padding-tb-xl text-center text-bold" style="font-size: 48upx;">{{codes}}</view>
				
				<view v-if="codeTip" class="padding-bottom">{{codeTip}}</view>
			</view>
		</u-popup>
	
	</view>
</template>

<script>
	import empty from '../../components/empty.vue'
	export default {
		components: {
			empty
		},
		data() {
			return {
				show: false,
				codes: '',
				goods: [], // 数据列表
				tabs: [{
					id: 0,
					title: '全部',
					status: ''
				}, {
					id: 1,
					title: '待付款',
					status: '0'
				}, {
					id: 2,
					title: '待接单',
					status: '1'
				}, {
					id: 3,
					title: '待服务',
					status: '2'
				}, {
					id: 4,
					title: '进行中',
					status: '3'
				}, {
					id: 5,
					title: '已完成',
					status: '4'
				}, {
					id: 6,
					title: '已取消',
					status: '5'
				}],
				tabIndex: 0, // tab下标
				activestyle: {
					backgroundColor: '#02C87D'
				},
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
				codeTip:''
			}
		},
		onLoad(option) {
			this.nickName = uni.getStorageSync('nickName')
			if (option.tabIndex) {
				this.tabIndex = option.tabIndex
			}
			// 确认码补充文字说明配置	644
			this.$Request.get('/app/common/type/644').then(res => {
				if (res.code == 0) {
					this.codeTip = res.data.value
				}
			});
		},
		onShow() {
			this.userId = uni.getStorageSync('userId')
			if (this.userId) {
				this.page = 1
				this.goods= []
				this.getlist()
			}else{
				this.goods= []
			}
		},
		methods: {
			// 接单详情
			bindtakeDetail(id) {
				// uni.navigateTo({
				// 	url: './takeDetail?id=' + id
				// })
				uni.navigateTo({
					url: '/my/renwu/renwuDetail?id=' + id
				})
			},
			/*上拉加载的回调: 其中page.num:当前页 从1开始, page.size:每页数据条数,默认10 */
			getlist() {
				this.$queue.showLoading("加载中...");
				let curTab = this.tabs[this.tabIndex].status
				let data = {
					status: curTab,
					page: this.page,
					limit: this.limit
				}
				this.$Request.get('/app/help/selectCreateHelpOrder', data).then(res => {
					if (res.code == 0) {
						for (let i = 0; i < this.goods.length; i++) {
							if (this.goods[i].gameName) {
								this.goods[i].gameName = this.goods[i].gameName.split(",");
							}
						}
						if (this.page == 1) {
							this.goods = res.data.list;
						} else {
							this.goods = [...this.goods, ...res.data.list]; //追加新数据
						}
					}
					uni.hideLoading();
					uni.stopPullDownRefresh()
				})
			},
			// 切换菜单
			tabChange(e) {
				console.log(e)
				this.$queue.showLoading("加载中...");
				this.tabIndex = e
				this.goods = []; // 置空列表,显示加载进度条
				this.page = 1
				this.getlist()
			},
			// 确认码弹框
			openCode(e) {
				this.codes = e.code
				this.show = true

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
								helpOrderId: e.id
							}
							that.$Request.post('/app/help/outHelpOrder', data).then(res => {
								if (res.code == 0) {
									that.page = 1
									that.getlist()
								}
							})
						}
					},
				})

			},
			// 删除订单
			deteOrder(e) {
				let that = this
				uni.showModal({
					title: '提示',
					content: '确定删除订单吗？',
					success: function(res) {
						if (res.confirm) {
							let data = {
								helpOrderId: e.id
							}
							that.$Request.post('/app/help/deleteHelpOrder', data).then(res => {
								if (res.code == 0) {
									that.page = 1
									that.getlist()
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
					userType: 1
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
			},
			goNav(e) {
				uni.navigateTo({
					url: e
				})
			}
		},
		onReachBottom: function() {
			this.page = this.page + 1;
			this.getlist()
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getlist()
		},
	}
</script>

<style lang="scss">
	page {
		background-color: #F7F7F7;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.radius {
		border-radius: 24rpx;
	}

	.tabber {
		width: 100%;
		background: #ffffff;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
		justify-content: flex-end;
		height: 127rpx;
	}

	.btn {
		border: 1px solid #02C87D;
		color: #02C87D;
		padding: 10rpx 30rpx;
		border-radius: 40rpx;
	}

	.btn1 {
		border: 1px solid #999999;
		color: #999999;
		padding: 10rpx 30rpx;
		border-radius: 40rpx;
	}
</style>