<template name="Head">
	<view class="head">
		<view class="head_box" :style="{background:bgColor}" v-for="(item,index) in list" :key="item.id"
			v-if="item.gg != true">

			<view class="flex align-center">
				<view class="head_img" @tap.stop="clickItem(1,index)">
					<image :src="item.imageUrl ? item.imageUrl : '/static/logo.png'" mode="aspectFill"></image>
				</view>
				<view class="flex align-center justify-between" style="width: 100%;" @tap.stop="clickItem(0,index)">
					<view class="flex-sub margin-left-sm">
						<view class="head_name">{{item.nickName}}
						</view>
						<view class="flex align-end justify-start" style="margin-top:6rpx;">
							<view class="womanbox " v-if="item.sex==2">
								<u-icon name="woman" color="#FFFFFF" size="12"></u-icon>
								<view v-if="item.age">{{item.age}}</view>
							</view>
							<view class="manbox " v-if="item.sex==1">
								<u-icon name="man" color="#FFFFFF" size="12"></u-icon>
								<view v-if="item.age">{{item.age}}</view>
							</view>
							<view class="head_data">{{item.createTime}}</view>
						</view>
					</view>
					<view v-if="item.status==2&&item.userId!=userId &&item.followCount==0"
						@tap.stop="clickItem(2,index)">
						<!-- followCount 1关注  0 没关注 -->
						<view v-if="item.followCount==0" class="guanzhu">关注</view>
						<view v-if="item.followCount==1" class="guanzhu">取消关注</view>
					</view>
					<view v-if="item.status==2&&item.userId!=userId &&item.followCount==1"
						@tap.stop="clickItem(13,index)">
						<view class="guanzhu">私信TA</view>
					</view>
				
					<view class="flex" v-if="className">
						<view v-if="item.status == 1||item.status == 3"
							style="height: fit-content;font-size: 24upx;padding: 10rpx 20rpx;background-color: #E6E6E6;color: #A3A3A3;border-radius: 24rpx;"
							@click.stop="clickItem(5,index)">
							编辑
						</view>
						<view class="flex" v-if="className"
							style="margin-left: 20rpx;height: fit-content;font-size: 24upx;padding: 10rpx 20rpx;background-color: #E6E6E6;color: #A3A3A3;border-radius: 24rpx;"
							@click.stop="clickItem(4,index)">
							删除
						</view>
					</view>
				</view>
			</view>
			<view class="head_left   ">
				<view class="head_conten" v-if="item.content" @tap.stop="clickItem(0,index)">
					<text>{{item.content}}</text>
				</view>

				<!-- #ifndef APP -->
				<view v-if="item.img.length==0&&item.videoUrl" class=" margin-top-sm">
					<video :src="item.videoUrl" style="width: 100%;height: 320rpx;border-radius: 15rpx;"
						@play.stop.prevent="play"></video>
				</view>
				<!-- #endif -->
				<!-- #ifdef APP -->
				<view v-if="item.img.length==0&&item.videoUrl" class=" margin-top-sm">
					<!-- <video :src="item.videoUrl" style="width: 100%;height: 320rpx;border-radius: 15rpx;"></video> -->
					<image
						src="https://shegnqx.oss-cn-beijing.aliyuncs.com/20240424/94cc53304d6f469b9bbaff215e002093.png"
						style="width: 100%;height: 320rpx;border-radius: 15rpx;"></image>
				</view>
				<!-- #endif -->

				<view class="head_image" :style="item.img>=3?'justify-content: space-between;':''">
					<view v-for="(imgs,indimg) in item.img" :key="indimg" :style="indimg==2?'position: relative;':''"
						@tap.stop="clickItem(7,index,indimg)">
						<image :src="imgs" mode="aspectFill" class="img" :style="item.img>=3?'':'margin-right:15rpx;'">
						</image>
						<view class="imgbox" v-if="indimg==2&&item.imgleng&&item.imgleng.length-item.img.length>0">
							<u-icon name="photo" color="#FFFFFF"></u-icon>
							+{{item.imgleng.length-item.img.length}}
						</view>
					</view>
				</view>

			

				<!-- 分享 评论 点赞  -->
				<view class="user_mk" @tap.stop="clickItem(0,index)">
					<view class="mk1">
						<view class="mk_num">{{item.browseCount?item.browseCount:0}}浏览</view>
					</view>
					<view class="mk2" @tap.stop="clickItem(3,index)">
						<view class="mk_image">
							<image src="../static/images/msg/zans.png" mode="widthFix" v-if="item.goodTalkByUserCount != 1"></image>
							<image src="../static/images/msg/zan1.png" mode="widthFix" v-if="item.goodTalkByUserCount == 1"></image>
						</view>
						<view class="mk_num">{{item.goodTalkCount}}</view>
					</view>

					<view class="mk4" @tap.stop="clickItem(0,index)">
						<view class="mk_image">
							<image src="../static/images/msg/msgs.png" mode="widthFix" v-if="item.commentByUserCount < 1"></image>
							<image src="../static/images/msg/msgon.png" mode="widthFix" v-if="item.commentByUserCount > 0"></image>
						</view>
						<view class="mk_num">{{item.commentCount}}</view>
					</view>
				</view>
				<view class="padding-left-sm" style="color: red;" v-if="item.status==3&&item.auditContent">
					拒绝理由：{{item.auditContent}}
				</view>
			</view>

		</view>
		<view class="home-list-items" @tap.stop="clickItem(99,item)" v-else>
			<image mode="aspectFill"
				:src="item.imageUrl ? item.imageUrl : 'https://thirdwx.qlogo.cn/mmopen/vi_32/Q0j4TwGTfTJBRaH7h6tspibu1DpK27Jia5UwJZmq3DViaU55vJLctJX9koGA4BcSTmghhN1opRTaMCEYAOaQicQfibQ/132'">
			</image>
		</view>
	</view>
</template>

<script>
	export default {
		props: {
			//背景颜色
			bgColor: {
				type: String,
				default: '#ffffff'
			},
			list: {
				type: Array,
				default: []
			},
			className: {
				type: Boolean,
				default: false
			},
			currents: {
				type: Number,
				default: '0'
			},

		},
		data() {
			return {
				userId: uni.getStorageSync('userId'),
				erweima: uni.getStorageSync('erweima') ? uni.getStorageSync('erweima') : '否'
			}
		},
		methods: {
			play(e) {
				console.log(e)
			},
			//转换日期格式
			formatDate(dateString) {
				// 确保输入的字符串是日期格式
				const regex = /^(\d{4})-(\d{2})-(\d{2}) (\d{2}):(\d{2}):(\d{2})$/;
				const match = dateString.match(regex);

				if (match) {
					// 返回去掉年的日期格式
					return `${match[2]}-${match[3]} ${match[4]}:${match[5]}:00`;
				} else {
					return "Invalid date format";
				}
			},
			clickItemss() {
				console.log
			},
			clickItem(index, item, ind) {
				this.$emit('click', {
					index: index,
					id: item,
					ind: ind
				});
			}
		}
	}
</script>

<style lang="less">
	.head {
		width: 100%;
		color: #FFFFFF;
		/* padding-bottom: 100rpx; */
	}

	button::after {
		border: none;
		background-color: none;
	}

	button {
		display: flex;
		align-items: center;
		position: relative;
		display: block;
		margin-left: auto;
		margin-right: auto;
		padding-left: 0px;
		padding-right: 0px;
		box-sizing: border-box;
		text-decoration: none;
		line-height: 96rpx;
		overflow: hidden;
		color: #FFFFFF;
		/* background-color: #fff; */
		background-color: rgba(255, 255, 255, 0) !important;
		font-size: 28rpx;
		width: 100%;
		height: 100%;
		color: #21FD91;
	}

	.head_box {
		/* background: #FFFFFF; */
		padding-top: 5rpx;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 30rpx 20rpx;
		

		.head_img image {
			width: 90rpx;
			height: 90rpx;
			border-radius: 100rpx;
		}

		.head_data {
			color: #A8A8A8;
			font-size: 26rpx;
		}

		.head_name {
			color: #000000;
			font-size: 28rpx;
			font-weight: bold;
		}

		.womanbox {
			background: #F948B9;
			border-radius: 55rpx;
			font-family: Microsoft YaHei;
			font-weight: 400;
			font-size: 22rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-right: 20rpx;
			height: 38rpx;
			padding: 0 15rpx;
		}

		.manbox {
			background: #48A0F9;
			border-radius: 55rpx;
			font-family: Microsoft YaHei;
			font-weight: 400;
			font-size: 22rpx;
			color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;
			margin-right: 20rpx;
			height: 38rpx;
			padding: 0 15rpx;
		}

		.guanzhu {
			border-radius: 55rpx;
			border: 1px solid #1DA25F;
			font-family: Microsoft YaHei;
			font-weight: 400;
			color: #1DA25F;
			padding: 8rpx 25rpx;
			font-size: 26rpx;
		}

		.head_conten {
			letter-spacing: 2rpx;
			font-size: 28rpx;
			margin-top: 30rpx;
			color: #000000;
		}

		.head_image {
			margin-top: 20rpx;
			display: flex;
			align-items: center;


			.img {
				width: 210rpx;
				height: 180rpx;
				border-radius: 15rpx;
			}

			.imgbox {
				position: absolute;
				bottom: 20rpx;
				right: 20rpx;
				z-index: 9;
				background: rgba(0, 0, 0, 0.5);
				// background: red;
				font-family: Microsoft YaHei;
				font-weight: 400;
				font-size: 24rpx;
				color: #FFFFFF;
				display: flex;
				align-items: center;
				justify-content: center;
				padding: 2rpx 10rpx;
				border-radius: 12rpx;
			}
		}

	}




	/* 分享 评论 点赞 */
	.user_mk {
		width: 95%;
		margin: 0 auto;
		display: flex;
		
	}

	.mk1 {
		flex: 1;
		// height: 80rpx;
		display: flex;
		justify-content: left;
		align-items: center;
	}

	.mk2 {
		flex: 1;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.mk3 {
		flex: 1;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.mk4 {
		flex: 1;
		display: flex;
		justify-content: flex-end;
		align-items: center;
	}

	.mk_image {
		width: 46rpx;
		height: 46rpx;
		display: flex;
		align-items: center;
	}

	.mk_image image {
		width: 38rpx;
		height: 38rpx;
	}

	.mk_num {

		font-size: 24rpx;
		 
		font-weight: 500;
		color: #A8A8A8;
		/* margin-top: -8rpx; */
	}

	/* 用户评论 */
	.user_pl {
		width: 100%;
		margin-top: 20rpx;
	}

	.pl_name {
		font-size: 24rpx;
		font-family: PingFang SC Bold, PingFang SC Bold-Bold;
		font-weight: 700;
		text-align: left;
		color: #999999;
		line-height: 32rpx;
	}

	.pl {
		width: 90%;
		margin: 0 auto;
		display: flex;
		justify-content: left;
		align-items: center;
		height: 50rpx;
		font-size: 24rpx;
		color: #999999;
	}

	.gengduo {
		height: 80rpx;
		display: flex;
		justify-content: center;
		align-items: center;
		font-size: 20rpx;
		color: #999999;
		letter-spacing: 2rpx;
	}

	.gengduo image {
		width: 16rpx;
		height: 10rpx;
	}

	.home-list-items {
		// margin-top: 30rpx;
		position: relative;
		// width: 100%;
		border-radius: 15rpx;
		margin: 20rpx 30rpx;

		image {
			width: 690rpx;
			height: 200rpx;
			border-radius: 24rpx;
		}
	}

	.quzniz {
		image {
			width: 30rpx;
			height: 30rpx;
			margin-right: 10rpx;
		}

		display: flex;
		align-items: center;
		background: #FFFFFF;
		border-radius: 50rpx;
		border: 1px solid #1DA25F;
		 
		font-weight: 500;
		font-size: 22rpx;
		color: #1EB05F;
		padding: 6rpx 15rpx;
	}
</style>