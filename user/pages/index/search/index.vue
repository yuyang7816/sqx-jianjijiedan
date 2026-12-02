<template>
	<view class="content">
		<u-sticky>
			<!-- 只能有一个根元素 -->
			<view class="search-box">
				<u-search style="width: 100%;" placeholder="请输入需求描述" :focus="true" v-model="keyword" :show-action="true"
					:animation="true" shape="square" bg-color="#F7F7F7" color="#1A1A1A" action-text="取消"
					@custom="goBack()" @search="doSearch(false)"></u-search>
			</view>
		</u-sticky>

		<view>
			<view class="search-keyword" :style="keywordList.length!=0?'background:#F2F2F2;':''">
				<scroll-view class="keyword-list-box" v-show="isShowKeywordList" scroll-y>
					<view class=" ">
						<!-- <homeList v-if="keywordList.length>0" :isVip="isVip" :list="keywordList" @success="goOrder">
						</homeList> -->
						<view class="listItem" v-for="(item,index) in keywordList" :key="index" @click="goDetail(item)">
							<view class="listItem_title">{{item.videoTitle}}</view>
							<view class="listItem_tit">视频时长:{{item.videoDuration}}</view>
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
						<u-loadmore :status="status" v-if="keywordList.length!=0" />

					</view>
					<empty v-if="keywordList.length == 0"></empty>
				</scroll-view>

				<scroll-view class="keyword-box" v-show="!isShowKeywordList" scroll-y>
					<view class="keyword-block">
						<view class="keyword-list-header">
							<view>热门搜索</view>
							<view>
								<image @tap="hotToggle" :src="'/static/images/index/attention'+forbid+'.png'">
								</image>
							</view>
						</view>
						<view class="keyword" v-if="forbid==''">
							<view v-for="(keyword,index) in hotKeywordList" @tap="doSearch(keyword)" :key="index">
								{{keyword}}
							</view>
						</view>
						<view class="hide-hot-tis" v-else>
							<view>当前搜热已隐藏</view>
						</view>
					</view>
					<view class="keyword-block" v-if="oldKeywordList.length>0">
						<view class="keyword-list-header">
							<view>历史记录</view>
							<view>
								<image @tap="oldDelete" src="/static/images/index/delete.png"></image>
							</view>
						</view>
						<view class="keyword">
							<view v-for="(keyword,index) in oldKeywordList" @tap="doSearch(keyword)" :key="index">
								{{keyword}}
							</view>
						</view>
					</view>
				</scroll-view>
			</view>
		</view>
	</view>
</template>

<script>
	import empty from '@/components/empty.vue'
	import homeList from '@/components/homeList.vue'
	export default {
		components: {
			empty,
			homeList
		},
		data() {
			return {
				defaultKeyword: "",
				keyword: "",
				oldKeywordList: [], //历史记录
				hotKeywordList: [], //热搜
				keywordList: [], //搜索列表
				forbid: '',
				isShowKeywordList: false,
				limit: 10,
				page: 1,
				pages: 1,
				status: 'loadmore',
				isRz: 0,
				isSafetyMoney: 0,
				userId: '',
			}
		},
		onLoad() {
			this.userId = uni.getStorageSync('userId')
			if (this.userId) {
				this.getSearchList()
				this.getRenZheng()
				this.getUserInfo()
			}
			this.isVip = uni.getStorageSync('isVIP')
			// 热门搜索	852
			this.$Request.getT('/app/common/type/852').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.hotKeywordList = res.data.value.split(',')
					}
				}
			});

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
			getUserInfo() {
				this.$Request.get("/app/user/selectUserById").then(res => {
					if (res.code == 0) {
						this.isSafetyMoney = res.data.isSafetyMoney
					}
				});
			},
			// 获取搜索历史
			getSearchList() {
				this.$Request.get("/app/Search/selectAppSearchNum").then(res => {
					console.log(res)
					if (res.code == 0) {
						this.oldKeywordList = res.data.userSearchName
						// this.hotKeywordList = res.data.allSerchName
					}
				});
			},
			//清除历史搜索
			oldDelete() {
				uni.showModal({
					content: '确定清除历史搜索记录？',
					success: (res) => {
						if (res.confirm) {
							console.log('用户点击确定');
							this.$Request.get("/app/Search/deleteAppSearch").then(res => {
								if (res.code == 0) {
									this.getSearchList()
								}
							})
						} else if (res.cancel) {
							console.log('用户点击取消');
						}
					}
				});
			},
			//执行搜索
			doSearch(keyword) {
				this.keyword = keyword === false ? this.keyword : keyword;
				this.isShowKeywordList = true;
				if (!this.keyword) {
					uni.showToast({
						title: '请输入内容',
						icon: 'none',
						duration: 1000
					})
					return
				}
				this.status = 'loading';
				let data = {
					title: this.keyword,
					limit: this.limit,
					page: this.page,
					status: 1,
				}
				this.$Request.get("/app/help/selectNewHelpOrderList", data).then(res => {
					if (res.code == 0) {
						this.pages = res.data.totalPage
						if (this.pages > this.page) {
							this.status = 'loading';
						} else {
							this.status = 'nomore';
						}
						if (this.page == 1) {
							this.keywordList = res.data.list
						} else {
							this.keywordList = [...this.keywordList, ...res.data.list]

						}
					}
				});
			},
			// 点击取消返回首页
			goBack() {
				uni.navigateBack()
			},
			//热门搜索开关
			hotToggle() {
				this.forbid = this.forbid ? '' : '_forbid';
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
		},
		onReachBottom: function() {
			if (this.keyword) {
				this.page = this.page + 1;
				this.doSearch(false);
			}

		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.doSearch(false);
		},
	}
</script>
<style lang="scss">
	page {
		background-color: #FFFFFF;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.search-box {
		width: 100%;
		/* background-color: rgb(242, 242, 242); */
		padding: 15upx 2.5%;
		display: flex;
		justify-content: space-between;
		position: sticky;
		top: 0;
		background-color: #FFFFFF;

	}

	.search-box .mSearch-input-box {
		width: 100%;
	}

	.search-box .input-box {
		width: 85%;
		flex-shrink: 1;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.search-box .search-btn {
		width: 15%;
		margin: 0 0 0 2%;
		display: flex;
		justify-content: center;
		align-items: center;
		flex-shrink: 0;
		font-size: 28upx;
		color: #fff;
		background: linear-gradient(to right, #ff9801, #ff570a);
		border-radius: 60upx;
	}

	.search-box .input-box>input {
		width: 100%;
		height: 60upx;
		font-size: 32upx;
		border: 0;
		border-radius: 60upx;
		-webkit-appearance: none;
		-moz-appearance: none;
		appearance: none;
		padding: 0 3%;
		margin: 0;
		background-color: #ffffff;
	}

	.placeholder-class {
		color: #9e9e9e;
	}

	.search-keyword {
		width: 100%;

	}

	.keyword-list-box {
		height: calc(100vh - 110upx);
		padding-top: 10upx;
		/* border-radius: 20upx 20upx 0 0; */
		/* background-color: #fff; */
	}

	.keyword-entry-tap {
		background-color: #eee;
	}

	.keyword-entry {
		width: 94%;
		height: 80upx;
		margin: 0 3%;
		font-size: 30upx;
		color: #333;
		display: flex;
		justify-content: space-between;
		align-items: center;
		border-bottom: solid 1upx #e7e7e7;
	}

	.keyword-entry image {
		width: 60upx;
		height: 60upx;
	}

	.keyword-entry .keyword-text,
	.keyword-entry .keyword-img {
		height: 80upx;
		display: flex;
		align-items: center;
	}

	.keyword-entry .keyword-text {
		width: 90%;
	}

	.keyword-entry .keyword-img {
		width: 10%;
		justify-content: center;
	}

	.keyword-box {
		height: calc(100vh - 110upx);
		/* border-radius: 20upx 20upx 0 0; */
		/* background-color: #F7F7F7; */
	}

	.keyword-box .keyword-block {
		padding: 10upx 0;
	}

	.keyword-box .keyword-block .keyword-list-header {
		width: 94%;
		padding: 10upx 3%;
		font-size: 27upx;
		font-weight: 700;
		/* color: #FFFFFF; */
		display: flex;
		justify-content: space-between;
	}

	.keyword-box .keyword-block .keyword-list-header image {
		width: 40upx;
		height: 40upx;
	}

	.keyword-box .keyword-block .keyword {
		width: 94%;
		padding: 3px 3%;
		display: flex;
		flex-flow: wrap;
		justify-content: flex-start;
	}

	.keyword-box .keyword-block .hide-hot-tis {
		display: flex;
		justify-content: center;
		font-size: 28upx;
		color: #FFFFFF;
	}

	.keyword-box .keyword-block .keyword>view {
		display: flex;
		justify-content: center;
		align-items: center;
		border-radius: 10upx;
		padding: 0 20upx;
		margin: 10upx 20upx 10upx 0;
		height: 60upx;
		font-size: 28upx;
		background-color: #F5F5F5;
		color: #333333;
	}


	.listItem {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx;

		.listItem_title {
			 
			font-weight: bold;
			font-size: 30rpx;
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