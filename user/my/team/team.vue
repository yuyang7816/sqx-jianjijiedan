<template>
	<view class="content">
		<view class="view1" style="border-radius: 20upx;margin-bottom: 20upx;">
			<view class="flex align-center " style="padding: 50rpx 0 20rpx;">
				<view class="flex-sub text-center">
					<view style="font-size: 50upx;" class="text-bold">{{ teamCount?teamCount:0 }}</view>
					<view style="font-size: 28upx;margin-left: 20upx;color: #999999;">已邀请</view>
				</view>
				<view class="flex-sub text-center" @click="goDet">
					<view class="text-df">￥<text class="text-bold"
							style="font-size: 50upx;">{{ teamMoney?teamMoney:0 }}</text> </view>
					<view style="font-size: 28upx;color: #999999;">我的收益</view>
				</view>
			</view>
			<view style="margin: 20rpx 30rpx;font-size: 28rpx;color: #0ED288;" v-if="yijiyongjin">
				*可得一级好友消费奖励的{{yijiyongjin*100}}%</view>
			<view style="margin: 20rpx 30rpx;font-size: 28rpx;color: #0ED288;" v-if="erjiyongjin">
				*可得二级好友消费奖励的{{erjiyongjin*100}}%</view>
			<button class="yaoqing_btn" @click="goYao">邀请好友</button>
		</view>

		<view class="view2"
			style="box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;border-radius: 20upx;padding-bottom: 50upx;">
			<view class="navbar">
				<view class="nav-item" :class="{current: type == 1}" @click="changeList(1)">
					一级( {{oneTeamCount}} )
					<view class="line" v-if="type == 1"></view>
				</view>
				<view class="nav-item" :class="{current: type == 2}" @click="changeList(2)">
					二级( {{twoTeamCount}} )
					<view class="line" v-if="type == 2"></view>
				</view>
			</view>

			<view style="display: flex;flex-direction: row;padding: 20upx;color: #999999;">
				<view style="width: 15%;">编号</view>
				<view style="width: 20%;text-align:center">头像</view>
				<view style="width: 40%;text-align:center">昵称</view>
				<view style="width: 35%;text-align: center;">时间</view>
			</view>
			<view class="flex justify-between align-center padding" v-if="list.length > 0" v-for="(item, index) in list"
				:key="index" style="margin-bottom: 16upx;">
				<view style="width: 15%;">
					<view style="font-size: 28upx;margin-left: 15upx;margin-top: 6upx;">{{ index + 1 }}
					</view>
				</view>
				<view class="flex align-center" style="width: 20%;">
					<image :src="item.avatar?item.avatar:'../../static/logo.png'" class="round"
						style="width: 50rpx;height: 50rpx;margin: 0 auto;"></image>
				</view>
				<view class="flex align-center" style="width: 40%;text-align:center">
					<view class="margin-left-xs" style="font-size: 28upx;width: 90%;overflow: hidden;">
						{{ item.userName }}
					</view>
				</view>

				<view style="width: 35%;text-align: center;">
					<view style="font-size: 28upx;">
						{{ item.createTime.substr(0,10) }}
					</view>
				</view>
			</view>
			<empty v-if="list.length==0"></empty>
		</view>
	</view>
</template>

<script>
	import empty from '@/components/empty.vue'
	export default {
		components: {
			empty
		},
		data() {
			return {
				YaoqingShangJin: 0,
				setting: 1,
				list: [],
				page: 1,
				limit: 20,
				type: 1,
				status: 0,
				teamCount: 0,
				teamMoney: 0,
				isFenxiao: '否',
				oneTeamCount: 0,
				twoTeamCount: 0,
				yijiyongjin: '',
				erjiyongjin: '',
				currentTab: 0,
				tabsnva: [{
					loadingType: ''
				}],
				tabList: [{
					state: 'zs',
					text: '一级',
					type: 1,
					number: 0
				}, {
					state: 'fzs',
					text: '二级',
					type: 2,
					number: 0
				}],
			};
		},
		onLoad() {
			uni.showLoading({
				title: '加载中...'
			});
			let YaoqingShangJin = this.$queue.getData('YaoqingShangJin');
			if (YaoqingShangJin && YaoqingShangJin != 0) {
				this.YaoqingShangJin = YaoqingShangJin;
			}
			// this.getSetting();
			this.getUserInfo();
			this.getMoney();
			this.getTeamMoney()
		},
		methods: {
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.yijiyongjin = res.data.zhiRate ? res.data.zhiRate : 0;
						this.erjiyongjin = res.data.feiRate ? res.data.feiRate : 0;
						uni.setStorageSync('avatar', res.data.avatar)
						uni.setStorageSync('invitationCode', res.data.invitationCode)
						uni.setStorageSync('zhiFuBao', res.data.zhiFuBao)
						uni.setStorageSync('zhiFuBaoName', res.data.zhiFuBaoName)
					}
				});
			},
			getTeamMoney() {
				let data = {
					// type: this.type
				}
				this.$Request.getT('/app/user/selectTeamStatistics', data).then(res => {
					if (res.code == 0) {
						this.teamCount = res.data.teamCount
						this.teamMoney = res.data.teamMoney
						this.oneTeamCount = res.data.oneTeamCount
						this.twoTeamCount = res.data.twoTeamCount

					}
				});
			},
			getSetting() {
				this.$Request.getT('/common/type/91').then(res => {
					if (res.code == 0) {
						if (res.data && res.data.value) {
							this.setting = res.data.value
						}
					}
				});
			},
			goYao() {
				uni.navigateTo({
					url: '/pages/my/invitationUser'
				});
			},
			changeList(zhishu) {
				this.page = 1
				this.type = zhishu

				this.getMoney()
			},
			changeTab(e) {
				console.log('eeeeeeeee', e)
				this.currentTab = e.target.current;

				if (this.currentTab == 0) {
					this.type = 1
					this.getMoney()
				} else if (this.currentTab == 1) {
					this.type = 2
					this.getMoney()
				}
			},
			getMoney() {
				this.loadingType = 1;
				uni.showLoading({
					title: '加载中...'
				});
				let data = {
					page: this.page,
					limit: this.limit,
					type: this.type,
				}
				this.$Request.getT('/app/user/selectTeamUserList', data).then(res => {
					uni.stopPullDownRefresh()
					if (res.code == 0 && res.data) {
						if (this.page == 1) {
							this.list = res.data.list
						} else {
							this.list = [...this.list, ...res.data.list]
						}
					}
					uni.hideLoading();
				});
			},
			goDet() {
				uni.navigateTo({
					url: '/my/team/earnings'
				})
			}
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getMoney()
		},
		onReachBottom() {
			this.page = this.page + 1;
			this.getMoney()

		},
	};
</script>

<style lang="scss">
	@import '../../static/css/index.css';

	page {
		background: #F5F5F5;
	}

	.view1 {
		background-color: #FFFFFF;
		width: 93%;
		// height: 300upx;
		margin-left: 26upx;
		border-radius: 20upx;
		margin-top: 20upx;
		padding-bottom: 32upx;
	}

	.view2 {
		background-color: #FFFFFF;
		width: 93%;
		// height: 100%;
		border-top-left-radius: 20upx;
		border-top-right-radius: 20upx;

		margin-left: 26upx;
		margin-top: 20upx;

	}

	.navbar {
		display: flex;
		height: 40px;
		border-radius: 20upx;
		// box-shadow: 0 1px 5px rgba(0, 0, 0, .06);
		position: relative;
		z-index: 10;
		border-radius: 20rpx;
		overflow: hidden;

		.nav-item {
			flex: 1;
			display: flex;
			justify-content: center;
			align-items: center;
			flex-direction: column;
			height: 100%;
			position: relative;
			font-size: 28rpx;

			.line {
				width: 56rpx;
				height: 8rpx;
				background: #0ED288;
				border-radius: 4rpx;
				margin: 10rpx auto 0;
			}

			&.current {
				color: #0ED288;

				&:after {
					content: '';
					position: absolute;
					left: 50%;
					bottom: 0;
					transform: translateX(-50%);
					width: 44px;
					height: 0;
					// border-bottom: 2px solid $base-color;
				}
			}
		}
	}

	.yaoqing_btn {
		// width: 80%;

		line-height: 80upx;
		margin-top: 30upx;
		height: 85upx;
		color: #FFFFFF;
		background: linear-gradient(to bottom, #0ED288, #1ED490);
		margin-left: 32upx;
		margin-right: 32upx;
		border-radius: 55rpx;
		background-size: 100%;
	}
</style>