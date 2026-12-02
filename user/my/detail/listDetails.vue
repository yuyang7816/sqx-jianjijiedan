<template name="Head">
	<view class="head" v-if="XCXIsSelect=='是'">
		<view class="head_box">
			<view>
				<view class="head_left">
					<view class="flex aligin-center">
						<view class="head_img" @tap.stop="goGuanZhuDetail(item.userId)">
							<image :src="item.imageUrl ? item.imageUrl : '/static/logo.png'"></image>
						</view>
						<view style="margin-left: 20rpx;">
							<view class="head_name" v-if="item.nickName">{{item.nickName}}
								<image src="https://wap.mianyazuju.com/image/yrz.png" v-if="item.consortiaId==1"
									style="width: 25rpx;" mode="widthFix" class="margin-left-xs"></image>

								<image :src="item.tanletImg?item.tanletImg:'../../static/images/my/dazirenzheng.png'"
									style="width: 26rpx;height: 28rpx;margin-left: 10rpx;" v-if="item.tanletName">
								</image>
							</view>
							<view class="flex aligin-center " style="margin-top:6rpx;">
								<view class="head_data">{{item.createTime}}</view>
							</view>
						</view>
					</view>

					<view class="flex align-center">
						<view v-if="item.status==2&&item.userId!=userId&&item.followCount==0">
							<view v-if="item.followCount==0" class="btngz" @click="Follow(item.userId)">
								关注
							</view>
							<view v-if="item.followCount==1" class="btngz" @click="Follow(item.userId)">
								取消关注
							</view>
						</view>
						<view v-if="item.status==2&&item.userId!=userId &&item.followCount==1" @click="goChat()">
							<view class="btngz">私信TA</view>
						</view>
						<view class="margin-left-sm flex aligin-center" v-if="item.userId!=userId"
							@click.stop="goTousu(item.userId,1)">
							<!-- <u-icon name="more-dot-fill" color="#999999" size="28"></u-icon> -->
							<image src="https://wap.mianyazuju.com/image/diandian.png"
								style="width:40rpx;height:10rpx;">
							</image>
						</view>
					</view>
				</view>

				<view class="margin-top-xs">
					<swiper class="swiper-container" :autoplay="true" :interval="4000" :circular="true"
						:indicator-dots="true" indicator-active-color="#1EB05F" indicator-color="#CCCCCC"
						style="height: 800rpx;">
						<block v-for="(image, ind) in item.img" :key="ind" v-if="item.img">
							<swiper-item class="swiper-wrapper" v-if="image" @click="selectImage(item.img,ind)">
								<image lazy-load="true" fade-show="true" :src="image"
									style="width: 100%; height:800rpx;" mode="aspectFill">
								</image>
							</swiper-item>
						</block>
						<block>
							<swiper-item class="swiper-wrapper" v-if="item.videoUrl">
								<video :src="item.videoUrl" style="width: 100%;height: 800rpx;"></video>
							</swiper-item>
						</block>
					</swiper>
				</view>

				<view class="flex align-center margin-top-sm" :class="item.circleName?'justify-between':''">
					<view class="margin-top-sm margin-lr flex align-center" style="color: #1EB05F;"
						v-if="item.address&&currents!=2" @click="openMap()">
						<image src="https://wap.mianyazuju.com/image/dtadd.png" style="width: 22rpx;height: 28rpx;">
						</image>
						<view class="margin-left-xs text-26 text-cut" style="width: 400rpx;">{{item.address}}</view>
					</view>

					<view class="margin-top-sm margin-left" style="color: #1EB05F;"
						v-if="item.distance&&item.distance!=0&&currents==2">
						<text class=" text-26  ">距您{{item.distance}}</text>
					</view>
				</view>

				<view class="head_conten">
					<text>{{item.content}}</text>
				</view>

			</view>


			<view style="width: 100%;height: 11rpx;background: #EAF0F8;" class="margin-top"></view>


			<view class="margin-left margin-top-sm">评论({{commentCount?commentCount:'0'}})</view>
			<!-- 用户评论 -->
			<view class="user_pl margin-top-sm">
				<view class="pl" v-for="(ite,ind) in list" :key="ind" @longpress.stop="opentit(ind,1)">
					<view class="flex">
						<image :src="ite.imageUrl?ite.imageUrl:'../../static/logo.png'"
							@click="goGuanZhuDetail(ite.userId)"></image>
						<view class="margin-left-sm flex-sub">
							<view class="flex align-center justify-between">
								<view class="pl_name" style="color: #9D9EAB;" @click="goGuanZhuDetail(ite.userId)">
									{{ite.nickName}}
								</view>
								<view class="flex aligin-center justify-end"
									style="color: #999999;width: 100rpx;height: 45rpx;"
									@click.stop="dianzan(ite,1,ind,'')">
									<image src="../../static/images/msg/xin.png" v-if="ite.goodUserCounts==0"
										style="width: 30rpx;height: 27rpx;margin-right: 6rpx;margin-top: 2rpx;"></image>
									<image src="../../static/images/msg/xins.png" v-else
										style="width: 30rpx;height: 27rpx;margin-right: 6rpx;"></image>
									<view>{{ite.goodCounts?ite.goodCounts:'0'}}</view>
								</view>
							</view>
							<view class="pl_content" @click="goGuanZhuDetail(ite.userIdStr)" v-if="ite.content">
								{{ite.content}}

								<text class="zhiding" v-if="ite.isRecommend==1">置顶</text>
							</view>
							<view class="margin-top-xs" v-if="ite.contentImg"
								@click.stop="selectImages(ite.contentImg,0)">
								<image :src="ite.contentImg" style="width:200rpx;height:200rpx;border-radius: 10rpx;"
									mode="aspectFill"></image>
							</view>

						</view>
					</view>
					<view style="margin-left:90rpx" class="margin-top-xs flex align-center">
						<view class="pl_names ">{{ite.createTime}}
							<view class="margin-left-sm" v-if="item.userId==ite.userId">作者</view>
							<view class="margin-left-sm" v-if="ite.province">{{ite.province}}</view>
						</view>
					</view>
				</view>
				<!-- 展开更多 -->
				<view class="gengduo" v-for="item in item.gengduo" :key="item.id">
					{{item.name}}
					<image :src="item.icon"></image>
				</view>
				<!-- 加载更多提示 -->
				<view class="s-col " style="margin-top: 30rpx;" v-if="list.length!=0">
					<u-loadmore :status="loadingType" />
				</view>
			</view>
			<view class="padding-bottom padding-lr-sm text-center" v-if="list.length==0">暂无评论</view>
		</view>
		<!-- #ifdef MP-WEIXIN -->
		<view class="padding-bottom margin" style="margin-top: 30rpx;" v-if="unitId">
			<ad :unit-id="unitId" style="width: 100%;"></ad>
			<!-- <video unit-id="adunit-a24034283643aa7f" style="width: 100%;"></video> -->
		</view>
		<!-- #endif -->
		<!-- <tui-modal :show="modal" @cancel="hide" title="打赏用户" :moneyMessage="moneyMessage" place="请输入打赏金额"
			:button="button" @click="handleClick" :moneyType="moneyType" :content="moneycontent">
		</tui-modal>-->

		<!-- 底部聊天输入框 -->
		<view class="input-box">
			<view style="padding:20rpx 20rpx 0 20rpx;" v-if="userTrue">
				<scroll-view class="scroll-view_H" scroll-x="true" scroll-left="120" lower-threshold="10"
					@scrolltolower="scrolltolowerss">
					<view class=" scroll-view-item_H" v-for="(item,index) in guanzhu" :key="index"
						@click="changeuser(item)">
						<image :src="item.avatar" style="height: 80rpx;width: 80rpx;border-radius: 55rpx;">
						</image>
						<view class="tt">
							{{ item.userName }}
						</view>
					</view>
				</scroll-view>
			</view>
			<view class="flex">
				<view
					style="margin-top: 15rpx;width: 60%;background: #F5F5F5;border-radius:50rpx;min-height: 70rpx;overflow: hidden;"
					class="margin-left-sm padding-lr-sm">
					<view class="flex align-center justify-between">
						<input confirm-type="send" maxlength="200" @confirm='setChatSave' type="text" v-model="content"
							:focus="focus" :placeholder="placeholder" @input="input"
							style="color: black;font-size: 26rpx;height: 80rpx;" />

						<view class="flex align-center">
							<!-- <view @click="changeTA">
								<image src="../static/dtat.png" style="width: 45rpx;height: 45rpx;"></image>
							</view> -->

							<view @click="uploudRes" class="margin-left-xs">
								<image src="../static/dtimg.png" style="width: 45rpx;height: 45rpx;"></image>
							</view>
						</view>
					</view>
					<view class="padding-bottom-sm" style="position: relative;width: 80rpx;" v-if="contentImg">
						<image :src="contentImg" style="width: 80rpx;height: 80rpx;border-radius: 12rpx;"
							mode="aspectFill"></image>
						<view style="position: absolute;top: 5rpx;right:5rpx;" @click.stop="clearImage">
							<image src="../static/dtgb.png" style="width:35rpx;height: 35rpx;"></image>
						</view>
					</view>
				</view>

				<view class="flex align-center justify-between " style="width: 40%;margin:10rpx 30rpx 0 10rpx">
					<view class="mk2" @tap="saveLove(item.talkId)">
						<view class="mk_image">
							<image src="../../static/images/msg/zans.png" mode="widthFix"
								v-if="item.goodTalkByUserCount != 1"></image>
							<image src="../../static/images/msg/zan1.png" mode="widthFix"
								v-if="item.goodTalkByUserCount == 1"></image>
						</view>
						<view class="mk_num">{{item.goodTalkCount ? item.goodTalkCount : 0}}</view>
					</view>
					<view class="mk3" @click="subhuifu('',0)">
						<view class="mk_image">
							<image src="../../static/images/msg/msgs.png"></image>
						</view>
						<view class="mk_num">{{item.commentCount ? item.commentCount : 0}}</view>
					</view>
					<!-- #ifndef MP-WEIXIN ||MP-TOUTIAO -->
					<view class="mk4" @tap.stop="showModal()">
						<view class="mk_image">
							<image src="../../static/images/msg/shares.png"></image>
						</view>
						<view class="mk_num">分享</view>
					</view>
					<!-- #endif -->

					<!-- #ifdef MP-WEIXIN  ||MP-TOUTIAO -->

					<view class="mk4" @tap.stop="showModal()" v-if="erweima!='否'">
						<view class="mk_image">
							<image src="../../static/images/msg/shares.png"></image>
						</view>
						<view class="mk_num">分享</view>
					</view>

					<view class="mk4" v-else>
						<button open-type="share" catchtap="share">
							<view class="mk4">
								<view class="mk_image">
									<image src="../../static/images/msg/shares.png"></image>
								</view>
								<view class="mk_num">分享</view>
							</view>
						</button>
					</view>

					<!-- #endif -->
				</view>
			</view>
		</view>




		<tki-qrcode ref="qrcode" :val="urls" :size="200" background="#FFFFFF" foreground="#000000" pdground="#000000"
			:onval="true" :loadMake="true" @result="qrR" :show="false"></tki-qrcode>
		<view class="cu-modal" :class="modalName == 'Image' ? 'show' : ''" @tap="hideModal">
			<view class="cu-dialog" v-if="imgSrc && erweimapath && haibaoShow" @tap="hideModal">
				<view class="bg-img">
					<wmPoster @success="posterSuccess" :imgSrc="imgSrc" :avatar="order.imageUrl" :sex="order.sex"
						:age="order.age" :userName="order.nickName" :hdAdd="order.address" :hdTime="order.activityDate"
						:Referrer="'我的邀请码:'+invitationCode" :QrSrc="erweimapath" :Title="order.content"
						:LineType="false"></wmPoster>
				</view>
			</view>
		</view>


		<u-popup :show="plshow" @close="closepp" :round="24" :closeOnClickOverlay="true">
			<view class="" style="background: #F5F5F5;border-radius: 24rpx;padding:40rpx 30rpx 30rpx;">
				<view class="popupbtn" @click="copyClick()">
					<image src="../static/fizhi.png" style="width: 50rpx;height: 50rpx;margin-right: 15rpx;"></image>
					复制该评论
				</view>

				<view class="popupbtn" @click="detepl('',2)" v-if="userId==item.userId||byUserId==userId">
					<image src="../static/shanchu.png" style="width: 50rpx;height: 50rpx;margin-right: 15rpx;"></image>
					删除
				</view>

				<view class="popupbtn" @click="goTousu('',2)">
					<image src="../static/tousu.png" style="width: 50rpx;height: 50rpx;margin-right: 15rpx;"></image>
					投诉
				</view>
			</view>
		</u-popup>





		<!-- <u-popup :show="Imageshow" @close="Imageshow = false" :round="24" :closeOnClickOverlay="true">
			<view class="" style="background: #F5F5F5;border-radius: 24rpx;padding:40rpx 30rpx 30rpx;">
				<view class="popupbtn" @click="uploadImage()">
					<image src="../static/fizhi.png" style="width: 50rpx;height: 50rpx;margin-right: 15rpx;"></image>
					下载图片
				</view>
			</view>
		</u-popup> -->

		<!-- 隐私弹框  -->
		<u-popup :show="isShowTipImg" zIndex="99999999" mode="top">
			<view class="tips">
				申请相册权限，便于您使用该功能上传您的照片/图片/视频及用于更换头像、保存图片等场景中读取和写入相册和文件内容
			</view>
		</u-popup>
		<!-- <canvas canvas-id="CanvasID" :style="{ width: imgWidth + 'px', height: imgHeight + 'px' }"
			class="cavsy"></canvas> -->
	</view>
</template>

<script>
	import wmPoster from '@/components/wm-poster/wm-posterhd.vue';
	import configdata from '@/common/config.js';
	export default {
		components: {
			wmPoster,
		},
		data() {
			return {
				imgWidth: 350,
				imgHeight: 350,


				content: '',
				userId: '',
				item: {},
				list: [],

				talkId: 0,
				page: 0,
				size: 20,
				loadingType: 'loadmore',
				scrollTop: false,


				XCXIsSelect: '是',

				urls: '',
				haibaoImg: null,
				haibaoShow: false,
				erweimapath: '',
				modalName: '',
				order: {},
				imgSrc: '',
				invitationCode: '',
				currents: '',

				placeholder: '发布评论...',
				byUserIdName: '',
				byUserId: '',
				commentId: '',
				pagepl: 0,
				listpl: [],
				totalpl: 0,

				plshow: false,
				copyContent: '',
				focus: false,

				huifuIndex: 0,
				huifuyiji: '',
				commentCount: '',
				contentImg: '',
				pages: 1,
				guanzhu: [],
				userTrue: false,
				contentUser: '',


				imgageSrc: '',
				canvasImg: '', //canvas生成的图片
				imageSy: 'https://wap.mianyazuju.com/image/shuiyin.png',
				erweima: '否',





				chatConversationId: '',

				unitId: '',
				isShowTipImg: false
			}
		},
		onLoad(d) {
			this.unitId = this.$queue.getData("unitId");

			this.iosShangjia = uni.getStorageSync('iosShangjia')
			this.isGift = uni.getStorageSync('isGift')
			this.erweima = this.$queue.getData("erweima");
			this.XCXIsSelect = this.$queue.getData("XCXIsSelect");
			this.invitationCode = this.$queue.getData("invitationCode");
			this.userId = this.$queue.getData('userId');
			if (d.currents) {
				this.currents = d.currents
			} else {
				this.currents = 0
			}

			this.talkId = d.talkId;

			if (d.invitation) {
				this.$queue.setData('inviterCode', d.invitation);
			}

			// #ifdef MP-WEIXIN
			if (d.scene) {
				const scene = decodeURIComponent(d.scene);
				this.$queue.setData('inviterCode', scene.split(',')[0]);
				this.talkId = scene.split(',')[1]
				this.currents = 0
				this.$queue.setData('inviterCode', scene.split(',')[2]);
			}
			// #endif
			this.$Request.getT('/app/common/type/851').then(res => { //分享图片配置	851
				if (res.code === 0) {
					if (res.data && res.data.value) {
						this.imgSrc = res.data.value
					}
				}
			});


			this.getListDetail();
			this.getPingLun();





			this.$Request.getT('/app/common/type/141').then(res => { //H5是否分享app页面
				if (res.code === 0) {
					if (res.data && res.data.value && res.data.value == '是') {
						this.$Request.getT('/app/common/type/25').then(ress => { //app下载地址
							if (ress.code === 0) {
								if (ress.data && ress.data.value) {
									this.urls = ress.data.value;
								}
							}
						});
					} else {
						this.urls = this.$queue.publicYuMing() + '/my/detail/listDetails?invitation=' + this
							.invitationCode + '&talkId=' + this.talkId
						console.log(this.urls)
					}
				}
			});



		},
		onShow() {
			this.invitationCode = this.$queue.getData("invitationCode");
			if (this.userId) {
				this.getRenZheng();
				this.getGuanzhulist() //获取关注列表

			}

		},
		/*
		 * uniapp微信小程序分享页面到微信朋友圈
		 */
		onShareTimeline(res) {
			return {
				path: '/my/detail/listDetails?talkId=' + this.talkId + '&currents=0&invitation=' + this
					.invitationCode, //这是为了传参   onload(data){let id=data.id;}
				title: this.item.content,
				imageUrl: this.item.img[0]
			}
		},
		onShareAppMessage(res) {
			return {
				path: '/my/detail/listDetails?talkId=' + this.talkId + '&currents=0&invitation=' + this
					.invitationCode, //这是为了传参   onload(data){let id=data.id;} 
				title: this.item.content,
				imageUrl: this.item.img[0]
			}

		},

		methods: {

			getImageInfo({
				imgSrc
			}) {
				// console.log(imgSrc,'99999999')
				return new Promise((resolve, errs) => {
					uni.getImageInfo({
						src: imgSrc,
						success: function(image) {
							resolve(image);
						},
						fail(err) {
							errs(err, '666666');
							// _this.$queue.showToast('海报生成失败');
							uni.hideLoading()
						}
					});
				});
			},

			hideModals() {
				this.modalNames = null;
				this.haibaoImgs = null
				this.haibaoShows = false
			},


			scrolltolowerss(e) {
				console.log(e, '8888888')
				this.pages += 1
				this.getGuanzhulist()
			},
			getGuanzhulist() {
				let data = {
					page: this.pages,
					limit: 10
				}
				this.$Request.getT("/app/userFollow/selectMyFollow", data).then(res => {
					if (res.code == 0) {
						if (this.page == 1) {
							this.guanzhu = res.data.list
						} else {
							this.guanzhu = [...this.guanzhu, ...res.data.list]
						}
					}
				});
			},
			dianzan(item, index, ind, inds) {
				let userId = uni.getStorageSync('userId')
				if (!userId) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}
				this.$Request.postJson("/app/gambit/saveGoodComment", {
					commentId: item.commentId,
					userId: userId
				}).then(res => {
					if (res.status == 0) {
						if (index == 1) {
							if (this.list[ind].goodUserCounts == 1) {
								this.list[ind].goodUserCounts = 0
								this.list[ind].goodCounts = this.list[ind].goodCounts - 1

							} else {
								this.list[ind].goodUserCounts = 1
								this.list[ind].goodCounts = this.list[ind].goodCounts + 1
							}
						} else if (index == 2) {
							if (this.list[ind].childer[inds].goodUserCounts == 1) {
								this.list[ind].childer[inds].goodUserCounts = 0
								this.list[ind].childer[inds].goodCounts = this.list[ind].childer[inds].goodCounts -
									1
							} else {
								this.list[ind].childer[inds].goodUserCounts = 1
								this.list[ind].childer[inds].goodCounts = this.list[ind].childer[inds].goodCounts +
									1
							}
						}

					}
				});
			},
			closepp() {
				this.plshow = false
			},
			//联系ta
			goChat() {
				if (uni.getStorageSync('token')) {
					let userId = uni.getStorageSync('userId')
					this.$Request.postJson("/app/chat/insertChatConversation", {
						focusedUserId: this.item.userId,
						userId: userId
					}).then(res => {
						if (res.code == 0) {
							this.chatConversationId = res.data.chatConversationId
							uni.navigateTo({
								url: '/pages/msg/chat?chatConversationId=' + res.data
									.chatConversationId +
									'&byUserId=' + this.item.userId + '&byNickName=' + this.item
									.nickName
							})
						}
					});
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},
			// 一键导航
			openMap() {
				let that = this
				uni.openLocation({
					latitude: that.item.latitude - 0, //要去的纬度-地址       
					longitude: that.item.longitude - 0, //要去的经度-地址
					name: that.item.address, //地址名称
					address: that.item.address, //详细地址名称
					success: function() {
						console.log('导航成功');
					},
					fail: function(error) {
						console.log(error)
					}
				});
			},
			showModal() {
				let that = this
				let userId = uni.getStorageSync('userId')
				if (!userId) {
					uni.navigateTo({
						url: '/pages/public/login'
					})
					return
				}

				// #ifdef APP
				//app分享 跳转小程序
				let userUrl = uni.getStorageSync('userUrl')
				let wxAppid = uni.getStorageSync('wxAppid')
				uni.share({
					provider: "weixin",
					scene: "WXSceneSession", //分享到聊天界面
					type: 5, //weixin  小程序
					imageUrl: that.imgSrc,
					title: that.order.content,
					miniProgram: {
						id: wxAppid, //微信小程序原始id
						// path: 'pages/haodian/index', //点击链接进入的页面
						path: 'my/detail/listDetails?invitation=' + that.invitationCode + '&talkId=' + that.talkId,
						type: 0, //微信小程序版本类型，可取值： 0-正式版； 1-测试版； 2-体验版。 默认值为0。
						webUrl: userUrl //兼容低版本的网页链接
					},
					success: function(res) {
						console.log("success:" + JSON.stringify(res));
					},
					fail: function(err) {
						console.log("fail:" + JSON.stringify(err));
					}
				});
				// #endif
				// #ifndef APP
				uni.downloadFile({
					// url: that.config("APIHOST1") +
					// 	'/app/invite/mpCreateQr?page=my/detail/listDetails&invitationCode=' + that.invitationCode +
					// 	',' + that.talkId,
					url: 'https://jianji.xianmaxiong.com/sqx_fast/app/invite/mpCreateQr?page=my/detail/listDetails&invitationCode=' +
						that.invitationCode +
						',' + that.talkId,
					success: (res2) => {
						console.log(res2.tempFilePath)
						that.erweimapath = res2.tempFilePath
					},
					fail: err => {
						// console.log(err)
						uni.hideLoading();
						uni.showToast({
							title: '海报制作失败，图片下载失败',
							icon: 'none'
						});
					},
					complete: com => {
						// console.log(com)
						uni.showToast({
							title: com,
							icon: 'none'
						});
					},
				});
				that.showShare = false
				if (!that.haibaoImg) {
					that.haibaoShow = true;
					that.$queue.showLoading('海报生成中...');
				} else {
					that.modalName = 'Image';
				}

				// #endif
			},
			qrR(path) {
				// #ifdef H5
				this.erweimapath = path;
				// #endif

			},
			posterSuccess(haibaoImg) {
				this.haibaoImg = haibaoImg;
				this.modalName = 'Image';
			},
			hideModal() {
				this.modalName = null;
				this.haibaoImg = null
				this.haibaoShow = false
			},
			goDetail() {
				uni.navigateTo({
					url: '/pages/index/gameDetail?activityId=' + this.item.activityId
				})
			},
			// 关注
			Follow(followUserId) {
				if (uni.getStorageSync('token')) {
					this.$Request.post("/app/userFollow/insert", {
						followUserId: followUserId
					}).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
							// setTimeout(function() {
							// 	that.selectFollow()
							// }, 500)
							this.getListDetail();
						}
					});


				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},
			goTousu(userId, index) {
				if (uni.getStorageSync('token')) {
					if (index == 2) { //评论投诉
						this.plshow = false
						uni.navigateTo({
							url: '/my/order/complain?byUserId=' + this.byUserId + '&platform=5&platformId=' + this
								.commentId
						});
					} else { //动态投诉
						uni.navigateTo({
							url: '/my/order/complain?byUserId=' + userId + '&platform=3&platformId=' + this.talkId
						});
					}
				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}
			},
			goNav(url) {
				if (uni.getStorageSync('token')) {
					uni.navigateTo({
						url
					})

				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}
			},
			getRenZheng() {
				this.$Request.get("/app/userCertification/queryInsert").then(res => {
					if (res.code == 0) {
						// 0审核中 1通过 2拒绝 
						if (res.data == null) {
							this.renzheng = 0 //未实名
						} else if (res.data.status == 0) {
							this.renzheng = 1 //审核中
						} else if (res.data.status == 1) {
							this.renzheng = 2 //已实名
						} else if (res.data.status == 2) {
							this.renzheng = 3 //已拒绝
						}
					}
				});
			},
			goFollowUser(userId) {
				console.error(userId)
				if (userId) {
					//去关注页面
					uni.navigateTo({
						url: '/package/pages/task/followUser?userId=' + userId
					});
				}


			},

			goNavs(e) {
				uni.navigateTo({
					url: e
				})
			},

			scroll: function(e) {
				console.log(e)
				this.old.scrollTop = e.detail.scrollTop
			},

			hide() {
				let userId = this.$queue.getData('userId');
				if (this.item.userId != userId) {
					this.show = true
				} else {
					this.$queue.showToast('自己不能打赏自己！');
				}
			},
			selectImage(url, index) {
				let that = this
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.WRITE_EXTERNAL_STORAGE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipImg = true
						plus.android.requestPermissions([
							'android.permission.WRITE_EXTERNAL_STORAGE'
						], (success) => {
							that.isShowTipImg = false
						}, (err) => {
							that.isShowTipImg = false
						})
						return
					} else {
						that.isShowTipImg = false
					}

				}
				// #endif
				uni.previewImage({
					current: index,
					urls: url,

				})
			},
			selectImages(url, index) {
				let that = this
				// #ifdef APP
				// 在弹出选择弹框之前先判断一下是否获取了相册权限
				const sysInfo = uni.getSystemInfoSync()
				if (sysInfo.osName == 'ios') { //ios

				} else { //安卓
					var Manifest = plus.android.importClass("android.Manifest");
					var MainActivity = plus.android.runtimeMainActivity();
					let flag = MainActivity.checkSelfPermission(Manifest.permission
						.WRITE_EXTERNAL_STORAGE)
					console.log(flag); // 查看是否拥有相机权限 -1/0
					if (flag == -1) { //没有授权
						that.isShowTipImg = true
						plus.android.requestPermissions([
							'android.permission.WRITE_EXTERNAL_STORAGE'
						], (success) => {
							that.isShowTipImg = false
						}, (err) => {
							that.isShowTipImg = false
						})
						return
					} else {
						that.isShowTipImg = false
					}

				}
				// #endif
				console.log(url)
				let image = []
				image.push(url)
				uni.previewImage({
					current: index,
					urls: image
				})
			},
			saveShare() {
				this.$Request.getT('/app/gambit/addShare?talkId=' + this.talkId).then(res => {
					if (res.status == 0) {
						this.getListDetail();
					}
				});
			},

			setChatSave() {
				if (uni.getStorageSync('token')) {
					let content = this.content.toString()
					// if(!this.contentImg){

					// }else{
					// 	let content=' '
					// }
					if (!this.contentImg) {
						if (content === '') {
							this.$queue.showToast('评论不能为空！');
							return;
						}

					}


					if (this.$queue.getChatSearchKeys(content)) {
						uni.showToast({
							title: "输入内容带有非法关键字请重新输入",
							mask: false,
							duration: 1500,
							icon: "none"
						});
						this.$Request.postT('/app/risk/insertRisk?riskType=3&content=' + content).then(res => {

						})
						return;
					}

					let contentImg = this.contentImg ? this.contentImg : ''
					let userId = this.$queue.getData('userId');
					let data = {
						talkId: this.talkId,
						userId: userId,
						content: content,
						userIdStr: this.contentUser.toString(),
						byUserId: this.byUserId,
						parentId: this.commentId,
						contentImg: contentImg
					}
					this.$Request.postJson('/app/gambit/saveComment', data).then(res => {
						if (res.status == 0) {
							let data = {
								nickName: this.$queue.getData('userName'),
								imageUrl: this.$queue.getData('avatar'),
								userId: this.$queue.getData('userId'),
								byNickName: '',
								goodCounts: 0,
								createTime: '刚刚',
								content: content,
								childer: [],
								goodUserCounts: 0,
								commentId: res.data ? res.data.commentId : '',
								contentImg: contentImg,
								userIdStr: this.contentUser
							}
							this.list.push(data)

							this.content = '';
							this.placeholder = ''
							this.byUserId = ''
							this.byUserIdName = ''
							this.parentId = ''
							this.pagepl = 0
							this.totalpl = 0
							this.commentId = ''
							this.contentImg = ''
							this.placeholder = '发布评论...'
							this.userTrue = false
							this.commentCount = this.commentCount + 1
							this.getListDetail();
						} else {
							this.$queue.showToast(res.msg);
						}
						this.contentUser = '';
					});

				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},
			saveLove(talkId) {
				if (uni.getStorageSync('token')) {
					let userId = this.$queue.getData('userId');
					let data = {
						talkId: talkId,
						userId: userId
					}
					this.$Request.postJson('/app/gambit/saveGoodTalk', data).then(res => {
						if (res.status == 0) {
							this.getListDetail();
						} else {
							this.$queue.showToast(res.msg);
						}
					});

				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},

			getPingLun() {
				this.loadingType = 'loading';
				uni.showLoading({
					title: '加载中...'
				});
				let userId = this.$queue.getData('userId');

				let url = '/app/gambit/selectCommentPage?page=' + this.page + '&size=' + this.size +
					'&talkId=' + this.talkId + '&byUserId=' + userId
				this.$Request.getT(url).then(res => {
					if (res.status === 0) {
						if (this.page === 0 || res.status) {
							this.list = [];
						}
						let time = ''
						if (res.data.content && res.data.content.length != 0) {

							res.data.content.forEach(d => {
								if (d.province) {
									var str = d.province
									var splitStr = str.split('省')
									var lastStr = splitStr[0]
									d.province = lastStr
								}

								d.createTime = this.getDateDiff(d.createTime);
								d.page = 0;
								if (d.createTime === time) {
									d.createTime = '';
								} else {
									d.createTimee = d.createTime;
								}
								this.list.push(d);
							});
						}
						if (res.data.content.length === this.size) {
							this.loadingType = 'nomore'
						} else {
							this.loadingType = 'loading'
						}
					}
					uni.hideLoading();
					this.loadingType = 'nomore'
				});
			},
			//回复评论
			subhuifu(index, indexs, ind) {
				let token = uni.getStorageSync('token')
				if (token) {
					this.huifuIndex = indexs
					this.huifuyiji = index
					if (indexs == 1) {
						this.placeholder = '@' + this.list[index].nickName
						this.commentId = this.list[index].commentId
						this.byUserId = ''
					} else if (indexs == 2) {
						this.placeholder = '@' + this.list[index].childer[ind].nickName
						this.commentId = this.list[index].commentId
						this.byUserId = this.list[index].childer[ind].userId
						this.byUserIdName = this.list[index].childer[ind].nickName
					} else if (indexs == 0) {
						this.placeholder = '发布评论...'
					}
					this.focus = false
					this.$nextTick(() => {
						this.focus = true
					})

				} else {
					uni.navigateTo({
						url: '/pages/public/login'
					})
				}

			},

			//评价长按出现投诉和复制
			opentit(index, dj, ind) {
				if (dj == 1) { //一级
					this.byUserId = this.list[index].userId
					this.copyContent = this.list[index].content
					this.commentId = this.list[index].commentId
				} else if (dj == 2) { //二级
					this.byUserId = this.list[index].childer[ind].userId
					this.commentId = this.list[index].childer[ind].commentId
					this.copyContent = this.list[index].childer[ind].content
				}
				this.plshow = true

			},
			//删除评论
			detepl() {
				let data = {
					commentId: this.commentId,
				}
				this.$Request.postT('/app/gambit/removeCommentById', data).then(res => {
					if (res.status == 0) {
						this.closepp()
						// this.huifuIndex = 1
						this.placeholder = '发布评论...'
						this.subhuifu('', 0)
						this.commentId = ''
						this.byUserId = ''
						this.getListDetail()
						this.page = 0
						this.getPingLun();
					} else {
						this.$queue.showToast(res.msg);
					}
				});
			},
			//复制内容
			copyClick() {
				let that = this;
				uni.setClipboardData({
					data: that.copyContent,
					success: function(res) {
						uni.getClipboardData({
							success: function(res) {
								uni.showToast({
									title: "复制成功",
									icon: 'none',
								});
								that.plshow = false
							},
						});
					},
				});
			},
			getListDetail() {
				uni.showLoading({
					title: '加载中...'
				});
				let userId = this.$queue.getData('userId') ? this.$queue.getData('userId') : ''
				let lat = uni.getStorageSync('lat')
				let lng = uni.getStorageSync('lng')
				this.$Request.getT('/app/gambit/selectTalkByTalkId?talkId=' + this.talkId + '&byUserId=' + userId +
						'&longitude=' + lng + '&latitude=' + lat)
					.then(
						res => {
							if (res.status == 0) {
								uni.hideLoading();

								this.commentCount = res.data.commentCount
								if (res.data.img) {
									res.data.img = res.data.img.split(',');
								}
								// if (res.data.videoUrl) {
								// 	res.data.videoUrl = res.data.videoUrl.split(',');
								// }
								let time = ''
								res.data.createTime = this.getDateDiff(res.data.createTime);
								if (res.data.createTime === time) {
									res.data.createTime = '';
								} else {
									res.data.createTime = res.data.createTime;
								}
								if (res.data.distance) {
									if (res.data.distance >= 1000) {
										res.data.distance = Number(res.data.distance / 1000).toFixed(2) + 'km'
									} else {
										res.data.distance = Number(res.data.distance).toFixed(2) + 'm'
									}
								} else {
									res.data.distance = '0'
								}
								// 处理点赞大于1万
								if (res.data.goodTalkCount) {
									if (res.data.goodTalkCount >= 10000) {
										res.data.goodTalkCount = Number(res.data.goodTalkCount / 10000).toFixed(0) + 'w'
									} else {
										res.data.goodTalkCount = Number(res.data.goodTalkCount).toFixed(0)
									}
								} else {
									res.data.goodTalkCount = '0'
								}

								this.item = res.data;
								this.order = this.item



							} else {
								uni.navigateBack()
							}
						});
			},
			topScrollTap: function() {
				uni.pageScrollTo({
					scrollTop: 0,
					duration: 300
				});
			},
			// 传进数组和指定个数，进行拆分
			chunk: function(array, size) {
				//获取数组的长度，如果你传入的不是数组，那么获取到的就是undefined
				const length = array.length
				//判断不是数组，或者size没有设置，size小于1，就返回空数组
				if (!length || !size || size < 1) {
					return []
				}
				//核心部分
				let index = 0 //用来表示切割元素的范围start
				let resIndex = 0 //用来递增表示输出数组的下标

				//根据length和size算出输出数组的长度，并且创建它。
				let result = new Array(Math.ceil(length / size))
				//进行循环
				while (index < length) {
					//循环过程中设置result[0]和result[1]的值。该值根据array.slice切割得到。
					result[resIndex++] = array.slice(index, (index += size))
				}
				//输出新数组
				return result
			},
			// 跳转用户主页
			goGuanZhuDetail(userId) {
				if (userId) {
					uni.navigateTo({
						url: '/my/gird/zhuye?userId=' + userId
					});
				}
			},
			clearImage() {
				let that = this
				that.contentImg = ''
			},
			//选择想要@的用户
			changeuser(item) {

				if (!this.contentUser) {

					let content = " @" + item.userName + ' '
					if (this.content.indexOf('@') !== -1) {
						content = item.userName + ''
					}

					let contentUser = item.userId
					if (this.content.indexOf(item.userName) !== -1) {
						this.content = this.content
					} else {
						this.content = this.content + content
					}

					this.contentUser = contentUser
					console.log(this.contentUser, '8888888')
				} else {
					uni.showToast({
						title: "只能@一位好友",
						icon: 'none',
					});
				}
				// this.focus = false
				// this.$nextTick(() => {
				// 	this.focus = true
				// })
				this.focus = true
				// if (this.content == '@'||this.content == '@,') {
				// if (this.content.indexOf('@') !== -1) {

				// 	// this.content = ''

				// } else {
				// 	// this.content = [this.content, content]
				// 	// this.contentUser = [this.contentUser, contentUser]
				// }

			},
			input(e) {
				console.log(e.detail.value)
				let value = e.detail.value
				if (value.indexOf('@') !== -1) {
					this.userTrue = true
					// if (!this.contentUser) {
					// 	this.userTrue = true

					// } else {
					// 	this.contentUser = ''
					// }

				} else {
					this.contentUser = ''
					this.userTrue = false
				}

				console.log(this.contentUser, '666666')
			},
			//@用户
			changeTA() {
				this.userTrue = true
				// this.focus = false
				this.$nextTick(() => {
					this.focus = true
				})
				if (!this.content) {
					this.content = ' @'
				} else {
					this.content = this.content + ' '
				}

			},
			//评论上传图片
			uploudRes() {
				let that = this
				uni.chooseImage({
					count: 1,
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
										that.contentImg = url.data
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
			getDateDiff(data) {
				// 传进来的data必须是日期格式，不能是时间戳
				//var str = data;
				//将字符串转换成时间格式
				var timePublish = new Date(data);
				var timeNow = new Date();
				var minute = 1000 * 60;
				var hour = minute * 60;
				var day = hour * 24;
				var month = day * 30;
				var result = "2";

				var diffValue = timeNow - timePublish;
				var diffMonth = diffValue / month;
				var diffWeek = diffValue / (7 * day);
				var diffDay = diffValue / day;
				var diffHour = diffValue / hour;
				var diffMinute = diffValue / minute;


				if (diffMonth > 3) {
					result = timePublish.getFullYear() + "-";
					result += timePublish.getMonth() + "-";
					result += timePublish.getDate();
				} else if (diffMonth > 1) { //月
					result = data.substring(0, 16);
				} else if (diffWeek > 1) { //周
					result = data.substring(0, 16);
				} else if (diffDay > 1) { //天
					result = data.substring(0, 16);
				} else if (diffHour > 72) { //小时
					// result = parseInt(diffHour) + "小时前";
					result = timePublish.getFullYear() + "-";
					result += timePublish.getMonth() + "-";
					result += timePublish.getDate();
				} else if (diffHour > 1) { //小时
					result = parseInt(diffHour) + "小时前";
				} else if (diffMinute > 1) { //分钟
					result = parseInt(diffMinute) + "分钟前";
				} else {
					result = "刚刚";
				}
				// console.log(result, '=======')
				return result;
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
		},
		onPageScroll: function(e) {
			this.scrollTop = e.scrollTop > 200;
		},
		onReachBottom: function() {
			this.page = this.page + 1;
			this.getPingLun();
		},
		onPullDownRefresh: function() {
			this.page = 0;
			this.getPingLun();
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
		line-height: 30rpx;
		overflow: hidden;
		color: #FFFFFF;
		/* background-color: #fff; */
		background-color: rgba(255, 255, 255, 0) !important;
		font-size: 28rpx;
		width: 100%;
		height: 100%;
		color: #21FD91;
	}

	.btngz {
		border-radius: 55rpx;
		border: 1px solid #1DA25F;
		font-family: Microsoft YaHei;
		font-weight: 400;
		color: #1DA25F;
		padding: 4rpx 20rpx;
		font-size: 24rpx;
	}

	.btnxgz {
		width: 140rpx;
		height: 50rpx;
		background: #FF769D;
		border-radius: 25rpx;
		font-size: 24rpx;
		 
		font-weight: 500;
		color: #FFFFFF;
		display: flex;
		justify-content: center;
		align-items: center;
		font-size: 24rpx;
	}

	.head {
		width: 100%;
		padding-bottom: 120px;
	}

	.head_box {
		width: 100%;
		background: #FFFFFF;
		padding-top: 20rpx;

	}

	.head_left {
		width: 90%;
		margin: 0 auto;
		display: flex;
		justify-content: space-between;
	}

	.head_img image {
		width: 90rpx;
		height: 90rpx;
		border-radius: 100rpx;
	}

	.head_name {
		margin-top: 10rpx;
		font-size: 28rpx;
		color: #000000;
		font-weight: bold;
	}

	.head_data {
		color: #999999;
		font-size: 24rpx;
	}

	.head_conten {
		width: 90%;
		margin: 0 auto;
		letter-spacing: 2rpx;
		font-size: 28rpx;
		margin-top: 20rpx;
		color: #333333;
	}

	.head_image {
		width: 95%;
		margin: 0 auto;
		margin-top: 20rpx;
	}

	.img1 {
		width: 420rpx;
		height: 320rpx;
		border-radius: 15rpx;
	}

	.img2 {
		width: 220rpx;
		height: 202rpx;
		margin-top: 15rpx;
		margin-right: 5rpx;
		border-radius: 15rpx;
		margin-left: 15rpx;
	}

	/* 分享 评论 点赞 */
	.user_mk {
		width: 90%;
		margin: 0 auto;
		display: flex;
		margin-top: 20rpx;
	}

	.mk1 {
		flex: 1;
		height: 80rpx;
		display: flex;
		justify-content: left;
		align-items: center;
	}

	.mk_liulan {
		font-size: 24rpx;
		 
		font-weight: 500;
		color: #999999;
	}

	.mk2 {
		flex: 1;
		// display: flex;
		// justify-content: center;
		// align-items: center;
		text-align: center;
	}

	.mk3 {
		flex: 1;
		// display: flex;
		// justify-content: center;
		// align-items: center;
		text-align: center;
	}

	.mk4 {
		flex: 1;
		// display: flex;
		// justify-content: flex-end;
		// align-items: center;
		text-align: center;
	}

	.mk_image {
		width: 40rpx;
		height: 40rpx;
		margin: 0 auto;
	}

	.mk_image image {
		width: 40rpx;
		height: 40rpx;
	}

	.mk_num {
		color: #000;
		// margin-left: 4rpx;
		font-size: 24rpx;
		margin-top: 4rpx;
	}

	/* 用户评论 */
	.user_pl {
		width: 100%;
		margin-top: 20rpx;
		padding-bottom: 30rpx;
		background: #FFFFFF;
	}

	.pl_names {
		font-size: 20rpx;
		font-family: PingFang SC Bold, PingFang SC Bold-Bold;
		// font-weight: 600;
		color: #A8A8A8;
		display: flex;
		align-items: center;

	}

	.pl_name {
		font-size: 28rpx;
		font-family: PingFang SC Bold, PingFang SC Bold-Bold;
		// font-weight: 600;
		color: #333333;

	}

	.pl_content {
		font-size: 30rpx;
		font-family: PingFang SC Bold, PingFang SC Bold-Bold;
		// font-weight: 600;
		color: #333333;
		// margin-top: 8rpx;
		// display: inline-flex;
		// align-items: center;
	}

	.zhiding {
		background: #F5F5F5;
		color: #999999;
		font-size: 18rpx;
		padding: 2rpx 10rpx;
		border-radius: 8rpx;
		margin-left: 10rpx;
	}

	button::after {
		border: none;
	}

	.pl {
		width: 90%;
		margin: 0 auto;
		position: relative;
		margin-bottom: 30rpx;

		image {
			width: 70rpx;
			height: 70rpx;
			border-radius: 50%;
		}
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

	.input-box {
		position: fixed;
		bottom: 0;
		left: 0;
		min-height: 100rpx;
		width: 100%;

		z-index: 999;
		background-color: #FFFFFF;
		padding: 5rpx 5rpx 25rpx;
	}

	.save {
		width: 130rpx;
		text-align: center;
		border-radius: 10rpx;
		height: 70rpx;
		color: #FFFFFF;
		background: #1EB05F;
		margin: 5rpx 10rpx 0;
		line-height: 70rpx;
	}

	.gengduo image {
		width: 16rpx;
		height: 10rpx;
	}



	.popupbtn {
		background: #FFFFFF;
		color: #333333;
		border-radius: 20upx;
		padding: 25upx 30upx;
		margin-bottom: 20rpx;
		display: flex;
		align-items: center;

		image {
			margin-right: 10rpx;
		}
	}

	// 底部聊天框
	.scroll-view_H {
		white-space: nowrap;
		width: 100%;
	}

	.scroll-view-item_H {
		display: inline-block;
		width: 15%;
		text-align: center;

		.tt {
			margin: 0 auto;
			font-size: 26rpx;
			color: #333333;
			width: 100rpx;
			overflow: hidden;
			text-overflow: ellipsis;
			white-space: nowrap;


		}

	}

	.cavsy {
		position: fixed;
		top: -10000;
		left: -10000;
	}
</style>