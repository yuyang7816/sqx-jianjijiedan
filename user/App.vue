<script>
	export default {
		onLaunch: function() {

			// #ifdef MP-WEIXIN
			let that = this

			uni.login({
				provider: 'weixin',
				success: function(loginRes) {
					console.log(loginRes, '************')
					let data = {
						code: loginRes.code,
						type: 1
					}
					that.$Request.get('/app/Login/wxLogin', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.setStorageSync('openId', res.data.open_id)
							uni.setStorageSync('unionId', res.data.unionid)
							uni.setStorageSync('sessionkey', res.data.session_key)
							let inviterCode = '';
							if (uni.getStorageSync('inviterCode')) {
								inviterCode = uni.getStorageSync('inviterCode')
							}
							let sendData = {
								openId: uni.getStorageSync('openId'),
								unionId: uni.getStorageSync('unionId'),
								userName: '微信用户',
								avatar: '',
								sex: '', //性别
								inviterCode: inviterCode //别人登录进来携带你的邀请码
							};
							uni.setStorageSync('sendData', sendData)
							// 第一次登录获取手机号
							uni.setStorageSync('flag', res.data.flag)
							// 是否开启小程序自动登录	633
							that.$Request.get('/app/common/type/633').then(ret => {
								if (ret.code == 0) {
									if (ret.data.value && ret.data.value == '是') {
										let postData = {
											openId: sendData.openId, //小程序openId
											unionId: sendData.unionId, //unionId
											userName: sendData.userName, //微信名称
											avatar: sendData.avatar, //头像
											sex: sendData.sex, //性别
											phone: that.phone,
											inviterCode: sendData.inviterCode,
											userType: 1,
											type: 1
										};
										that.$Request.postJson('/app/Login/insertWxUser',
											postData).then(red => {
											uni.hideLoading();
											if (red.code == 0) {
												uni.setStorageSync('token', red
													.token)
												uni.setStorageSync('userName', red
													.user.userName)
												uni.setStorageSync('avatar', red
													.user.avatar)
												uni.setStorageSync('phone', red
													.user.phone)
												uni.setStorageSync(
													'invitationCode', red.user
													.invitationCode)
												uni.setStorageSync('sex', red.user
													.sex)
												uni.setStorageSync('userId', red
													.user.userId)
												uni.setStorageSync('openId', red
													.user.openId)
											}
										})
									}
								}
							});
						} else {
							uni.showToast({
								icon: 'none',
								title: res.msg,
								duration: 2000
							});
							console.log(res, '失败')
						}
					})

				}
			});
			// #endif

			setInterval(d => { //定时器，定时去调取聊天未读消息
				let userId = uni.getStorageSync('userId')
				if (userId) {
					this.$Request.get('/app/chat/selectChatCount?userType=1').then(res => {
						if (res.code === 0) {
							let chatCount = res.data.chatCount
							let messageCount = res.data.messageCount

							uni.setStorageSync('messageCount', messageCount)

							let num = chatCount + messageCount

							this.$Request.get('/app/chats/userCount?userType=1').then(res => {
								if (res.status === 0) {
									res.data = res.data ? res.data : 0;
									uni.setStorageSync('adminmessageCount', res.data)
									num = parseInt(parseInt(num) + parseInt(res.data))
									uni.setStorageSync("Allmessage", num)
									this.$store.commit('setTagNum', num)
									if (num == 0) {
										uni.removeTabBarBadge({
											index: 4
										})
										return;
									}

									uni.setTabBarBadge({
										index: 4,
										text: num + ""
									})
								}
							});
						}
					});
				} else {
					this.$store.commit('setTagNum', 0)
				}
			}, 3000);

			//#ifdef APP-PLUS
			// APP检测更新 具体打包流程可以参考：https://ask.dcloud.net.cn/article/35667
			plus.screen.lockOrientation('portrait-primary'); //竖屏正方向锁定
			//获取是否热更新过
			const updated = uni.getStorageSync('updated'); // 尝试读取storage

			if (updated.completed === true) {
				// 如果上次刚更新过
				// 删除安装包及安装记录
				console.log('安装记录被删除，更新成功');
				uni.removeSavedFile({
					filePath: updated.packgePath,
					success: res => {
						uni.removeStorageSync('updated');
					}
				});
			} else if (updated.completed === false) {
				uni.removeStorageSync('updated');
				plus.runtime.install(updated.packgePath, {
					force: true
				});
				uni.setStorage({
					key: 'updated',
					data: {
						completed: true,
						packgePath: updated.packgePath
					},
					success: res => {
						console.log('成功安装上次的更新，应用需要重启才能继续完成');
					}
				});
				uni.showModal({
					title: '温馨提示',
					content: '应用将重启以完成更新',
					showCancel: false,
					complete: () => {
						plus.runtime.restart();
					}
				});
			} else {
				let that = this;
				//获取当前系统版本信息
				plus.runtime.getProperty(plus.runtime.appid, widgetInfo => {
					//请求后台接口 解析数据 对比版本
					that.$Request.getT('/app/user/selectNewApp').then(res => {
						console.log("res__" + JSON.stringify(res))
						res = res.data[0];
						if (res.wgtUrl && widgetInfo.version < res.version) {
							let downloadLink = '';
							let androidLink = res.androidWgtUrl;
							let iosLink = res.iosWgtUrl;
							let ready = false;
							//校验是是不是热更新
							if (res.wgtUrl.match(RegExp(/.wgt/))) {
								// 判断系统类型
								if (plus.os.name.toLowerCase() === 'android') {
									console.log('安卓系统');
									if (androidLink && androidLink !== '#') {
										// 我这里默认#也是没有地址，请根据业务自行修改
										console.log('发现下载地址');
										// 安卓：创建下载任务
										if (androidLink.match(RegExp(/.wgt/))) {
											console.log('确认wgt热更新包');
											downloadLink = androidLink;
											ready = true;
										} else {
											console.log('安卓推荐.wgt强制更新，.apk的强制更新请您自行修改程序');
										}
									} else {
										console.log('下载地址是空的，无法继续');
									}
								} else {
									console.log('苹果系统');
									if (iosLink && iosLink !== '#') {
										// 我这里默认#也是没有地址，请根据业务自行修改
										console.log('发现下载地址');
										// 苹果(A)：进行热更新（如果iosLink是wgt更新包的下载地址）判断文件名中是否含有.wgt
										if (iosLink.match(RegExp(/.wgt/))) {
											console.log('确认wgt热更新包');
											downloadLink = iosLink;
											ready = true;
										} else {
											console.log('苹果只支持.wgt强制更新');
										}
									} else {
										console.log('下载地址是空的，无法继续');
									}
								}
								if (ready) {
									console.log('任务开始');
									let downloadTask = uni.downloadFile({
										url: downloadLink,
										success: res => {
											if (res.statusCode === 200) {
												// 保存下载的安装包
												console.log('保存安装包');
												uni.saveFile({
													tempFilePath: res.tempFilePath,
													success: res => {
														const packgePath = res
															.savedFilePath;
														// 保存更新记录到stroage，下次启动app时安装更新
														uni.setStorage({
															key: 'updated',
															data: {
																completed: false,
																packgePath: packgePath
															},
															success: () => {
																console
																	.log(
																		'成功保存记录'
																	);
															}
														});
														// 任务完成，关闭下载任务
														console.log(
															'任务完成，关闭下载任务，下一次启动应用时将安装更新'
														);
														downloadTask.abort();
														downloadTask = null;
													}
												});
											}
										}
									});
								} else {
									console.log('下载地址未准备，无法开启下载任务');
								}
							} else {
								//不是热更新是在线更新 校验是否强制升级
								if (res.method == 'true') {
									uni.showModal({
										showCancel: false,
										confirmText: '立即更新',
										title: '发现新版本',
										content: res.des,
										success: res => {
											if (res.confirm) {
												that.$queue.showLoading('下载中...');
												if (uni.getSystemInfoSync().platform ==
													'android') {
													uni.downloadFile({
														url: androidLink,
														success: downloadResult => {
															if (downloadResult
																.statusCode ===
																200) {
																plus.runtime
																	.install(
																		downloadResult
																		.tempFilePath, {
																			force: false
																		},
																		d => {
																			console
																				.log(
																					'install success...'
																				);
																			plus.runtime
																				.restart();
																		},
																		e => {
																			console
																				.error(
																					'install fail...'
																				);
																		}
																	);
															}
														}
													});
												}
												if (uni.getSystemInfoSync().platform ==
													'ios') {
													plus.runtime.openURL(iosLink, function(
														res) {});
												}
											} else if (res.cancel) {
												console.log('取消');
											}
										}
									});
								} else {
									uni.showModal({
										title: '发现新版本',
										confirmText: '立即更新',
										cancelText: '下次更新',
										content: res.des,
										success: res => {
											if (res.confirm) {
												that.$queue.showLoading('下载中...');
												if (uni.getSystemInfoSync().platform ==
													'android') {
													uni.downloadFile({
														url: androidLink,
														success: downloadResult => {
															if (downloadResult
																.statusCode ===
																200) {
																plus.runtime
																	.install(
																		downloadResult
																		.tempFilePath, {
																			force: false
																		},
																		d => {
																			console
																				.log(
																					'install success...'
																				);
																			plus.runtime
																				.restart();
																		},
																		e => {
																			console
																				.error(
																					'install fail...'
																				);
																		}
																	);
															}
														}
													});
												}
												if (uni.getSystemInfoSync().platform ==
													'ios') {
													plus.runtime.openURL(iosLink, function(
														res) {});
												}
											} else if (res.cancel) {
												console.log('取消');
											}
										}
									});
								}
							}
						}
					});
				});
			}

			//#endif
		},
		onShow: function() {
			console.log('App Show')
			//关键词过滤
			this.$Request.getT('/app/common/type/602').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.$queue.setData('chatSearchKeys', res.data.value)
					}
				}
			});

			this.$Request.get('/app/common/type/257').then(res => {
				if (res.code == 0) {
					// #ifdef MP-WEIXIN
					this.$queue.setData('XCXIsSelect', res.data.value);
					this.$queue.setData('shangxianSelect', res.data.value);

					// #endif
					// #ifndef MP-WEIXIN
					this.$queue.setData('XCXIsSelect', '是');
					this.$queue.setData('shangxianSelect', '是');
					// #endif
				}
			});

			// 是否开启报价师傅人数	642
			this.$Request.get('/app/common/type/642').then(res => {
				if (res.code == 0) {
					this.$queue.setData('isBj', res.data.value);
				}
			});

			// this.$Request.get('/app/common/type/238').then(res => {
			// 	if (res.code == 0) {
			// 		// #ifdef MP-WEIXIN
			// 		this.$queue.setData('XCXIsSelect', res.data.value);
			// this.$queue.setData('shangxianSelect', res.data.value);
			// 		// #endif
			// 		// #ifndef MP-WEIXIN
			// 		this.$queue.setData('XCXIsSelect', '是');
			// this.$queue.setData('shangxianSelect', '是');
			// 		// #endif
			// 	}
			// });

			// 是否开启我的团队 260
			this.$Request.get('/app/common/type/260').then(res => {
				if (res.code == 0) {
					// #ifdef MP-WEIXIN
					this.$queue.setData('tuandui', res.data.value);
					// #endif
					// #ifndef MP-WEIXIN
					this.$queue.setData('tuandui', '是');
					// #endif
				}
			});
			// 是否开启会员	620
			this.$Request.get('/app/common/type/620').then(res => {
				if (res.code == 0) {
					this.$queue.setData('isVipkg', res.data.value);
				}
			});
			//联系客服方式 1，手机号 2，企业微信  3，客服二维码    4.在线客服
			this.$Request.get('/app/common/type/613').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefu', res.data.value);
				}
			});
			//联系客服方式手机号
			this.$Request.get('/app/common/type/614').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuPhone', res.data.value);
				}
			});
			//企业微信客服链接
			this.$Request.get('/app/common/type/611').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuUrl', res.data.value);
				}
			});
			//企业微信客服appid
			this.$Request.get('/app/common/type/612').then(res => {
				if (res.code == 0) {
					this.$queue.setData('kefuAppId', res.data.value);
				}
			});

			//最高佣金 41
			this.$Request.getT('/app/common/type/41').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.$queue.setData('maxMoney', res.data.value);
					}
				}
			});

			//最低佣金
			this.$Request.getT('/app/common/type/40').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.$queue.setData('minMoney', res.data.value);
					}
				}
			});
			// 表情包数量	632
			this.$Request.getT('/app/common/type/632').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.$queue.setData('bqbNumber', res.data.value);
					}
				}
			});
			// 报价下单是否展示期望价格	634
			this.$Request.getT('/app/common/type/634').then(res => {
				if (res.code == 0) {
					if (res.data && res.data.value) {
						this.$queue.setData('isBjXCXIsSelect', res.data.value);
					}
				}
			});

			// #ifdef APP-PLUS
			let clientid = plus.push.getClientInfo().clientid;
			let sysPhone = 1;
			if (plus.os.name.toLowerCase() === 'android') {
				sysPhone = 1;
			} else {
				sysPhone = 2;
			}
			let userId = this.$queue.getData('userId');
			if (userId) {
				this.$Request.postT('/app/user/updateClientId?clientId=' + clientid + '&userId=' + userId +
					'&sysPhone=' + sysPhone).then(
					res => {});
			}
			//#endif
			// //#ifdef H5
			// let ua = navigator.userAgent.toLowerCase();
			// if (ua.indexOf('micromessenger') !== -1) {
			// 	let openid = uni.getStorageSync('openid');
			// 	let userId = uni.getStorageSync('userId');
			// 	let that = this;
			// 	if (!openid) {
			// 		if (window.location.href.indexOf('?code=') !== -1 || window.location.href.indexOf('&code=') !==
			// 			-1) {
			// 			let code;
			// 			if (window.location.href.indexOf('?code=') !== -1) {
			// 				code = window.location.href.split('?code=')[1].split('&')[0];
			// 			} else {
			// 				code = window.location.href.split('&code=')[1].split('&')[0];
			// 			}

			// 			this.$Request.get('/app/common/type/237').then(reee => {
			// 				if (reee.data.value === '是') {
			// 					this.$Request.get('/app/Login/getOpenId?code=' + code).then(ret => {
			// 						uni.setStorageSync('openid', ret.data)

			// 						this.$Request.get('/app/Login/openid/login?openId=' + ret.data)
			// 							.then(res => {
			// 								this.$queue.setData("userId", res.user.userId);
			// 								this.$queue.setData("token", res.token);
			// 								this.$queue.setData("phone", res.user.phone);
			// 								this.$queue.setData("userName", res.user.userName);
			// 								this.$queue.setData("avatar", res.user.avatar);
			// 								this.$queue.setData("invitationCode", res.user
			// 									.invitationCode);
			// 								this.$queue.setData("inviterCode", res.user
			// 									.inviterCode);
			// 							});
			// 					});
			// 				}
			// 			});
			// 		} else {
			// 			this.$Request.get('/app/common/type/108').then(res => {
			// 				if (res.data.value === '是') {
			// 					window.location.href =
			// 						'https://open.weixin.qq.com/connect/oauth2/authorize?appid=' +
			// 						that.$queue.getWxAppid() +
			// 						'&redirect_uri=' +
			// 						window.location.href.split('#')[0] +
			// 						'&response_type=code&scope=snsapi_userinfo#wechat_redirect';
			// 				}
			// 			});
			// 		}
			// 	} else {
			// 		this.$Request.get('/app/Login/openid/login?openId=' + openid).then(res => {
			// 			if (res.code == 0) {
			// 				this.$queue.setData("userId", res.user.userId);
			// 				this.$queue.setData("token", res.token);
			// 				this.$queue.setData("phone", res.user.phone);
			// 				this.$queue.setData("userName", res.user.userName);
			// 				this.$queue.setData("avatar", res.user.avatar);
			// 				this.$queue.setData("invitationCode", res.user.invitationCode);
			// 				this.$queue.setData("inviterCode", res.user.inviterCode);
			// 			}
			// 		});
			// 	}
			// 	if (userId && openid) {
			// 		this.$Request.get('/app/Login/bindOpenId?userId=' + userId + '&openId=' + openid).then(res => {

			// 		});
			// 	}
			// }
			// //#endif
		},
		onHide: function() {
			console.log('App Hide')
		}
	}
</script>

<style lang="scss">
	/*每个页面公共css */
	@import "uview-ui/index.scss";
	@import 'components/colorui/main.css';
	@import 'components/colorui/icon.css';
	@import './static/css/simplepro.css';

	page {
		background-color: #FFFFFF;
		color: #343546;
	}

	.bg {
		background-color: #F7F7F7;
	}

	.text-30 {
		font-size: 30rpx;
	}
</style>