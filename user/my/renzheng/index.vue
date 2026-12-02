<template>
	<view>
		<view class="text-center text-red bg-white" v-if="rzStatus==2&&remek">拒绝原因：{{remek}}</view>

		<view class=" box">
			<view class="boxItem">
				<view class="title">真实姓名 </view>
				<view class="">
					<u-input placeholder="请输入真实姓名" v-model="name" />
				</view>
			</view>
			<view class="boxItem">
				<view class="title">证件号码 </view>
				<view class="">
					<u-input placeholder="请输入证件号码" v-model="idNumber" />
				</view>
			</view>
			<view class="boxItem">
				<view class="title">性别 </view>
				<view class="padding-bottom-xs padding-top-sm" @click="show = true">
					<view v-if="sexName">{{sexName}}</view>
					<view class="input-placeholder" v-else>请选择性别</view>
				</view>
			</view>
			<view class="boxItem" style="border-bottom: none;">
				<view class="title">联系方式 </view>
				<view class="">
					<u-input placeholder="请输入联系方式" v-model="phone" />
				</view>
			</view>
		</view>
		<view class=" box ">
			<view class="title padding-top">上传身份证正面</view>
			<view class="margin-top boxImage">
				<view @click="addImages(1)" v-if="!front" class="flexCenter">
					<image src="../static/photo.png" mode="widthFix" style="width: 54rpx;"></image>
					<view class="text-sm  margin-top-xs">添加图片</view>
				</view>
				<image @click="disabled? '':addImages(1)" v-else :src="front" mode="aspectFill"
					style="width: 100%;height: 150rpx;">
				</image>
			</view>
			<view class="title padding-top">上传身份证反面</view>
			<view class="margin-top boxImage">
				<view @click="addImages(2)" v-if="!back" class="flexCenter">
					<image src="../static/photo.png" mode="widthFix" style="width: 54rpx;"></image>
					<view class="text-sm margin-top-xs">添加图片</view>
				</view>
				<image @click="disabled? '':addImages(2)" v-else :src="back" mode="aspectFill"
					style="width: 100%;height: 150rpx;">
				</image>
			</view>
		</view>

		<view class="btn" v-if="!disabled" @click="submit">提交认证</view>

		<u-select v-model="show" :list="list" @confirm="confirm"></u-select>
	</view>
</template>

<script>
	import configdata from '@/common/config.js';

	export default {
		data() {
			return {
				disabled: false,

				bgCol2: '#02C87D',
				name: '', //姓名
				idNumber: '', //证件号码
				sex: '',
				sexName: '',

				phone: '',
				front: '',
				back: '',
				remek: '',

				customStyle: {
					backgroundColor: '#02C87D',
					color: '#FFFFFF',
					border: 0
				},

				show: false,
				list: [{
					value: '1',
					label: '男'
				}, {
					value: '2',
					label: '女'
				}],
				rzStatus:-1
			}
		},
		onLoad() {
			this.getUserInfo()

		},
		onShow() {

		},
		methods: {
			// 注意返回值为一个数组，单列时取数组的第一个元素即可(只有一个元素)
			confirm(e) {
				console.log(e);
				this.sexName = e[0].label
				this.sex = e[0].value
			},
			submit() {
				if (!this.name) {
					uni.showToast({
						title: '请输入真实姓名',
						icon: 'none',
						duration: 1000
					})
					return;
				}

				if (!this.idNumber) {
					uni.showToast({
						title: '请输入身份证号',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				let regX =
					/^[1-9]\d{5}(18|19|([23]\d))\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/;
				if (!regX.test(this.idNumber)) {
					uni.showToast({
						title: '请输入正确的身份证号',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				if (!this.sex) {
					uni.showToast({
						title: '请选择性别',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				if (!this.phone) {
					uni.showToast({
						title: '请输入联系方式',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				if (!this.front) {
					uni.showToast({
						title: '请上传身份证正面',
						icon: 'none',
						duration: 1000
					})
					return;
				}
				if (!this.back) {
					uni.showToast({
						title: '请上传身份证反面',
						icon: 'none',
						duration: 1000
					})
					return;
				}


				let data = {
					name: this.name,
					idNumber: this.idNumber,
					front: this.front,
					back: this.back,
					phone: this.phone,
					sex: this.sex
				}

				this.$Request.post("/app/userCertification/insert", data).then(res => {
					if (res.code == 0) {
						uni.showToast({
							title: '认证提交成功！',
							icon: 'none'
						})
						setTimeout(function() {
							uni.navigateBack()
						}, 1000)
					} else {
						uni.showToast({
							title: res.msg,
							icon: 'none'
						})
					}
				});
			},
			getUserInfo() {
				this.$Request.get("/app/userCertification/queryInsert").then(res => {
					console.log(res)
					if (res.code == 0) {
						this.name = res.data.name ? res.data.name : ''
						this.idNumber = res.data.idNumber ? res.data.idNumber : ''
						this.front = res.data.front ? res.data.front : ''
						this.back = res.data.back ? res.data.back : ''
						this.phone = res.data.phone
						this.sex = res.data.sex 
						if (res.data.sex == 1) {
							this.sexName = '男'
						} else {
							this.sexName = '女'
						}
						if (res.data.status == 1||res.data.status == 0) {
							this.disabled = true
						}
						this.rzStatus = res.data.status 
						if (res.data.status == 2) {
							this.remek = res.data.remek ? res.data.remek : ''
						}
					}
				});
			},
			addImages(e) {
				uni.chooseImage({
					count: 1,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < 1; i++) {
							this.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								// url: this.config("APIHOST1") +'/alioss/upload', //真实的接口地址https://xxpwadmin.xianmxkj.com/sqx_fast/alioss/upload
								url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload',
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									if (e == 1) {
										this.front = JSON.parse(uploadFileRes.data).data
									} else if (e == 2) {
										this.back = JSON.parse(uploadFileRes.data).data
									}
									uni.hideLoading();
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
		}
	}
</script>

<style lang="scss">
	page {
		background-color: #F7F7F7;
	}

	.bg {
		background-color: #FFFFFF;
	}

	.input-placeholder {
		 
		font-weight: 500;
		font-size: 26rpx;
		color: #333333 !important;
	}

	.box {
		background: #FFFFFF;
		border-radius: 24rpx;
		margin: 20rpx 30rpx;
		padding: 0 30rpx 30rpx 30rpx;

		.title {
			 
			font-weight: 800;
			font-size: 28rpx;
			color: #333333;
		}

		.boxItem {
			border-bottom: 1rpx solid #F2F2F2;
			padding-top: 30rpx;

		}
	}

	.boxImage {
		background: #F5F5F5;
		width: 150rpx;
		height: 150rpx;
		position: relative;
		border-radius: 12rpx;

		image {
			width: 150rpx;
			height: 150rpx;
			border-radius: 12rpx;
		}
	}

	.flexCenter {
		display: flex;
		align-items: center;
		flex-direction: column;
		justify-content: center;
		width: 150rpx;
		height: 150rpx;

	}

	.btn {
		margin: 60rpx 30rpx;
		height: 88rpx;
		background: #02C87D;
		border-radius: 44rpx;
		 
		font-weight: bold;
		font-size: 28rpx;
		color: #FFFFFF;
		display: flex;
		align-items: center;
		justify-content: center;
	}
</style>