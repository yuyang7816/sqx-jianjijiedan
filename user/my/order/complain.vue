<template>
	<view class="page" style="background-color: #FFFFFF;">
		<!-- #ifdef MP-WEIXIN -->
		<view class="margin-lr" v-if="XCXIsSelect!='是'">
			此投诉为本小程序自有投诉渠道，非微信官方投诉渠道
		</view>
		<!-- #endif -->
		<view class="feedback-title">
			<text>投诉内容</text>
		</view>
		<view class="feedback-body"><textarea placeholder="请输入投诉内容..." v-model="sendDate.content"
				class="feedback-textare" /></view>
		<view class="feedback-title">
			<text>投诉图片</text>
		</view>
		<!-- 	<view class="release_image">
		<shmily-drag-image :list.sync="imageList" :number="6"></shmily-drag-image>
	</view> -->
		<view class="margin-tb-sm">
			<view class="flex flex-wrap justify-between padding-lr">
				<view v-for="(item,index) in imageList" :key="index" class="flex align-center justify-center radius"
					style="background: #F5F5F5;width: 150rpx;height: 150rpx;margin-bottom: 12rpx;position: relative;">
					<image :src="item" style="width: 150rpx;height: 150rpx;border-radius: 8rpx;" mode="">
					</image>
					<view style="position: absolute;top: -10rpx;right: -10rpx;">
						<u-icon @click="dleteImg(index)" name="close-circle" color="red" size="35"></u-icon>
					</view>
				</view>
				<view @click="uploudImg(2)" v-if="imageList.length<6" class="flex align-center justify-center radius"
					style="background: #F5F5F5;width: 150rpx;height: 150rpx;margin-bottom: 12rpx;">
					<view class="text-center">
						<image src="../static/photo.png" style="width: 54rpx;height: 47rpx;"></image>
						<view style="font-size: 24rpx;color: #333333;">添加图片</view>
					</view>
				</view>
				<view class="flex align-center justify-center" style="background: #F5F5F5;width: 150rpx;height: 0rpx;">
				</view>
				<view class="flex align-center justify-center" style="background: #F5F5F5;width: 150rpx;height: 0rpx;">
				</view>

			</view>
		</view>
		<button class="feedback-submit" @tap="send">提交投诉</button>
	</view>
</template>

<script>
	import shmilyDragImage from '../components/shmily-drag-image/shmily-drag-image.vue'
	import configdata from '@/common/config.js';
	export default {
		components: {
			shmilyDragImage
		},
		data() {
			return {
				msgContents: ['界面显示错乱', '启动缓慢，卡出翔了', 'UI无法直视，丑哭了', '偶发性崩溃'],
				stars: [1, 2, 3, 4, 5],
				imageList: [],
				byUserId: '',
				platform: 1,
				platformId: '',
				sendDate: {
					content: '',
					contact: ''
				},
				XCXIsSelect: '否'
			};
		},
		onLoad(e) {
			this.XCXIsSelect = this.$queue.getData("XCXIsSelect");
			if (e.byUserId) {
				this.byUserId = e.byUserId;
			}
			if (e.platform) {
				this.platform = e.platform;
			}
			if (e.platformId) {
				this.platformId = e.platformId;
			}
		},
		methods: {
			//根据下标删除数组元素
			dleteImg(index) {
				this.imageList.splice(index, 1)
			},
			//上传图片
			uploudImg(type) {
				let that = this
				
				let count = 6 - that.imageList.length
				uni.chooseImage({
					count: count,
					// #ifdef APP
					sourceType: ['album'],
					// #endif
					// #ifndef APP
					sourceType: ['album', 'camera'],
					// #endif
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							uni.showLoading({
								title: '上传中'
							});
							uni.uploadFile({ // 上传接口
								url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								// url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									uni.hideLoading();
									let url = JSON.parse(uploadFileRes.data)
									if (url.code == 0) {
										that.imageList.push(url.data)
									} else {
										uni.showToast({
											title: url.msg,
											icon: 'none'
										})
									}

								}
							});
						}
					}
				})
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
			send() {
				//发送反馈
				let images = '';
				let userId = this.$queue.getData('userId');
				if (!this.sendDate.content) {
					uni.showToast({
						icon: 'none',
						title: '请输入投诉内容'
					});
					return;
				}
				if (this.imageList.length == 0) {
					uni.hideLoading();
					this.$queue.showToast('请添加图片!');
					return;
				} else {
					for (var i = 0; i < this.imageList.length; i++) {
						if (i === 0) {
							images = this.imageList[i];
						} else {
							images = images + ',' + this.imageList[i];
						}
					}
				}
				if (!this.byUserId) {
					uni.showToast({
						icon: 'none',
						title: '当前用户已被封禁'
					});
					return;
				}
				this.$queue.showLoading('加载中...');
				this.$Request.postJson('/app/message/insertMessage', {
					content: this.sendDate.content,
					image: images,
					state: 3,
					platform: this.platform,
					userId: userId,
					byUserId: this.byUserId,
					platformId: this.platformId
				}).then(res => {
					if (res.code === 0) {
						this.$queue.showToast('投诉成功，等待平台处理！')
						setTimeout(function() {
							uni.navigateBack();
						}, 2000);
					} else {
						uni.hideLoading();
						uni.showModal({
							showCancel: false,
							title: '投诉失败',
							content: res.msg
						});
					}
				});
			}
		}
	};
</script>

<style>
	/* @font-face {
		font-family: uniicons;
		font-weight: normal;
		font-style: normal;
		src: url('https://img-cdn-qiniu.dcloud.net.cn/fonts/uni.ttf') format('truetype');
	} */

	text {
		/* color: #FFFFFF; */
	}

	page {
		background-color: #FFFFFF !important;
	}

	view {
		font-size: 28upx;
	}

	.release_image {
		margin: 0 20rpx;
		width: 95%;
		/* margin: 0 auto; */
	}

	/*问题反馈*/
	.feedback-title {
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		align-items: center;
		padding: 0 30upx;
		/* color: #8f8f94; */
		color: #000;
		font-size: 28upx;
	}

	.feedback-star-view.feedback-title {
		justify-content: flex-start;
		margin: 0;
	}

	.feedback-body {
		font-size: 28upx;
		padding: 0 16upx;
		margin: 20rpx 30upx;
		border-radius: 16upx;
		background: #F5F5F5;
		color: #000;
	}

	.feedback-textare {
		height: 200upx;
		font-size: 28upx;
		line-height: 50upx;
		width: 100%;
		box-sizing: border-box;
		padding: 10upx 0upx 0;
	}

	.feedback-input {
		font-size: 32upx;
		height: 60upx;
		padding: 15upx 20upx;
		line-height: 60upx;
	}


	.feedback-submit {
		background: #0ED288;
		color: #ffffff;
		margin: 20upx;
		margin-top: 32upx;
	}
</style>