<template>
	<view class="release" v-if="shangxianSelect != '否'">
		<view class="tiits" v-if="tipcont">{{tipcont}}</view>
		<view class="info flex aligin-center justify-center">
			<view class="info-box">
				<!-- 动态内容 -->
				<view class="info-box-contont">
					<!-- 	<u--textarea border="none" v-model="contont" height="240rpx" placeholder="此时此刻,想和大家分享什么？"
						:autoHeight="false"></u--textarea> -->
					<textarea @blur="bindTextAreaBlur" v-model="contont" placeholder="此时此刻,想和大家分享什么？" height="240rpx"
						:autoHeight="false" />
				</view>
				<!-- 上传图片/视频 -->
				<view class="info-box-uploud flex flex-wrap justify-between">
					<view v-for="(item,index) in uploudList" :key="index"
						class="info-box-uploud-item flex aligin-center justify-center">
						<image v-if="item.type == 1" :src="item.src" mode="aspectFill"></image>
						<video v-else :src="item.src" :controls="false"></video>
						<view class="info-box-uploud-item-close" @click="removeImg(index)">
							<u-icon name="close-circle-fill" color="red" size="40"></u-icon>
						</view>
					</view>
					<view @click="openShoeType" class="info-box-uploud-item flex aligin-center justify-center">
						<u-icon name="plus" color="#dddcda" size="38"></u-icon>
					</view>
					<view class="info-box-uploud-item flex aligin-center justify-center" style="height: 0;padding: 0;">

					</view>
				</view>
				<!-- 地址/关联活动 -->
				<!-- <view class="info-box-address flex aligin-center flex-wrap">
					<view @click="openMap()" class="info-box-address-l flex align-center margin-right margin-bottom-sm">
						<u-icon name="map-fill" color="#1EB05F" size="28"></u-icon>
						<text class="text-cut" style="max-width: 300rpx;">{{address?address:'点击选择位置'}}</text>
					</view>

				</view> -->
			</view>
		</view>

		<!-- 发布按钮 -->
		<view class="submitBtn flex align-center justify-center">
			<view @tap="$u.throttle(submited, 500)" class="submitBtn-box flex align-center justify-center">
				我要发啦
			</view>
		</view>

		<!-- 选择上传类型(视频/图片) -->
		<!-- 	<u-action-sheet :actions="listType" :title="title" @select="select" round="24" @close="close"
			:safeAreaInsetBottom="true" :show="show"></u-action-sheet> -->
		<u-action-sheet :list="listType" v-model="show" @click="select" @close="close"
			:safe-area-inset-bottom="true"></u-action-sheet>

		<!-- 隐私弹框  -->
		<u-popup :show="isShowTips" zIndex="99999999" mode="top">
			<view class="tips">
				申请(位置信息)权限，便于您使用该功能发布动态上传位置
			</view>
		</u-popup>

		<u-popup :show="isShowTipsImg" zIndex="99999999" mode="top">
			<view class="tips">
				申请(相册)权限，便于您使用该功能上传您的照片/图片/视频，发布动态
			</view>
		</u-popup>
	</view>
</template>

<script>
	import configdata from '@/common/config.js';
	import empty from '@/components/empty.vue'
	import {
		showLoading
	} from '../../common/queue';
	export default {
		components: {
			empty
		},
		data() {
			return {
				shangxianSelect: '否',
				contont: '', //文字内容
				title: '选择上传类型',
				listType: [{
						text: '上传图片',
						type: 1,
					},
					{
						text: '上传视频',
						type: 2
					},
				],
				show: false, //是否显示类型选择
				uploudList: [], //上传资源数组
				type: 0, //上传类型 1:图片 2:视频


				scrollTop: 0,
				
				videoUrl: [], //视频数组
				img: [], //图片
				talkId: '',

				tipcont: '',



				isShowTips: false,
				isShowTipsImg: false,
				createTime: ''

			}
		},
		onLoad(d) {
			if (d.talkId) {
				this.talkId = d.talkId
				this.getCont()
			} 

			//动态发布文字配置
			this.$Request.getT('/app/common/type/1020').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.tipcont = res.data.value
					}
				}
			});

			// #ifdef MP-WEIXIN
			this.shangxianSelect = this.$queue.getData('shangxianSelect');
			// #endif
			// #ifndef MP-WEIXIN
			this.shangxianSelect = '是';
			// #endif
			if (this.shangxianSelect === '否') {
				uni.setNavigationBarTitle({
					title: '设置'
				})
			} else {
				uni.setNavigationBarTitle({
					title: '发布动态'
				})
			}

		},
		methods: {
			bindTextAreaBlur: function(e) {
				console.log(e.detail.value)
			},

			openShoeType() {
				let index = this.uploudList.findIndex(item => item.type != 1)
				console.log(index)
				let that = this
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipsImg = true
						plus.android.requestPermissions(['android.permission.READ_EXTERNAL_STORAGE'], (success) => {
							that.isShowTipsImg = false
						}, (err) => {
							that.isShowTipsImg = false
						})
						return
					} else {
						that.isShowTipsImg = false
					}

				}
				// #endif
				if (index != -1) {
					that.listType = [{
						text: '上传图片',
						type: 1,
					}]
				} else {
					that.listType = [{
							text: '上传图片',
							type: 1,
						},
						{
							text: '上传视频',
							type: 2
						},
					]
				}
				that.show = true
			},
			getCont() {
				let data = {
					talkId: this.talkId
				}
				this.$Request.getT('/app/gambit/selectById', data).then(res => {
					if (res.status == 0) {
						this.contont = res.data.content
						let img = []
						if (res.data.img) {
							img = res.data.img.split(',')
						}
						let videoUrl = []
						if (res.data.videoUrl) {
							videoUrl = res.data.videoUrl.split(',')
						}

						let arr = []
						img.map(item => { //图片
							let data = {}
							data.type = 1;
							data.src = item
							arr.push(data)
						})

						videoUrl.map(item => { //视频
							let data = {}
							data.type = 2;
							data.src = item
							arr.push(data)
						})

						this.uploudList = arr
						let index = this.uploudList.findIndex(item => item.type != 1)
						if (index != -1) {
							this.listType = [{
								text: '上传图片',
								type: 1,
							}]
						} else {
							this.listType = [{
									text: '上传图片',
									type: 1,
								},
								{
									text: '上传视频',
									type: 2
								},
							]
						}
						this.createTime = res.data.createTime
						
						this.activityId = res.data.activityId

					} else {
						uni.hideLoading();
						this.$queue.showToast(res.msg);
					}
				});
			},
			//发布活动
			submited() {
				if (!this.contont) {
					uni.showToast({
						title: '请输入要分享的内容',
						icon: 'none'
					})
					return
				}
				if (this.$queue.getChatSearchKeys(this.contont)) {
					uni.showToast({
						title: "输入内容带有非法关键字请重新输入",
						mask: false,
						duration: 1500,
						icon: "none"
					});
					this.$Request.postT('/app/risk/insertRisk?riskType=2&content=' + this.contont).then(res => {})
					return;
				}
				if (this.uploudList.length <= 0) {
					uni.showToast({
						title: '请上传图片或者视频',
						icon: 'none'
					})
					return
				}
				this.uploudList.map(item => {
					if (item.type == 1) { //图片
						this.img.push(item.src)
					} else {
						this.videoUrl.push(item.src)
					}
				})
				uni.showLoading({
					title: '加载中...'
				})
				let userId = this.$queue.getData('userId');
				let data = {
					userId: userId,
					content: this.contont,
					img: this.img.toString(),
					videoUrl: this.videoUrl.toString(),
					activityId: this.activityId,
					createTime: this.createTime
				}
				if (this.talkId) {
					data.talkId = this.talkId
					this.$Request.postJson('/app/gambit/updateTalk', data).then(res => {
						if (res.status == 0) {
							uni.hideLoading();
							this.$queue.showToast('修改成功');
							setTimeout(d => {
								uni.redirectTo({
									url: '/my/detail/dongtai'
								})
							}, 1000)
						} else {
							uni.hideLoading();
							this.$queue.showToast(res.msg);
						}
						this.img = []
						this.videoUrl = []
					});
				} else {

					this.$Request.postJson('/app/gambit/saveTalk', data).then(res => {
						if (res.status == 0) {
							uni.hideLoading();
							this.$queue.showToast('发布成功');
							setTimeout(d => {
								uni.redirectTo({
									url: '/my/detail/dongtai'
								})
							}, 1000)
						} else {
							uni.hideLoading();
							this.$queue.showToast(res.msg);
						}
						this.img = []
						this.videoUrl = []
					});
				}

			},
			//移除上传
			removeImg(index) {
				this.uploudList.splice(index, 1)
			},
			/**
			 * @param {Object} type 类型 1:图片 2:视频
			 * 上传资源
			 */
			uploudRes(type) {
				let that = this
				let arr = []
				if (type == 1) { //图片
					uni.chooseImage({
						count: 8,
						sourceType: ['album', 'camera'],
						success: res => {
							for (let i = 0; i < res.tempFilePaths.length; i++) {
								uni.showLoading({
									title: '上传中'
								});
								uni.uploadFile({ // 上传接口
									// url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
									url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
									filePath: res.tempFilePaths[i],
									name: 'file',
									success: (uploadFileRes) => {
										uni.hideLoading();
										let url = JSON.parse(uploadFileRes.data)
										if (url.code == 0) {
											let data = {
												src: url.data,
												index: i,
												type: 1
											}
											arr.push(data)
											arr.sort((a, b) => a.index - b.index);
											that.uploudList = arr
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
				} else { //视频
					uni.chooseVideo({
						count: 1,
						sourceType: ['album', 'camera'],
						success: res => {
							console.log(res)
							// for (let i = 0; i < res.tempFilePath.length; i++) {
							uni.showLoading({
								title: '上传中'
							});
							uni.uploadFile({ // 上传接口
								// url: that.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePath,
								name: 'file',
								success: (uploadFileRes) => {
									uni.hideLoading();
									let url = JSON.parse(uploadFileRes.data)
									that.ysVider(url.data)
									if (url.code == 0) {
										let data = {
											src: url.data,
											type: 2
										}
										that.uploudList.push(data)
									} else {
										uni.showToast({
											title: url.msg,
											icon: 'none'
										})
									}

								}
							});
							// }
						}
					})
				}

			},
			ysVider(tempFilePath) {
				wx.compressVideo({
					bitrate: 720,
					fps: 60,
					quality: 'medium',
					resolution: 1,
					src: tempFilePath,
					success(comRes) {
						console.log("comRes=-==", comRes)
					},
					fail(comErr) {
						// that.setUpload(2)
						console.log("comErr=-==", comErr)
					}
				})
			},
			select(e) {
				console.log(e,'==========')
				let index = this.listType[e].type
				this.uploudRes(index)
			},
			//关闭选择
			close() {
				this.show = false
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
			}
		}
	}
</script>

<style lang="scss">
	page {
		background: #EAF0F8;
	}

	.tips {
		width: 100%;
		padding: 30rpx;
		font-size: 26rpx;
		color: #333333;
		position: fixed;
		top: 30rpx;
		left: 0;
		z-index: 99999 !important;
		background-color: #ffffff;
	}

	.tiits {
		 
		font-weight: 500;
		font-size: 24rpx;
		color: #1EB05F;
		width: 686rpx;
		margin: 30rpx auto 0;
	}

	.info {
		width: 100%;
		height: auto;
		margin-top: 20rpx;
		


		.info-box {
			width: 686rpx;
			height: 100%;
			background-color: #ffffff;
			border-radius: 16rpx;
			padding: 30rpx ;
		}

		.info-box-contont {
			width: 100%;
		}

		.info-box-uploud {
			width: 100%;
		}

		.info-box-uploud-item {
			background-color: #f1f0ee;
			width: calc(100% / 3 - 20rpx);
			height: 200rpx;
			border-radius: 16rpx;
			margin-top: 20rpx;
			position: relative;
			padding: 10rpx;

			image {
				width: 100%;
				height: 100%;
				border-radius: 16rpx;
			}

			video {
				width: 100%;
				height: 100%;
				border-radius: 16rpx;
			}

			.info-box-uploud-item-close {
				position: absolute;
				right: -10rpx;
				top: -10rpx;
			}
		}

		.info-box-address {
			margin-top: 40rpx;
		}

		.info-box-address-l {
			border: 1px solid #1EB05F;
			border-radius: 44rpx;
			font-size: 24rpx;
			padding: 6rpx 20rpx;
			color: #1EB05F;
		}

		.info-box-address-r {
			background: linear-gradient(0deg, #0ED288, #79DFBD);
			border-radius: 44rpx;
			font-size: 24rpx;
			padding: 6rpx 20rpx;
			color: #ffffff;

		}

	}

	.submitBtn {
		width: 100%;
		height: 88rpx;
		margin-top: 100rpx;

		.submitBtn-box {
			width: 686rpx;
			height: 100%;
			background:linear-gradient(0deg, #0ED288, #79DFBD);
			border-radius: 50rpx;
			color: #ffffff;
			font-weight: bold;
		}
	}

	.list_view {
		width: 686rpx;
		margin: 0 auto;
		height: 500rpx;

		.list_item {
			width: 686rpx;
			background: #FFFFFF;
			margin-top: 24rpx;
			border-radius: 24rpx;
			position: relative;

			.item_state {
				width: 140rpx;
				height: 47rpx;
				background: #1EB05F;
				color: #FFFFFF;
				font-size: 26rpx;
				 
				font-weight: 500;
				text-align: center;
				line-height: 47rpx;
				border-radius: 6rpx;
				border-top-right-radius: 24rpx;
				border-bottom-left-radius: 50rpx;
				position: absolute;
				right: 0rpx;
			}

			.item_name {
				font-size: 32rpx;
				 
				font-weight: bold;
				color: #333333;
			}

			.item_rightview {
				margin-top: 10rpx;
				align-items: center;

				image {
					width: 27rpx;
					height: 27rpx;
				}

				text {
					margin-left: 10rpx;
					font-size: 24rpx;
					 
					font-weight: 500;
					color: #666666;
				}

				.add {
					margin-left: 10rpx;
					font-size: 24rpx;
					 
					font-weight: 500;
					color: #666666;
				}
			}

			.item_renshu {
				font-size: 24rpx;
				 
				font-weight: 500;
				width: 100rpx;
				color: #999999;

				image {
					width: 32rpx;
					height: 32rpx;
				}
			}

			image {
				width: 279rpx;
				height: 221rpx;
				border-radius: 12rpx;
			}

			.item_label {
				position: absolute;
				bottom: 6rpx;
				right: 0rpx;
				display: flex;
				align-items: center;

				.mf {
					// width: 81rpx;
					// height: 37rpx;
					// background: #80B92A;
					// opacity: 0.8;
					background: rgba(128, 185, 42, 0.8);
					border-radius: 4rpx 4rpx 4rpx 4rpx;
					font-size: 26rpx;
					 
					font-weight: 500;
					color: #FFFFFF;
					padding: 4rpx 20rpx;
				}

				.man {
					// width: 116rpx;
					// height: 37rpx;
					// background: #FFCB80;
					// opacity: 0.8;
					background: rgba(255, 203, 128, 0.8);
					border-radius: 4rpx 4rpx 12rpx 4rpx;
					font-size: 26rpx;
					 
					font-weight: 500;
					color: #FFFFFF;
					margin-left: 10rpx;
					padding: 4rpx 15rpx;
				}
			}
		}
	}

	.box {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 0rpx;
		padding: 15rpx;
		display: flex;

		.rightImg {
			width: 141rpx;
			height: 141rpx;
			border-radius: 16rpx;
		}

		.left {
			margin-left: 10rpx;

			.titname {
				display: flex;
				align-items: center;

				.title {
					width: 380rpx;
					/* 设置容器宽度 */
					overflow: hidden;
					/* 隐藏溢出的文本 */
					white-space: nowrap;
					/* 防止文本换行 */
					text-overflow: ellipsis;
					/* 溢出部分用省略号表示 */
					 
					font-weight: 800;
					font-size: 30rpx;
					color: #141414;
				}

				image {
					width: 27rpx;
					height: 25rpx;
					margin-right: 6rpx;
				}
			}

			.tit {
				 
				font-weight: 500;
				font-size: 26rpx;
				color: #999999;
				
			}

			.tits {
				 
				font-weight: 500;
				font-size: 24rpx;
				color: #999999;
			}

		}

	}

	.scroll-Y {
		height: 600rpx;
	}
</style>