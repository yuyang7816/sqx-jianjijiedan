<template>
	<view>
		<view class="lists flex align-center justify-center">

			<view class="list-box flex justify-between flex-wrap">

				<!-- 左边数据 -->
				<view class="list-box-ite">
					<view @click="clickItem(item)" class="list-box-ite-item" v-for="(item,index) in arrListLeft"
						:key="index">
						<view class="list-box-ite-item-img">
							<image :src="item.coverImg?item.coverImg:'../../static/logo.png'" mode="widthFix">
							</image>
						</view>
						<view class="list-box-ite-item-box">
							<view class="u-line-1 margin-tb-xs  text-lg text-bold" style="font-family: PingFang-SC-Bold;">
								{{item.serviceName}}
							</view>
							<view class="flex align-center">
								<view style="color:#FF1200" class="text-sm">
									￥<text class="text-lg text-bold ">{{item.price}}</text>
								</view>
								<!-- <view class="zswz">￥{{item.oldPrice}}</view> -->
							</view>
						</view>
					</view>
				</view>
				<!-- 右边数据 -->
				<view class="list-box-ite">
					<view @click="clickItem(item)" class="list-box-ite-item" v-for="(item,index) in arrListRight"
						:key="index">
						<view class="list-box-ite-item-img">
							<image :src="item.coverImg?item.coverImg:'../../static/logo.png'" mode="widthFix">
							</image>
						</view>
						<view class="list-box-ite-item-box">
							<view class="u-line-1 text-lg text-bold margin-tb-xs" style="font-family: PingFang-SC-Bold;">
								{{item.serviceName}}
							</view>
							<view class="flex align-center">
								<view style="color:#FF1200" class="text-sm">
									￥<text class="text-lg text-bold">{{item.price}}</text>
								</view>
								<!-- <view class="zswz">￥{{item.oldPrice}}</view> -->
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		name: "userList",
		props: {
			//背景颜色
			bgColor: {
				type: String,
				default: '#FFFFFF'
			},
			list: {
				type: Array,
				default: []
			},
			className: {
				type: Boolean,
				default: false
			},
			current: {
				type: Number,
				default: 0
			},
			isVip:{
				type: Boolean,
				default: false
			}
		},
		data() {
			return {
				userId: uni.getStorageSync('userId'),
				arrListLeft: [], //左边数据
				arrListRight: [], //右边数据
			}
		},
		watch: {
			list: {
				handler() {
					this.spliceArrayListr()
				},
				deep: true,
			}
		},
		created() {
			this.spliceArrayListr()
		},
		methods: {
			/**
			 * @param {Object} item
			 * 点击事件
			 */
			clickItem(item) {
				this.$emit('success', item);
			},
			/**
			 * @param {Array} list 原数组
			 * @param {number} type 1:是从奇数开始，2是从偶数开始
			 * 拆分数据
			 */
			spliceArrayListr() {
				this.arrListRight = []
				this.arrListLeft = []
				this.list.map((item, index) => {
					if (index % 2 === 0) {
						this.arrListLeft.push(item.helpService)
					} else {
						this.arrListRight.push(item.helpService)
					}
				})
			},
		}
	}
</script>

<style lang="scss">
	.lists {
		width: 100%;
		height: auto;

		.list-box {
			width: 686rpx;
			height: 100%;

		}

		.list-box-ite {
			width: calc((100% - 20rpx) / 2);
			height: auto;
		}

		.list-box-ite-item {
			width: 100%;
			height: auto;
			margin-bottom: 20rpx;
			border-radius: 24rpx;
			background: #FFFFFF;


			.list-box-ite-item-img {
				width: 100%;
				min-height: 300rpx;
				border-radius: 24rpx 24rpx 0 0;

				image {
					width: 100%;
					min-height: 300rpx;
					border-radius: 24rpx 24rpx 0 0;
				}
			}

			.list-box-ite-item-box {
				background: #FFFFFF;
				padding: 10rpx 20rpx 20rpx;
				border-radius: 0 0 24rpx 24rpx;
				.zswz{
					font-family: Source Han Sans CN;
					font-weight: 500;
					font-size: 22rpx;
					color: #999999;
					text-decoration-line: line-through;
					margin-left: 10rpx;
				}
			}

		}

	}
</style>