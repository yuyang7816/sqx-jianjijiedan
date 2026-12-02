<template>
	<div class="home-page">
		<!-- hero + 筛选 · yanglao-admin-v1 §2.4 -->
		<div class="home-page__top">
			<div class="nf-page-hero home-page__hero">
				<span class="nf-page-hero__badge">数据中心</span>
				<h2 class="nf-page-hero__title">数据概览</h2>
				<p class="nf-page-hero__desc">实时掌握用户增长、充值与订单业务核心指标</p>
				<div class="nf-page-hero__bar"></div>
			</div>
			<div class="nf-filter-card home-page__filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-search"></i>
					<span>筛选条件</span>
				</div>
				<div class="nf-filter-card__body home-page__filter-body">
					<el-select v-model="flag" class="home-page__filter-select" @change="orderfenxi">
						<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
						</el-option>
					</el-select>
					<el-date-picker
						class="home-page__filter-date"
						v-model="info.stockDate"
						align="right"
						type="date"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
						@change="animeOrder">
					</el-date-picker>
				</div>
			</div>
		</div>

		<!-- KPI 四列 -->
		<div class="home-kpi-row">
			<div class="home-kpi-card">
				<div class="home-kpi-card__icon"><i class="el-icon-user-solid"></i></div>
				<div class="home-kpi-card__body">
					<div class="home-kpi-card__label">总用户数</div>
					<div class="home-kpi-card__value"><span>{{tableData.totalUsers ? tableData.totalUsers : 0}}</span>人</div>
				</div>
			</div>
			<div class="home-kpi-card">
				<div class="home-kpi-card__icon"><i class="el-icon-plus"></i></div>
				<div class="home-kpi-card__body">
					<div class="home-kpi-card__label">今日新增</div>
					<div class="home-kpi-card__value"><span>{{tableData.newToday ? tableData.newToday : 0}}</span>人</div>
				</div>
			</div>
			<div class="home-kpi-card">
				<div class="home-kpi-card__icon"><i class="el-icon-date"></i></div>
				<div class="home-kpi-card__body">
					<div class="home-kpi-card__label">本月新增</div>
					<div class="home-kpi-card__value"><span>{{tableData.newMonth ? tableData.newMonth : 0}}</span>人</div>
				</div>
			</div>
			<div class="home-kpi-card">
				<div class="home-kpi-card__icon"><i class="el-icon-trophy"></i></div>
				<div class="home-kpi-card__body">
					<div class="home-kpi-card__label">本年新增</div>
					<div class="home-kpi-card__value"><span>{{tableData.newYear ? tableData.newYear : 0}}</span>人</div>
				</div>
			</div>
		</div>

		<!-- 双列明细 · 充值统计 -->
		<div class="home-detail-card">
			<div class="home-detail-card__head">充值统计</div>
			<div class="home-stat-grid">
				<div class="home-stat-tile">
					<div class="home-stat-tile__label">总充值</div>
					<div class="home-stat-tile__value"><span>{{tableData.totalRevenue ? tableData.totalRevenue : 0}}</span>元</div>
				</div>
				<div class="home-stat-tile">
					<div class="home-stat-tile__label">今日充值</div>
					<div class="home-stat-tile__value"><span>{{tableData.todayRevenue ? tableData.todayRevenue : 0}}</span>元</div>
				</div>
				<div class="home-stat-tile">
					<div class="home-stat-tile__label">本月充值</div>
					<div class="home-stat-tile__value"><span>{{tableData.monthRevenue ? tableData.monthRevenue : 0}}</span>元</div>
				</div>
				<div class="home-stat-tile">
					<div class="home-stat-tile__label">本年充值</div>
					<div class="home-stat-tile__value"><span>{{tableData.yearRevenue ? tableData.yearRevenue : 0}}</span>元</div>
				</div>
			</div>
		</div>

		<!-- tabs 零外距 + 明细格 -->
		<div class="home-tabs-card">
			<el-tabs v-model="activeName" @tab-click="handleClick" class="home-tabs">
				<el-tab-pane label="需求分析" name="first">
					<div class="home-stat-grid">
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">需求服务总金额</div>
							<div class="home-stat-tile__value"><span>{{taskStatF.helperOrderAllMoney ? taskStatF.helperOrderAllMoney : 0}}</span>元</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">需求服务完成总金额</div>
							<div class="home-stat-tile__value"><span>{{taskStatF.helperOrderCompleteMoney ? taskStatF.helperOrderCompleteMoney : 0}}</span>元</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">需求服务总订单数</div>
							<div class="home-stat-tile__value"><span>{{taskStatF.helperOrderAllCount ? taskStatF.helperOrderAllCount : 0}}</span>笔</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">需求服务完成总数</div>
							<div class="home-stat-tile__value"><span>{{taskStatF.helperOrderCompleteCount ? taskStatF.helperOrderCompleteCount : 0}}</span>笔</div>
						</div>
					</div>
				</el-tab-pane>
				<!-- <el-tab-pane label="订单统计" name="dingdanTj">
					<el-row>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">需求服务总金额</div>
									<div class="text_color">
										<span>{{taskStatTj.HelpOrderMoney ? taskStatTj.HelpOrderMoney : 0}}</span>元
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">需求服务总数量</div>
									<div class="text_color">
										<span>{{taskStatTj.HelpOrderCount ? taskStatTj.HelpOrderCount : 0}}</span>笔
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">待审核(需求服务)</div>
									<div class="text_color">
										<span>{{taskStatTj.HelpOrderDaiShenHeCount ? taskStatTj.HelpOrderDaiShenHeCount : 0}}</span>笔
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">待接单</div>
									<div class="text_color">
										<span>{{taskStatTj.HelpOrderDaiJieDanCount ? taskStatTj.HelpOrderDaiJieDanCount : 0}}</span>笔
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box"> 
								<div class="box_num">
									<div class="box_color">已接单(需求服务)</div>
									<div class="text_color">
										<span>{{taskStatTj.HelpOrderDaiJieDanCount ? taskStatTj.HelpOrderDaiJieDanCount : 0}}</span>笔
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">已完成(需求服务)</div>
									<div class="text_color">
										<span>{{taskStatTj.HelpOrderYiWanChengCount ? taskStatTj.HelpOrderYiWanChengCount : 0}}</span>笔
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">已取消(需求服务)</div>
									<div class="text_color">
										<span>{{taskStatTj.HelpOrderYiQuXiaoCount ? taskStatTj.HelpOrderYiQuXiaoCount : 0}}</span>笔
									</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">重新拍(需求服务)</div>
									<div class="text_color">
										<span>{{taskStatTj.helpOrderCXPCount ? taskStatTj.helpOrderCXPCount : 0}}</span>笔
									</div>
								</div>
							</div>
						</el-col>
					</el-row>
				</el-tab-pane> -->
				<el-tab-pane label="接单统计" name="dingdan">
					<div class="home-stat-grid">
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">订单总金额</div>
							<div class="home-stat-tile__value"><span>{{taskStat.HelpOrderMoney ? taskStat.HelpOrderMoney : 0}}</span>元</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">待接单</div>
							<div class="home-stat-tile__value"><span>{{taskStat.helpOrderDaiJieDanCount ? taskStat.helpOrderDaiJieDanCount : 0}}</span>笔</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">进行中</div>
							<div class="home-stat-tile__value"><span>{{taskStat.helpOrderJinXingZhongCount ? taskStat.helpOrderJinXingZhongCount : 0}}</span>笔</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">待验收</div>
							<div class="home-stat-tile__value"><span>{{taskStat.helpOrderDayYanShouCount ? taskStat.helpOrderDayYanShouCount : 0}}</span>笔</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">已完成</div>
							<div class="home-stat-tile__value"><span>{{taskStat.helpOrderYiWanChengCount ? taskStat.helpOrderYiWanChengCount : 0}}</span>笔</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">已取消</div>
							<div class="home-stat-tile__value"><span>{{taskStat.helpOrderYiQuXiaoCount ? taskStat.helpOrderYiQuXiaoCount : 0}}</span>笔</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">已重拍</div>
							<div class="home-stat-tile__value"><span>{{taskStat.helpOrderYiChongPaiCount ? taskStat.helpOrderYiChongPaiCount : 0}}</span>笔</div>
						</div>
					</div>
				</el-tab-pane>
				<el-tab-pane label="支付统计" name="zhifu">
					<div class="home-stat-grid">
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">零钱支付</div>
							<div class="home-stat-tile__value"><span>{{taskStatZf.HelpOrderLingQianMoney ? taskStatZf.HelpOrderLingQianMoney : 0}}</span>元</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">微信支付</div>
							<div class="home-stat-tile__value"><span>{{taskStatZf.HelpOrderWxMoney ? taskStatZf.HelpOrderWxMoney : 0}}</span>元</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">支付宝支付</div>
							<div class="home-stat-tile__value"><span>{{taskStatZf.HelpOrderZFBMoney ? taskStatZf.HelpOrderZFBMoney : 0}}</span>元</div>
						</div>
					</div>
				</el-tab-pane>
				<!-- <el-tab-pane label="用户分析" name="user">
					<el-row>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">总用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.allUserCount ? taskStatUser.allUserCount : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">会员用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.vipCount ? taskStatUser.vipCount : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">普通用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.generalCount ? taskStatUser.generalCount : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">师傅用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.workUserCount ? taskStatUser.workUserCount : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">手机号用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.staffUserCount ? taskStatUser.staffUserCount : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">公众号用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.officialCount ? taskStatUser.officialCount : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">小程序用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.courseCount ? taskStatUser.courseCount : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
						<el-col :span="6" class="cards">
							<div class="box">
								<div class="box_num">
									<div class="box_color">H5用户人数</div>
									<div class="text_color">
										<span>{{taskStatUser.h5Count ? taskStatUser.h5Count : 0}}</span>人</div>
								</div>
							</div>
						</el-col>
					</el-row>
				</el-tab-pane> -->
				
				<el-tab-pane label="待处理事项" name="daichuli">
					<div class="home-stat-grid">
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">投诉待处理</div>
							<div class="home-stat-tile__value home-stat-tile__value--alert">
								<span class="home-stat-tile__link" @click="updatesD1()">{{chatNumTs ? chatNumTs : 0}}</span>件
							</div>
						</div>
						<div class="home-stat-tile">
							<div class="home-stat-tile__label">师傅认证待审核</div>
							<div class="home-stat-tile__value home-stat-tile__value--alert">
								<span class="home-stat-tile__link" @click="updatesD2()">{{chatNumSf ? chatNumSf : 0}}</span>件
							</div>
						</div>
					</div>
				</el-tab-pane>
			</el-tabs>
		</div>

		<!-- 双列图表 -->
		<div class="home-charts-row">
			<div class="home-chart-card">
				<el-card class="home-chart-card__inner" shadow="never" :body-style="bodyStyle">
					<div slot="header" class="home-chart-card__header">
						<div class="home-chart-card__title">订单折线图</div>
						<el-date-picker v-model="selectYear" :picker-options="pickerOptions" type="daterange"
							range-separator="至" start-placeholder="开始日期" @change="selectYears"
							end-placeholder="结束日期">
						</el-date-picker>
					</div>
					<div id="Chart1" class="home-chart" v-loading="tableDataLoading1"></div>
				</el-card>
			</div>
			<div class="home-chart-card">
				<el-card class="home-chart-card__inner" shadow="never" :body-style="bodyStyle">
					<div slot="header" class="home-chart-card__header">
						<div class="home-chart-card__title">用户增长折线图</div>
						<el-date-picker v-model="selectDayDate" :picker-options="pickerOptions" type="daterange"
							range-separator="至" start-placeholder="开始日期" @change="selectTime"
							end-placeholder="结束日期">
						</el-date-picker>
					</div>
					<div id="Chart2" class="home-chart" v-loading="tableDataLoading2"></div>
				</el-card>
			</div>
		</div>
	</div>
</template>

<script>
	//按需加载echarts
	import * as echarts from 'echarts/core';
	import {
		ToolboxComponent,
		TooltipComponent,
		GridComponent,
		LegendComponent
	} from 'echarts/components';
	import {
		LineChart
	} from 'echarts/charts';
	import {
		UniversalTransition
	} from 'echarts/features';
	import {
		CanvasRenderer
	} from 'echarts/renderers';
	export default {
		data() {
			return {
				limit: 5,
				page: 1,
				tableData: {},
				tableData2: {
					list: [],
					totalCount: 0
				},
				colonelData: [],
				commodityData: [],
				userjfData: [],
				incomeData: [],
				activeName: 'first',
				tableDataLoading: true,
				flag: 1,
				usersumData: {},
				taskStatF: {},
				taskStat: {},
				data: '',
				time: '',
				platform: '',
				type: '',
				balance: -1,
				flag: 1,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				flags: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
				taskStatTj:{},
				taskStatZf:{},
				taskStatUser:{},
				taskStatYj:{},
				chatNumTs: 0,
				chatNumQy: 0,
				chatNumSf: 0,
				chatNumPj: 0,
				chatNumFw: 0,
				
				tableDataLoading1: true,
				tableDataLoading2: true,
				orderEcharts: {}, //订单折线图
				increaseEcharts: {}, //用户增长折线图
				selectDayDate: '',
				pickerOptions: {
					onPick: ({
						maxDate,
						minDate
					}) => {
						// 把选择的第一个日期赋值给一个变量。
						this.choiceDate = minDate.getTime()
						// 如何你选择了两个日期了，就把那个变量置空
						if (maxDate) this.choiceDate = ''
					},
					disabledDate: time => {
						// 如何选择了一个日期
						if (this.choiceDate) {
							// 7天的时间戳
							const one = 6 * 24 * 3600 * 1000
							// 当前日期 - one = 7天之前
							const minTime = this.choiceDate - one
							// 当前日期 + one = 7天之后
							const maxTime = this.choiceDate + one
							return (
								time.getTime() < minTime ||
								time.getTime() > maxTime
							)
						} else {
							return false
						}
					}
				},
				bodyStyle: {
					padding: '0'
				},
				selectYear: '',
				qiehuan_type: 1,
				lirunStat: {},
			}
		},
		mounted() {
			// this.colonel()
			// this.taskData()
			this._getData() //用户统计
			this.taskDataD()
			this.taskDataZf()
			this.taskData()
			// this.incomeSelect()//收入
			
			this.getUserOrderEcharts();
			this.getUserIncreaseEcharts()
		},
		methods: {
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			updates1(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId1
					}
				})
			},
			updates2(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId2
					}
				})
			},
			handleSizeChange(val) {
				this.limit = val;
				this.colonel();
			},
			handleCurrentChange(val) {
				this.page = val;
				this.colonel();
			},
			// 用户分析选择日期
			animeDat() {
				this._getData()
			},
			// 订单分析选择日期
			animeOrder() {
				this.taskData()
				this.taskDataD()
				this.taskDataZf()
				this.taskDataTj()
				// this.taskDataYj()
			},
			// 订单分析年月日
			orderfenxi(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.taskData()
					this.taskDataD()
					this.taskDataZf()
					this.taskDataTj()
					// this.taskDataUser()
					// this.taskDataYj()
				}
				if (vanumber === 2) {
					this.flag = 2
					this.taskData()
					this.taskDataD()
					this.taskDataZf()
					this.taskDataTj()
					// this.taskDataUser()
					// this.taskDataYj()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.taskData()
					this.taskDataD()
					this.taskDataZf()
					this.taskDataTj()
					// this.taskDataUser()
					// this.taskDataYj()
				}
			},
			// Tabs点击事件
			handleClick(tab, event) {
				if (tab._props.label == '需求分析') {
					this.taskData()
				}
				
				if (tab._props.label == '接单统计') {
					this.taskDataD()
				}
				if (tab._props.label == '订单统计') {
					this.taskDataTj()
				}
				if (tab._props.label == '支付统计') {
					this.taskDataZf()
				}
				if (tab._props.label == '用户分析') {
					this.taskDataUser()
				}
				
				if (tab._props.label == '待处理事项') {
					this.chatNumTs = this.$cookie.get('numberTs')
					this.chatNumQy = this.$cookie.get('numberDrz')
					this.chatNumSf = this.$cookie.get('numberDts')
					this.chatNumPj = this.$cookie.get('numberDsh')
					this.chatNumFw = this.$cookie.get('numberDfw')
					// this.dataSelect()
					// this.dataSelectPy()
					// this.dataSelectJjqz()
					// this.dataSelectYh()
				}
				
				
				
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 用户统计
			_getData() {
				this.$http({
					url: this.$http.adornUrl('user/homeMessage'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data;
						this.tableData = returnData
					}

				})
			},
			// 收入统计
			//  incomeSelect(){
			//  this.$http({
			// url: this.$http.adornUrl('statistical/income'),
			// method: 'get',
			// params: this.$http.adornParams({
			// })
			//  }).then(({data}) => {
			//   if(data.code == 0){
			// 	  let returnData = data.data;
			// 	  this.incomeData = returnData
			//   }
			//  })
			//  },
			//需求分析
			taskData() {
				this.$http({
					url: this.$http.adornUrl('help/taskAnalysis'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.taskStatF = returnData
				})
			},
			// 服务收入分析
			colonel() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orderTaking/incomeAnalysis'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						let returnData = data.data
						this.tableData2 = returnData
					}
				})
			},
			// 接单统计
			taskDataD() {
				this.$http({
					url: this.$http.adornUrl('help/selectOrdersStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.taskStat = returnData
				})
			},
			// 订单总统计
			taskDataTj(){
				this.$http({
					url: this.$http.adornUrl('help/selectOrdersToTal'),
					method: 'get',
					params: this.$http.adornParams({
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.taskStatTj = returnData
				})
			},
			// 支付统计 
			taskDataZf() {
				this.$http({
					url: this.$http.adornUrl('help/selectOrdersPayStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.taskStatZf = returnData
				})
			},
			//用户分析
			taskDataUser() {
				this.$http({
					url: this.$http.adornUrl('user/getUserStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.taskStatUser = returnData
				})
			},
			// 平台佣金统计
			taskDataYj(){
				this.$http({
					url: this.$http.adornUrl('cash/commissionCensus'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.taskStatYj = returnData
				})
			},
			updatesD1() {
				this.$router.push({
					path: '/message',
					query: {
					}
				})
			},
			updatesD2() {
				this.$router.push({
					path: '/autonymPeople',
					query: {
						status: 1
					}
				})
			},
			updatesD3() {
				this.$router.push({
					path: '/autonym',
					query: {
						status: 1
					}
				})
			},
			updatesD4() {
				this.$router.push({
					path: '/comment',
					query: {
						status: 1
					}
				})
			},
			updatesD5(){
				this.$router.push({
					path: '/locality',
					query: {
						status: 1
					}
				})
			},
			//订单折线图
			getUserOrderEcharts(startTime, endTime) {
				this.tableDataLoading1 = true
				var times = this.info.stockDate.slice(0,10)
				if (startTime) {
					var startTime = startTime
					var endTime = endTime
				} else {
					// var now = Date.parse(new Date())
					// var oldD = new Date(now)
					// // var year = oldD.getFullYear(); //得到年份
					// var year = this.info2.stockDate
					// // this.selectYear = year
					var now = Date.parse(new Date())
					// var choiceDate = (new Date(now)).getTime() / 1000;
					var choiceDate = Date.parse(new Date())
					var one = 6 * 24 * 3600 * 1000
					// 当前日期 - one = 7天之前
					var minTime = choiceDate - one
					var oldD = new Date(minTime)
					var year = oldD.getFullYear(); //得到年份
					var month = oldD.getMonth(); //得到月份
					var date = oldD.getDate(); //得到日期
					var hh = oldD.getHours() < 10 ? "0" + oldD.getHours() : oldD.getHours();
					var mm = oldD.getMinutes() < 10 ? "0" + oldD.getMinutes() : oldD.getMinutes();
					var ss = oldD.getSeconds() < 10 ? "0" + oldD.getSeconds() : oldD.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;
			
					var startTime = defaultDate
					var endTime = times
					this.selectYear = [startTime, endTime]
				}
			
				this.$http({
					url: this.$http.adornUrl('help/selectOrdersCountStatisticsByYear'),
					method: 'get',
					params: this.$http.adornParams({
						// 'time': year ? year : '',
						'startTime': startTime ? startTime : '',
						'endTime': endTime ? endTime : ''
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.orderEcharts = data.data
						//使用数据初始化图表
						this.setEcharts()
						this.tableDataLoading1 = false
					}
					// this.dataInfo = data.data
				})
			},
			//用户增长折线图
			getUserIncreaseEcharts(startTime, endTime) {
				this.tableDataLoading2 = true
				var times = this.info.stockDate.slice(0,10)
				console.log('times',times)
				if (startTime) {
					var startTime = startTime
					var endTime = endTime
				} else {
					var now = Date.parse(new Date())
					// var choiceDate = (new Date(now)).getTime() / 1000;
					var choiceDate = Date.parse(new Date())
					var one = 6 * 24 * 3600 * 1000
					// 当前日期 - one = 7天之前
					var minTime = choiceDate - one
					var oldD = new Date(minTime)
					var year = oldD.getFullYear(); //得到年份
					var month = oldD.getMonth(); //得到月份
					var date = oldD.getDate(); //得到日期
					var hh = oldD.getHours() < 10 ? "0" + oldD.getHours() : oldD.getHours();
					var mm = oldD.getMinutes() < 10 ? "0" + oldD.getMinutes() : oldD.getMinutes();
					var ss = oldD.getSeconds() < 10 ? "0" + oldD.getSeconds() : oldD.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;
			
					var startTime = defaultDate
					var endTime = times
					this.selectDayDate = [startTime, endTime]
				}
				this.$http({
					url: this.$http.adornUrl('user/selectUserCountStatisticsByTime'),
					method: 'get',
					params: this.$http.adornParams({
						'startTime': startTime ? startTime : '',
						'endTime': endTime ? endTime : ''
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.increaseEcharts = data.data
						//使用数据初始化图表
						this.setEcharts2()
						this.tableDataLoading2 = false
					}
					// this.dataInfo = data.data
				})
			},
			//使用数据初始化图表
			setEcharts() {
				echarts.use([
					ToolboxComponent,
					TooltipComponent,
					GridComponent,
					LegendComponent,
					LineChart,
					CanvasRenderer,
					UniversalTransition
				]);
			
				var chartDom = document.getElementById('Chart1');
				var myChart = echarts.init(chartDom);
				var option;
			
				option = {
					tooltip: {
						trigger: 'axis'
					},
					legend: {
						data: ['订单总量', '待接单单量', '待送达订单', '已完成订单','已取消单量'],
						top: '5%'
					},
					grid: {
						left: '3%',
						right: '4%',
						bottom: '3%',
						containLabel: true
					},
					toolbox: {
						top: '3%',
						feature: {
							saveAsImage: {},
			
						}
					},
					xAxis: {
						type: 'category',
						boundaryGap: false,
						data: this.orderEcharts.year
					},
					yAxis: {
						type: 'value'
					},
					series: [{
							name: '订单总量',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.ordersCountList
						},
						{
							name: '待接单单量',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.ordersDaiJieDanCountList
						},
						{
							name: '待送达订单',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.ordersDaiSongDanCountList
						},
						{
							name: '已完成订单',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.ordersYiWanChengCountList
						},
						{
							name: '已取消订单',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.ordersYiQuXiaoCountList
						},
					]
				};
			
				option && myChart.setOption(option);
			},
			//使用数据初始化图表
			setEcharts2() {
				echarts.use([
					ToolboxComponent,
					TooltipComponent,
					GridComponent,
					LegendComponent,
					LineChart,
					CanvasRenderer,
					UniversalTransition
				]);
				var chartDom = document.getElementById('Chart2');
				var myChart = echarts.init(chartDom);
				var option;
			
				option = {
					tooltip: {
						trigger: 'axis'
					},
					legend: {
						data: ['用户增长量'],
						top: '5%'
					},
					grid: {
						left: '3%',
						right: '4%',
						bottom: '3%',
						containLabel: true
					},
					toolbox: {
						top: '3%',
						feature: {
							saveAsImage: {},
			
						}
					},
					xAxis: {
						type: 'category',
						boundaryGap: false,
						data: this.increaseEcharts.year
					},
					yAxis: {
						type: 'value'
					},
					series: [{
						name: '用户增长量',
						type: 'line',
						stack: 'Total',
						data: this.increaseEcharts.userCountList
					}, ]
				};
			
				option && myChart.setOption(option);
			},
			//根据年份筛选
			selectYears(e) {
				console.log(e,'`````````',this.info.stockDate)
				if (e == null) {
					this.getUserOrderEcharts()
				} else {
					// var now = new Date();
					// // var year = now.getFullYear(); //得到年份
					// var year = this.info2.stockDate
					// let startTime = (new Date(e)).getTime() / 1000;
					// this.getUserOrderEcharts(year)
					var now = new Date(e[0]);
					var year = now.getFullYear(); //得到年份
					var month = now.getMonth(); //得到月份
					var date = now.getDate(); //得到日期
					var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
					var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
					var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					// var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
					var defaultDate = `${year}-${month}-${date}`;
			
					var now1 = new Date(e[1]);
					var year1 = now1.getFullYear(); //得到年份
					var month1 = now1.getMonth(); //得到月份
					var date1 = now1.getDate(); //得到日期
					var hh1 = now1.getHours() < 10 ? "0" + now1.getHours() : now1.getHours();
					var mm1 = now1.getMinutes() < 10 ? "0" + now1.getMinutes() : now1.getMinutes();
					var ss1 = now1.getSeconds() < 10 ? "0" + now1.getSeconds() : now1.getSeconds();
					month1 = month + 1;
					month1 = month.toString().padStart(2, "0");
					date1 = date1.toString().padStart(2, "0");
					var defaultDate1 = `${year1}-${month1}-${date1}`;
			
					let startTime = defaultDate
					let endTime = defaultDate1
					console.log(startTime,'`````````',endTime)
					this.getUserOrderEcharts(startTime, endTime)
				}
			},
			//根据日期区间筛选
			selectTime(e) {
				console.log(e)
				if (e == null) {
					this.getUserIncreaseEcharts()
				} else {
					var now = new Date(e[0]);
					var year = now.getFullYear(); //得到年份
					var month = now.getMonth(); //得到月份
					var date = now.getDate(); //得到日期
					var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
					var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
					var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					// var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
					var defaultDate = `${year}-${month}-${date}`;
			
					var now1 = new Date(e[1]);
					var year1 = now1.getFullYear(); //得到年份
					var month1 = now1.getMonth(); //得到月份
					var date1 = now1.getDate(); //得到日期
					var hh1 = now1.getHours() < 10 ? "0" + now1.getHours() : now1.getHours();
					var mm1 = now1.getMinutes() < 10 ? "0" + now1.getMinutes() : now1.getMinutes();
					var ss1 = now1.getSeconds() < 10 ? "0" + now1.getSeconds() : now1.getSeconds();
					month1 = month + 1;
					month1 = month.toString().padStart(2, "0");
					date1 = date1.toString().padStart(2, "0");
					var defaultDate1 = `${year1}-${month1}-${date1}`;
			
					let startTime = defaultDate
					let endTime = defaultDate1
			
					// let startTime = (new Date(e[0])).getTime() / 1000;
					// let endTime = (new Date(e[1])).getTime() / 1000;
					this.getUserIncreaseEcharts(startTime, endTime)
				}
			},
		}
	}
</script>

<style scoped>
/* 数据中心页 · yanglao-admin-v1 §2.4 · Brand #02c87d */
.home-page {
	padding: 12px 16px 16px;
	overflow-x: hidden;
}

.home-page__top {
	display: flex;
	gap: 12px;
	margin-bottom: 12px;
	align-items: stretch;
}

.home-page__hero {
	flex: 1;
	margin-bottom: 0;
}

.home-page__filter {
	flex: 0 0 320px;
	margin-bottom: 0;
	display: flex;
	flex-direction: column;
	justify-content: center;
}

.home-page__filter-body {
	display: flex;
	flex-wrap: wrap;
	gap: 12px;
	align-items: center;
}

.home-page__filter-select {
	width: 150px;
}

.home-page__filter-date {
	width: 200px;
}

/* KPI 四列 */
.home-kpi-row {
	display: grid;
	grid-template-columns: repeat(4, 1fr);
	gap: 12px;
	margin-bottom: 12px;
}

.home-kpi-card {
	display: flex;
	align-items: center;
	gap: 12px;
	padding: 16px;
	background: #fff;
	border: 1px solid #e8eaed;
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
}

.home-kpi-card__icon {
	flex-shrink: 0;
	width: 44px;
	height: 44px;
	display: flex;
	align-items: center;
	justify-content: center;
	background: #e1f8ef;
	border-radius: 8px;
	color: #02c87d;
	font-size: 20px;
}

.home-kpi-card__body {
	min-width: 0;
}

.home-kpi-card__label {
	font-size: 13px;
	color: #909399;
	margin-bottom: 4px;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.home-kpi-card__value {
	font-size: 14px;
	color: #303133;
}

.home-kpi-card__value span {
	font-size: 22px;
	font-weight: 600;
	color: #02c87d;
	margin-right: 4px;
}

/* 明细白卡 */
.home-detail-card,
.home-tabs-card {
	background: #fff;
	border: 1px solid #e8eaed;
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
	margin-bottom: 12px;
	padding: 16px;
}

.home-detail-card__head {
	font-size: 14px;
	font-weight: 500;
	color: #1a2433;
	margin-bottom: 12px;
	padding-bottom: 8px;
	border-bottom: 1px solid #e8eaed;
}

/* 双列明细格 */
.home-stat-grid {
	display: grid;
	grid-template-columns: repeat(2, 1fr);
	gap: 12px;
}

.home-stat-tile {
	padding: 12px 16px;
	background: #f7f8fa;
	border: 1px solid #e8eaed;
	border-radius: 6px;
}

.home-stat-tile__label {
	font-size: 13px;
	color: #303133;
	margin-bottom: 8px;
}

.home-stat-tile__value {
	font-size: 14px;
	color: #303133;
}

.home-stat-tile__value span {
	font-size: 20px;
	font-weight: 600;
	color: #02c87d;
	margin-right: 4px;
}

.home-stat-tile__value--alert span {
	color: #f56c6c;
}

.home-stat-tile__link {
	cursor: pointer;
}

.home-stat-tile__link:hover {
	text-decoration: underline;
}

/* tabs 零外距 */
.home-tabs-card {
	padding-bottom: 0;
}

.home-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.home-tabs >>> .el-tabs__content {
	padding-top: 12px;
	padding-bottom: 16px;
}

.home-tabs >>> .el-tabs__item.is-active {
	color: #02c87d;
}

.home-tabs >>> .el-tabs__active-bar {
	background-color: #02c87d;
}

/* 双列图表 */
.home-charts-row {
	display: grid;
	grid-template-columns: repeat(2, 1fr);
	gap: 12px;
}

.home-chart-card__inner {
	border: 1px solid #e8eaed;
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
}

.home-chart-card__inner >>> .el-card__header {
	padding: 12px 16px;
	border-bottom: 1px solid #e8eaed;
}

.home-chart-card__header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	gap: 12px;
	flex-wrap: wrap;
}

.home-chart-card__title {
	font-size: 14px;
	font-weight: 500;
	color: #1a2433;
}

.home-chart {
	width: 100%;
	height: 300px;
}

@media (max-width: 1200px) {
	.home-kpi-row {
		grid-template-columns: repeat(2, 1fr);
	}
}

@media (max-width: 768px) {
	.home-page__top {
		flex-direction: column;
	}

	.home-page__filter {
		flex: 1 1 auto;
	}

	.home-kpi-row {
		grid-template-columns: 1fr;
	}

	.home-stat-grid,
	.home-charts-row {
		grid-template-columns: 1fr;
	}
}
</style>
