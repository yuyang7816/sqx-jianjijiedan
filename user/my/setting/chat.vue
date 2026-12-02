<template>
	<view>
		<!-- #ifdef H5 -->
		<view class="margin-sm radius padding"
			style="background: #fff;position: fixed;top: 90rpx;left: 0; right: 0;z-index: 9;">
			<!-- #endif -->
			<!-- #ifndef H5 -->
			<view class="margin-sm radius padding"
				style="background: #fff;position: fixed;top: 0rpx;left: 0; right: 0;z-index: 9;">
				<!-- #endif -->
				<view class="flex align-center">
					<image src="../../static/images/msg/alert.png" style="width: 88upx;height: 88upx;"></image>
					<view class="text-sm margin-left-sm" style="color: #333;width: 84%;">
						{{liaotian}}
					</view>
				</view>
			</view>

			<view style="width: 100%;padding-bottom: 140rpx;padding-top:230upx;">
				<view style="display: flex;flex-direction: column;" v-for="(item,index) in ListItem" :key='index'>
					<view style="margin-top: 15rpx;width: 100%;text-align: center;font-size: 26rpx;color: #999999;">
						{{item.createTime}}
					</view>
					<view v-if="item.sendType === 2" style="width: 83%;margin-right: 15%;">
						<view class="chat-listitem" style="float: left;margin-left: 10rpx;">
							<view>
								<image src="../../static/logo.png" class="chat-listitem-image"></image>
							</view>
							<view v-if="item.content && item.type === 1" class="chat-listitem-text1"
								style="margin-left: 20rpx;">{{item.content}}</view>
							<image @tap="viewImg(item.content)" v-if="item.content && item.type === 2" :src="item.content"
								style="height: 200rpx;width: 200rpx;margin-left: 20rpx;"></image>
						</view>
					</view>
			
					<view v-if="item.sendType === 1" style="width: 83%;margin-left: 15%;">
						<view class="chat-listitem" style="float: right;">
							<view v-if="item.content && item.type === 1" @longpress="copy(item.content)"
								class="chat-listitem-text" style="margin-right: 20rpx;">{{item.content}}</view>
							<view v-if="item.content && item.type === 4" @click="goShop(item.content[3])"
								style="width: 400rpx;background: #FFFFFF;height: max-content;margin-right: 20rpx;margin-top: 10rpx;border-radius: 20rpx;">
								<image :src="item.content[0]" class="chat-listitem-image-type4"
									style="width: 400rpx;height: 350rpx;"></image>
								<view style="padding: 10rpx;padding-bottom: 20rpx;">
									<view style="color: #ed5732;font-size: 34rpx;"><text style="font-size: 22rpx;">￥ </text>
										{{item.content[2]}}
									</view>
									<view
										style="overflow: hidden;text-overflow: ellipsis;display: -webkit-box;-webkit-line-clamp: 2;-webkit-box-orient: vertical;width: 100%;height:  75upx;">
										{{item.content[1]}}
									</view>
								</view>
							</view>
							<view v-if="item.content && item.type === 3"
								style="width: 500rpx;background: #FFFFFF;height: max-content;margin-right: 20rpx;margin-top: 10rpx;border-radius: 20rpx;padding: 15rpx 10rpx;">
								<view style="color: #000000;font-weight: 600;margin-left: 10rpx;">你正在咨询的订单</view>
								<view style="display: flex;">
									<image :src="item.content[0]" class="chat-listitem-image-type4"
										style="margin-left: 7rpx;margin-top: 20rpx;width: 110rpx;height: 110rpx;"></image>
									<view
										style="margin-top: 15rpx;padding: 10rpx 0rpx 5rpx 10rpx;width: 75%;background: #f5f5f5;margin-left: 10rpx;">
										<view
											style="font-size: 28rpx;overflow: hidden;text-overflow: ellipsis;display: -webkit-box;-webkit-line-clamp: 2;-webkit-box-orient: vertical;height:  75upx;width: 100%;">
											{{item.content[1]}}
										</view>
										<view style="color: #ed5732;font-size: 28rpx;"><text style="font-size: 22rpx;">￥
											</text>{{item.content[5]}}
										</view>
									</view>
								</view>
								<view style="color: #999999;margin-top: 10rpx;margin-left: 12rpx;">
									<view>订单编号：{{item.content[3]}}</view>
									<view style="margin-top: 10rpx;">创建时间：{{item.content[4]}}</view>
								</view>
								<view
									style="float: right;margin-right: 10rpx;margin-top: 15rpx;background: #F9221D;color: #FFFFFF;border-radius: 50rpx;width: 150rpx;height: 50rpx;font-size: 24rpx;text-align: center;line-height: 50rpx;"
									@click="goDingdanDetail(item.content[2])">查看</view>
							</view>
							
							<view class="chat-listitem-text2 " style="margin-right: 20rpx;"
								v-if="item.content && item.type == 6" @click="goOrder(item)">
								<view>我要咨询这个订单</view>
								<view class="flex margin-top-sm">
									<image
										:src="item.content.homepageImg?item.content.homepageImg: '../../static/logo.png'"
										style="width: 150rpx;height: 150rpx;border-radius: 10rpx;" mode="aspectFill">
									</image>
									<view class="flex-sub margin-left-sm text-white  ">
										<view class=" text-30"
											style="display: inline-block;width: 260rpx;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
											{{item.content.myLevel}}
										</view>
							
										<view class="flex radius" style="line-height: 34upx;">
											<view
												style="width: 100%;position: relative;line-height: 40rpx;color: #999999;">
												<text class="margin-right-xs"
													v-for="(item,index) in item.content.gameName"
													:key="index">{{item}}</text>
											</view>
										</view>
										<view style="color:#FF1200;font-size: 31rpx;">
											￥{{item.content.payMoney}}</text>
										</view>
									</view>
								</view>
							</view>
							
							<image @tap="viewImg(item.content)" v-if="item.content && item.type === 2" :src="item.content"
								style="height: 200rpx;width: 200rpx;margin-right: 20rpx;"></image>
							<view>
								<image v-if="item.chat.userHead" :src="item.chat.userHead" class="chat-listitem-image">
								</image>
								<image v-else src="../../static/logo.png" class="chat-listitem-image"></image>
							</view>
						</view>
					</view>
					<!-- <view v-if="item.sendType === 4" style="width: 83%;margin-left: 15%;">
						<view class="chat-listitem" style="float: right;">
							<view style="height: max-content;">
								<image :src="type4[0]" mode=""></image>
							</view>
							<image @tap="viewImg(item.content)" v-if="item.content && item.type === 2" :src="item.content" style="height: 200rpx;width: 170rpx;margin-right: 20rpx;"></image>
							<view>
								<image :src="item.chat.userHead" class="chat-listitem-image"></image>
							</view>
						</view>
					</view> -->
				</view>
			</view>
			<!-- 底部聊天输入框 -->
			<!-- <view class="input-box">
			<view style="display: flex;margin-top: 15rpx;width: 100%;">
				<image src="https://renwu.xiansqx.com/img/20210817/024ca47bc591460daf76762a8e98283f.png" @click="chooseImage(['album'])" style="width: 60rpx;height: 60rpx;margin-top: 8rpx;"></image>
				<input confirm-type="send" @confirm='setChatSave(1)' type="text" v-model="content"
					style="width: 68%;height: 70rpx;background: #FFFFFF;margin: 4rpx 10rpx 0;border-radius: 10rpx;padding-left: 10rpx;" />
				<view class="save" @tap='setChatSave(1)'>发送</view>
			</view>
		</view> -->


			<!-- 抽屉栏 -->
			<view class="popup-layer" :class="popupLayerClass" @touchmove.stop.prevent="discard">
				<!-- 表情 -->
				<!-- <swiper class="emoji-swiper" indicator-active-color="#cccccc" :class="{hidden:hideEmoji}"
					indicator-dots="true" duration="150">
					<swiper-item v-for="(page1,pid) in emojiList" :key="pid">
						<view v-for="(em,eid) in page1" :key="eid" @tap="setChatSave(4,em.url)">
							<image mode="widthFix" :src="'https://xxpw.xianmxkj.com/emoji/'+em.url"></image>
						</view>
					</swiper-item>
				</swiper> -->
				<!-- 更多功能 相册-拍照-红包 -->
				<view class="more-layer" :class="{hidden:hideMore}">
					<view class="list">
						<!-- 上传图片 -->
						<view>
							<view class="box" @click="chooseImage(['album'])">
								<view class="icon tupian2" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">上传图片</view>
						</view>
						<!-- 常用语 -->
					<!-- 	<view>
							<view class="box" @tap="showChangYongSelect">
								<view class="icon jianpan" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">常用语句</view>
						</view> -->
						<!-- 添加常用语或自动回复内容 -->
						<!-- <view>
							<view class="box" @tap="goAdd">
								<view class="icon add" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">添加语句</view>
						</view> -->
						<view>
							<view class="box" @tap="goHistory">
								<view class="icon chehui" style="color: #000000;"></view>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">聊天记录</view>
						</view>
						<!-- <view>
							<view class="box" @tap="goMap">
								<u-icon name="map-fill" color="#000000" size="72"></u-icon>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">发送位置</view>
						</view> -->
						<view>
							<view class="box" @tap="openOrder">
								<u-icon name="bag-fill" color="#000000" size="72"></u-icon>
							</view>
							<view style="width: 100%;text-align: center;color: #000000;">发送订单</view>
						</view>
					</view>
				</view>
			</view>
			<!-- 底部输入栏 -->
			<view class="input-box" :class="popupLayerClass" @touchmove.stop.prevent="discard">

				<view class="more" @tap="showMore">
					<view class="icon add"></view>
				</view>

				<view class="textbox">
					<view class="text-mode" :class="isVoice?'hidden':''">
						<view class="box">
							<input style="color: #000000;" cursor-spacing="15" auto-height="true" @confirm='setChatSave(1)'
								v-model="content"/>
						</view>
					</view>
				</view>
				<view class="send" :class="isVoice?'hidden':''" @tap='setChatSave(1)'>
					<view class="btn">发送</view>
				</view>
			</view>
			<!-- 录音UI效果 -->
			<!-- <view class="record" :class="recording?'':'hidden'">
				<view class="ing" :class="willStop?'hidden':''">
					<view class="icon luyin2"></view>
				</view>
				<view class="cancel" :class="willStop?'':'hidden'">
					<view class="icon chehui"></view>
				</view>
				<view class="tis" :class="willStop?'change':''">{{recordTis}}</view>
			</view> -->

			<!-- <u-select v-model="showChangYong" title="常用词语" mode="single-column" :list="changYongList"
				@confirm="selConfirm">
			</u-select> -->

			<u-popup v-model="show" mode="bottom" border-radius="14" height="400px">
				<view style="background: #f5f5f5;">
					<view class="flex padding-tb justify-center" style="position: relative;">
						<view class="text-black text-center text-lg text-bold ">发送订单</view>
						<view style="position: absolute;right: 30upx;top: 20upx;" @click="closeOrder">
							<u-icon name="close-circle" color="#333333" size="58"></u-icon>
						</view>
					</view>
					<view class="flex justify-between  bg padding-sm radius margin" v-for="(item,index) in list"
						:key='index'>
						<image :src="item.homepageImg?item.homepageImg: '../../static/logo.png'"
							style="width: 150rpx;height: 150rpx;border-radius: 10rpx;" mode="aspectFill"></image>
						<view class="flex-sub margin-left-sm text-white  ">
							<view class="flex align-center justify-between">
								<view class=" text-30"
									style="display: inline-block;width: 260rpx;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
									{{item.myLevel}}
								</view>
								<view style="color:#FF1200;font-size: 31rpx;">
									￥{{item.payMoney}}</text>
								</view>
							</view>
							<view class="flex radius" style="line-height: 34upx;">
								<view style="width: 100%;position: relative;line-height: 40rpx;color: #999999;">
									<text class="margin-right-xs" v-for="(item,index) in item.gameName"
										:key="index">{{item}}</text>
								</view>
							</view>
							<view class="flex justify-end" style="width: 100%;" @click="saveOrder(item)">
								<view
									style="background: #02C87D;color: #ffffff;padding: 12rpx 35rpx;border-radius: 45rpx;">
									发送
								</view>
							</view>
						</view>
					</view>
				</view>
			</u-popup>

		</view>
	</view>
</template>

<script>
	import configdata from '../../common/config.js';
	export default {
		data() {
			return {
				connected: false,
				connecting: false,
				msg: false,
				type4: [],
				listRight: {
					chat: {
						userHead: ""
					},
					content: "",
					sendType: 1,
					type: 1
				},
				content: '',
				chatId: '',
				type: 1,
				ListItem: [],
				ShopState: false,
				ShopordersId: '',
				Shopimage: '',
				Shopmoney: '',
				ShopTitle: '',
				orderState: false,
				ordersId: '',
				orderimage: '',
				orderNum: '',
				ordermoney: '',
				orderTitle: '',
				orderCreateTime: '',
				className: '',
				Shopsales: '',
				hand: 1,
				index: 0,
				page: 0,
				size: 1000,
				countDown: '',
				
				liaotian: '',
				tousu:'',
				// 抽屉参数
				popupLayerClass: '',
				// more参数
				hideMore: true,
				isVoice: false,
				
				//服务列表
				show: false,
				list: [],
				page: 1,
				limit: 10,
				userId:''
			};
		},
		computed: {
			showMsg() {
				if (this.connected) {
					if (this.msg) {
						return '收到消息：' + this.msg
					} else {
						return '等待接收消息'
					}
				} else {
					return '尚未连接'
				}
			}
		},
		onUnload() {
			uni.closeSocket()
			uni.hideLoading()
		},
		onLoad(d) {
			
			if (d.className) {
				this.className = d.className;
				if (d.className === 'shop') {
					this.ShopState = true;
					this.ShopordersId = d.ordersId;
					this.Shopimage = d.image;
					this.Shopmoney = d.money;
					this.Shopsales = d.sales;
					this.ShopTitle = d.title;
				} else if (d.className === 'order') {
					this.orderState = true;
					this.ordersId = d.id;
					this.orderimage = d.image;
					this.ordermoney = d.money;
					this.orderTitle = d.title;
					this.orderNum = d.orderNum;
					this.orderCreateTime = d.createTime;
				}
			}
			// 聊天配置 300
			this.$Request.getT('/app/common/type/300').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.liaotian = res.data.value
					}
				}
			});
			this.$Request.getT('/app/common/type/603').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.tousu = res.data.value
					}
				}
			});
			this.getChatSave();
			this.connect();
		},
		onShow() {
			this.userId= this.$queue.getData('userId');
			if (this.userId) {
				this.getorderList()
			}
			if (this.connected || this.connecting) {
	
			} else {
				this.connect();
			}
		},
		onHide() {
			uni.closeSocket()
		},
		methods: {
			// 服务投诉
			goTousu(userId) {
				uni.navigateTo({
					url: '/my/order/complain?byUserId=' + this.byUserId + '&platform=4&platformId='
				});
			},
			//打开服务弹框
			openOrder() {
				if (this.list.length == 0) {
					uni.showToast({
						title: '暂无订单',
						icon: 'none'
					})
					this.showMore();
				} else {
					this.showMore();
					this.show = true
				}
			
			},
			closeOrder() {
				this.show = false
			},
			saveOrder(item) {
				this.setChatSave(6, JSON.stringify(item)) //发送订单
				this.show = false
			},
			goOrder(e) {
				uni.navigateTo({
					url: '/my/order/pay?id=' + e.content.ordersId + '&isTrue=1'
				})
			},
			goOrderDet(e) {
				uni.navigateTo({
					url: '/pages/index/game/order?id=' + e.content.id
				})
			},
			getorderList() {
				let userId = this.$queue.getData('userId');
				let data = {
					// orderTakingUserId: this.byUserId,
					page: this.page,
					limit: this.limit
				}
				this.$Request.get('/app/orders/selectMyOrder', data).then(res => {
					if (res.code == 0 && res.data) {
						for (var i = 0; i < res.data.list.length; i++) {
							if (res.data.list[i].gameName) {
								res.data.list[i].gameName = res.data.list[i].gameName.split(",");
							}
							if (res.data.list[i].distance) {
								let distance = parseFloat(res.data.list[i].distance)
								if (distance >= 1000) {
									res.data.list[i].distance = (distance / 1000).toFixed(2) + 'km'
								} else if (distance < 1000) {
									res.data.list[i].distance = distance.toFixed(2) + 'm'
								}
			
							}
						}
						if (this.page == 1) {
							this.list = res.data.list
						} else {
							this.list = [...this.list, ...res.data.list]
						}
					}
				});
			},
			//聊天记录
			goHistory() {
				this.showMore();
				uni.navigateTo({
					url: '/my/setting/chathistory?chatId=' + this.chatId
				});
			},
			// 打开抽屉
			openDrawer() {
				this.popupLayerClass = 'showLayer';
			},
			// 隐藏抽屉
			hideDrawer() {
				this.popupLayerClass = '';
				setTimeout(() => {
					this.hideMore = true;
					this.hideEmoji = true;
				}, 150);
			},
			//更多功能(点击+弹出)
			showMore() {
				this.isVoice = false;
				this.hideEmoji = true;
				if (this.hideMore) {
					this.hideMore = false;
					this.openDrawer();
				} else {
					this.hideDrawer();
				}
			},
			copy(content) {
				uni.showModal({
					title: '温馨提示',
					content: '确认要复制此文字吗？',
					showCancel: true,
					cancelText: '取消',
					confirmText: '确认',
					success: res => {
						if (res.confirm) {
							uni.setClipboardData({
								data: content,
								success: r => {
									this.$queue.showToast('复制成功');
								}
							});
						}
					}
				});
			},
			h5Copy(content) {
				if (!document.queryCommandSupported('copy')) {
					// 不支持
					return false
				}
				let textarea = document.createElement("textarea")
				textarea.value = content
				textarea.readOnly = "readOnly"
				document.body.appendChild(textarea)
				textarea.select() // 选择对象
				textarea.setSelectionRange(0, content.length) //核心
				let result = document.execCommand("copy") // 执行浏览器复制命令
				textarea.remove()
				return result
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
					result = data.substring(0, 10);
				} else if (diffWeek > 1) { //周
					result = data.substring(0, 10);
				} else if (diffDay > 1) { //天
					result = data.substring(0, 10);
				} else if (diffHour > 1) { //小时
					result = parseInt(diffHour) + "小时前";
				} else if (diffMinute > 1) { //分钟
					result = parseInt(diffMinute) + "分钟前";
				} else {
					result = "刚刚";
				}
				return result;
			},
			goDingdanDetail(id) {
				uni.navigateTo({
					url: '../member/orderdetail?id=' + id
				});
			},
			goShop(ordersId) {
				uni.navigateTo({
					url: './commoditydetail?ordersId=' + ordersId
				});
			},
			ShopClose() {
				this.ShopState = false;
			},
			orderClose() {
				this.orderState = false;
			},
			goDingdan() {
				this.orderState = false;
				this.setChatSave(3);
			},
			goMaijia() {
				this.ShopState = false;
				this.setChatSave(4);
			},
			connect() {
				let userId = this.$queue.getData('userId');
				if (this.connected || this.connecting) {
					uni.showModal({
						content: '正在连接或者已经连接，请勿重复连接',
						showCancel: false
					})
					return false
				}
				let token = uni.getStorageSync('token')
				this.connecting = true
				uni.showLoading({
					title: '连接中...'
				})
				uni.connectSocket({
					// url: 'wss://game.shengqianxiong.com.cn/wss/websocket/' + userId,
					// url: 'ws://192.168.1.17:8180/sqx_fast/websocket/' + userId,
					url: this.config("WSHOST") + userId,
					data() {
						return {
							msg: 'Hello'
						}
					},
					header: {
						'content-type': 'application/json',
						'token': token
					},
					method: 'GET',
					success(res) {
						// 这里是接口调用成功的回调，不是连接成功的回调，请注意
					},
					fail(err) {
						// 这里是接口调用失败的回调，不是连接失败的回调，请注意
					}
				})
				uni.onSocketOpen((res) => {
					this.connecting = false
					this.connected = true
					uni.hideLoading()
					// uni.showToast({
					// 	icon: 'none',
					// 	title: '连接成功'
					// })
					console.log('onOpen', res);
				})
				uni.onSocketError((err) => {
					this.connecting = false
					this.connected = false
					uni.hideLoading()
					uni.showModal({
						content: '网络较差，请稍后再试',
						showCancel: false
					})
					console.log('onError', err);
				})
				uni.onSocketMessage((res) => {
					// let that = this;
					// let datas = JSON.parse(res.data)
					// let data = {
					// 	chat: {
					// 		userHead: '../../static/logo.png'
					// 	},
					// 	content: datas.content,
					// 	type: datas.type,
					// 	sendType: datas.sendType
					// }
					// that.ListItem.push(data);
					setTimeout(() => {
						this.getTimeOrListItem1();
					}, 500)
					console.log('onMessage', res)
				})
				uni.onSocketClose((res) => {
					this.connected = false
					this.startRecive = false
					this.msg = false
					console.log('onClose', res)
				})
			},
			close() {
				uni.closeSocket()
			},
			getTimeOrListItem1() {
				this.$Request.getT('/app/chats/list?chatId=' + this.chatId).then(
					res => {
						this.ListItem = [];
						if (res.data) {
							var time = '';
							res.data.forEach(d => {
								d.createTime = this.getDateDiff(d.createTime);
								if (d.createTime === time) {
									d.createTime = '';
								} else {
									time = d.createTime;
								}
								if (!d.chat.userHead) {
									// d.chat.userHead = '../../static/logo.png';
									let avatar = this.$queue.getData('avatar');
									d.chat.userHead = avatar
								}
								if (d.type === 4) {
									let data = d.content.split(',');
									d.content = data;
								}
								if (d.type === 3) {
									let data = d.content.split(',');
									d.content = data;
								}
								if (d.type === 6) {
									// console.log(d.content)
									// return
									var jsonData = JSON.parse(d.content);
									d.content = jsonData;
									
									// var jsonData = JSON.parse();
									// d.content = d.content
								}
								
								this.ListItem.push(d);
							});
							setTimeout(() => {
								uni.pageScrollTo({
									scrollTop: 99999,
									duration: 0
								});
							}, 50);
						}
						uni.hideLoading();
					});
			},
			getChatSave() {
				let userId = this.$queue.getData('userId');
				let phone = this.$queue.getData('phone');
				let userName = this.$queue.getData('userName');
				if (!phone) {
					phone = this.$queue.getData('userName');
				}
				let avatar = this.$queue.getData('avatar');
				let data = {
					userId: userId,
					userHead: avatar,
					userName: userName,
					storeId: '0',
					storeHead: '码兄家政',
					storeName: '',
					userType:1
				}
				this.$Request.postJson('/app/chats/save', data).then(res => {
					if (res.status === 0) {
						this.chatId = res.data.chatId;
						uni.showLoading({
							title: '加载中...'
						});
						this.getTimeOrListItem1();
					}
				});
			},
			setChatSave(type,url) {
				//type:1文字 2图片
				if (type === 1 && this.content == '') {
					this.$queue.showToast('请输入聊天内容');
					return;
				}
				if (type === 1&&this.$queue.getChatSearchKeys(this.content)) {
					uni.showToast({
						title: "输入内容带有非法关键字请重新输入",
						mask: false,
						duration: 1500,
						icon: "none"
					});
					
					return;
				}
				if (this.chatId == '' || this.chatId == undefined) {
					this.$queue.showToast('网络较差，请稍后再试');
					return;
				}
				let userId = this.$queue.getData('userId');
				if (type === 4) {
					this.content = this.Shopimage + ',' + this.ShopTitle + ',' + this.Shopmoney + ',' + this.ShopordersId;
				}
				if (type === 3) {
					this.content = this.orderimage + ',' + this.orderTitle + ',' + this.ordersId + ',' + this.orderNum +
						',' + this.orderCreateTime +
						',' + this.ordermoney
				}
				if (type == 6) { //订单
					this.content = url;
				}
				let data = {
					userId: userId,
					content: this.content,
					chatId: this.chatId,
					type: type,
					storeId: '0',
					sendType: '1'
				}
				data = JSON.stringify(data);
				let that = this;
				uni.sendSocketMessage({
					data: data,
					success(res) {
						let avatar = that.$queue.getData('avatar');
						if (!avatar) {
							avatar = '../../static/logo.png';
						}
						let data = {
							chat: {
								userHead: avatar
							},
							content: that.content,
							type: type,
							sendType: 1
						}
						that.ListItem.push(data);
						setTimeout(() => {
							that.getTimeOrListItem1();
						}, 50);
						console.log(that.content);
					},
					fail(err) {
						console.log(err);
					}
				})
				this.content = '';
			},
			//发送图片
			chooseImage(sourceType) {
	
				uni.chooseImage({
					count: 1,
					sourceType: ['album', 'camera'],
					success: res => {
						for (let i = 0; i < res.tempFilePaths.length; i++) {
							this.$queue.showLoading("上传中...");
							uni.uploadFile({ // 上传接口
								url: this.config("APIHOST1") + '/alioss/upload', //真实的接口地址
								// url: 'https://jianji.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
								filePath: res.tempFilePaths[i],
								name: 'file',
								success: (uploadFileRes) => {
									this.content = JSON.parse(uploadFileRes.data).data;
									this.setChatSave(2);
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
			//查看大图
			viewImg(item) {
				let imgsArray = [];
				imgsArray[0] = item;
				uni.previewImage({
					current: 0,
					urls: imgsArray
				});
			},
		},
		onReachBottom: function() {
			this.page = this.page + 1;
			this.getorderList()
		},
		onPullDownRefresh: function() {
			this.page = 1;
			this.getorderList()
		},
	};
</script>

<style lang="scss">
	@import "./css/style.scss";
	page {
		background: #F5F5F5;
	}
	
	.input-box {
		position: fixed;
		bottom: 0;
		left: 0;
		height: 100rpx;
		width: 100%;
		display: flex;
		box-sizing: content-box;
		z-index: 999;
		/* background-color: #ececec; */
		/* padding: 0 5rpx; */
	}
	
	.chat-listitem {
		display: flex;
		margin-top: 20rpx;
		padding: 10rpx;
	}
	.chat-listitem-text2 {
		color: #333;
		background: #FFFFFF;
		margin-top: 6rpx;
		width: fit-content;
		padding: 15rpx;
		font-size: 30rpx;
		height: max-content;
		word-wrap: break-word;
		word-break: break-all;
		border-radius: 10rpx;
	}
	.chat-listitem-text {
		color: #FFFFFF;
		background: #02C87D;
		margin-top: 10rpx;
		width: fit-content;
		padding: 15rpx;
		font-size: 30rpx;
		height: max-content;
		word-wrap: break-word;
		word-break: break-all;
		border-radius: 10rpx;
	}
	
	.chat-listitem-text1 {
		/* color: #FFFFFF; */
		background: #FFFFFF;
		margin-top: 10rpx;
		width: fit-content;
		padding: 15rpx;
		font-size: 30rpx;
		height: max-content;
		word-wrap: break-word;
		word-break: break-all;
		border-radius: 10rpx;
	}
	
	.chat-listitem-image-type4 {
		/* color: #FFFFFF; */
		background: #FFFFFF;
		width: fit-content;
		font-size: 30rpx;
		height: max-content;
		word-wrap: break-word;
		word-break: break-all;
		border-top-left-radius: 20rpx;
		border-top-right-radius: 20rpx;
	}
	
	.chat-listitem-image {
		margin-top: 5rpx;
		width: 75rpx;
		height: 75rpx;
		border-radius: 5rpx;
	}
	
	.save {
		width: 130rpx;
		text-align: center;
		border-radius: 10rpx;
		height: 70rpx;
		color: #FFF;
		background: #02C87D;
		margin: 5rpx 10rpx 0;
		line-height: 70rpx;
	}
</style>
