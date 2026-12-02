<template>
	<div class="finance-page">
		<div class="nf-page-hero finance-page__hero">
			<span class="nf-page-hero__badge">财务中心</span>
			<h2 class="nf-page-hero__title">财务管理</h2>
			<p class="nf-page-hero__desc">提现审核与转账、支付与保证金统计及充值记录查询</p>
			<div class="nf-page-hero__bar"></div>
		</div>

		<el-tabs v-model="activeName" @tab-click="handleClick" class="finance-page__tabs">
		<el-tab-pane label="提现管理" name="first">
			<div class="nf-filter-card finance-page__filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-search"></i>
					<span>筛选条件</span>
				</div>
				<div class="nf-filter-card__body finance-page__filter-body">
					<div class="finance-page__filter-fields">
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">支付宝账号</span>
							<div class="finance-page__filter-input-wrap">
								<el-input class="finance-page__filter-input" @keydown.enter.native="phoneSelect" placeholder="请输入支付宝账号"
									v-model="zhifubao"></el-input>
								<span class="finance-page__filter-search" @click="phoneSelect">
									<icon-svg name="shousuo" class="site-sidebar__menu-icon"></icon-svg>
								</span>
							</div>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">支付宝名称</span>
							<div class="finance-page__filter-input-wrap">
								<el-input class="finance-page__filter-input" @keydown.enter.native="phoneSelect" placeholder="请输入支付宝名称"
									v-model="zhifubaoName"></el-input>
								<span class="finance-page__filter-search" @click="phoneSelect">
									<icon-svg name="shousuo" class="site-sidebar__menu-icon"></icon-svg>
								</span>
							</div>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">手机号</span>
							<el-input class="finance-page__filter-input" @keydown.enter.native="phoneSelect" placeholder="请输入手机号"
								v-model="phone"></el-input>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">提现类型</span>
							<el-select v-model="classify" placeholder="请选择类型" class="finance-page__filter-select" @change="phoneSelect()">
								<el-option v-for="item in classifyStates" :key="item.value" :label="item.label" :value="item.value">
								</el-option>
							</el-select>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">开始时间</span>
							<el-date-picker class="finance-page__filter-date" v-model="startTime" align="right"
								type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
							</el-date-picker>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">截止时间</span>
							<el-date-picker class="finance-page__filter-date" v-model="endTime" align="right"
								type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
							</el-date-picker>
						</div>
						<div class="finance-page__filter-actions">
							<el-button size="mini" type="primary" icon="document" @click="phoneSelect">查询</el-button>
							<el-button size="mini" type="primary" icon="document" @click="cleans2">重置</el-button>
							<el-button size="mini" type="primary" icon="document"
								@click="transferClcik()" :disabled="checkBoxData.length <= 0 || !isAuth('financeList:transfer')">
								批量转账
							</el-button>
							<el-button size="mini" type="warning" icon="document" @click="exportBtn" :disabled="!isAuth('financeList:daochu')">导出Excel</el-button>
						</div>
					</div>
					<span class="finance-page__filter-tip finance-page__filter-tip--warn">
						<i class="el-icon-warning-outline"></i>
						导出提示：导出数据前请进行时间或者状态等筛选，否则导出数据量过多易出现卡顿或系统崩溃
					</span>
					<span class="finance-page__filter-tip">
						<i class="el-icon-document"></i>
						共 {{ totalnum || 0 }} 条提现记录
					</span>
				</div>
			</div>
			<div class="nf-table-card finance-page__table">
			<el-table @selection-change="changeFun" v-loading="tableDataLoading" :data="tableData" class="finance-page__table-inner">
				<el-table-column type="selection">
				</el-table-column>
				<el-table-column fixed prop="id" label="编号" width="80">
				</el-table-column>

				<el-table-column prop="zhifubao" label="支付宝账号" width="150">
					<template slot-scope="scope">
						<span class="finance-page__link"
							@click="updates(scope.row)">{{scope.row.zhifubao ? scope.row.zhifubao : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="zhifubaoName" label="支付宝名称" width="100">
					<template slot-scope="scope">
						<span>{{scope.row.zhifubaoName ? scope.row.zhifubaoName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="cardFront" label="收款二维码" width="150">
					<template slot-scope="scope">
						<div v-if="scope.row.wxImg == null || scope.row.wxImg == ''">
							暂无图片
						</div>
						<div v-if="scope.row.wxImg" style="display:flex;flex-wrap: wrap;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.wxImg" alt="" slot="reference">
								<img style="width: 200px; height: 200px" :src="scope.row.wxImg" alt="">
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号" width="150">
					<template slot-scope="scope">
						<span class="finance-page__link"
							@click="updates(scope.row)">{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="classify" label="提现方式" width="100">
					<template slot-scope="scope">
						<span v-if="scope.row.classify == 1">支付宝</span>
						<span v-else-if="scope.row.classify == 2">微信小程序</span>
						<span v-else-if="scope.row.classify == 3">微信公众号</span>
						<span v-else>暂无</span>
					</template>
				</el-table-column>
				<el-table-column prop="money" label="提现金额" width="100">
				</el-table-column>
				<el-table-column prop="state" label="状态" width="100">
					<template slot-scope="scope">
						<span class="finance-page__link" v-if="scope.row.state == 0">待转账</span>
						<span v-if="scope.row.state == 1">已转账</span>
						<span v-if="scope.row.state == -1">已拒绝</span>
					</template>
				</el-table-column>
				<el-table-column prop="refund" label="拒绝原因" width="220">
				</el-table-column>
				<el-table-column prop="createAt" label="申请时间" width="170">
				</el-table-column>
				<el-table-column prop="outAt" label="转账/拒绝时间" width="180">
				</el-table-column>
				<el-table-column prop="orderNumber" label="转账订单号" width="150">
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('financeList:transfer') || scope.row.state != 0"
							@click="batch(scope.row)">转账
						</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('financeList:refund') || scope.row.state != 0"
							@click="refund(scope.row)">拒绝
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="finance-page__pagination">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="totalnum">
				</el-pagination>
			</div>
			</div>
			<!-- 拒绝弹框 -->
			<el-dialog title="拒绝" :visible.sync="dialogFormVisible" center>
				<el-form :model="form">
					<el-form-item label="拒绝原因：" :label-width="formLabelWidth">
						<el-input v-model="form.content" type="textarea" rows="4" placeholder="请输入拒绝原因"
							style="width:65%;"></el-input>
					</el-form-item>
				</el-form>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible = false">取 消</el-button>
					<el-button type="primary" @click="refundNoticeTo()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tab-pane>
		<!-- <el-tab-pane label="收入统计" name="second">
			<div>
				<el-select v-model="flag" style="width:150px;margin-left: 10px;" @change="animeDat">
					<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
				<el-date-picker style="width: 200px;margin-left: 10px;" v-model="info1.stockDate1" align="right"
					type="datetime" format="yyyy-MM-dd hh:mm:ss" value-format="yyyy-MM-dd hh:mm:ss" placeholder="选择开始时间"
					@change="animeSelect">
				</el-date-picker>
			</div>
			<el-row>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">发布服务支出金额</div>
							<div class="text_color"><span>{{MoneyData.sumPrice ? MoneyData.sumPrice : 0}}</span>元</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">用户收益</div>
							<div class="text_color">
								<span>{{MoneyData.sumMoneyBySend ? MoneyData.sumMoneyBySend : 0}}</span>元</div>
						</div>
					</div>
				</el-col>
				<el-col :span="6" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">平台服务收益</div>
							<div class="text_color">
								<span>{{MoneyData.sumMoneyByProfit ? MoneyData.sumMoneyByProfit  : 0}}</span>元</div>
						</div>
					</div>
				</el-col>
			</el-row>
		</el-tab-pane> -->
		<el-tab-pane label="提现统计" name="third">
			<div class="nf-filter-card finance-page__filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-search"></i>
					<span>筛选条件</span>
				</div>
				<div class="nf-filter-card__body finance-page__filter-body">
					<div class="finance-page__filter-fields">
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">查询维度</span>
							<el-select v-model="flag" class="finance-page__filter-select" @change="animeDat2">
								<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
								</el-option>
							</el-select>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">开始时间</span>
							<el-date-picker class="finance-page__filter-date" v-model="info1.stockDate1" align="right"
								type="date" format="yyyy-MM-dd hh:mm:ss" value-format="yyyy-MM-dd hh:mm:ss" placeholder="选择开始时间"
								@change="animeSelect2">
							</el-date-picker>
						</div>
					</div>
				</div>
			</div>
			<div class="finance-page__kpi-row">
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-money"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">累计提现总金额</div>
						<div class="finance-page__kpi-card__value"><span>{{withdrawData.allMoney}}</span>元</div>
					</div>
				</div>
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-success"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">已提现金额</div>
						<div class="finance-page__kpi-card__value"><span>{{withdrawData.traverseMoney}}</span>元</div>
					</div>
				</div>
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-time"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">待转账金额</div>
						<div class="finance-page__kpi-card__value"><span>{{withdrawData.waitMoney}}</span>元</div>
					</div>
				</div>
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-circle-close"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">已驳回金额</div>
						<div class="finance-page__kpi-card__value"><span>{{withdrawData.refuseMoney}}</span>元</div>
					</div>
				</div>
			</div>
			<div class="finance-page__detail-card">
				<div class="finance-page__detail-card__head">提现次数</div>
				<div class="finance-page__stat-grid">
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">总提现次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.allCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">已提现次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.traverseCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">待转账次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.waitCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">已驳回次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.refuseCount}}</span>笔</div>
					</div>
				</div>
			</div>
			<div class="finance-page__detail-card">
				<div class="finance-page__detail-card__head">支付宝提现</div>
				<div class="finance-page__stat-grid">
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝提现总金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbAllMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝已提现金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbTraverseMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝待提现金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbWaitMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝已驳回金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbRefuseMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝提现总次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbAllCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝已提现次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbTraverseCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝待提现次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbWaitCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝已驳回次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.zfbRefuseCount}}</span>笔</div>
					</div>
				</div>
			</div>
			<div class="finance-page__detail-card">
				<div class="finance-page__detail-card__head">微信提现</div>
				<div class="finance-page__stat-grid">
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信提现总金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxAllMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信已提现金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxTraverseMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信待提现金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxWaitMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信已驳回金额</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxRefuseMoney}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信转账总次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxAllCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信已转账次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxTraverseCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信待转账次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxWaitCount}}</span>笔</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">微信已驳回次数</div>
						<div class="finance-page__stat-tile__value"><span>{{withdrawData.wxRefuseCount}}</span>笔</div>
					</div>
				</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="支付统计" name="sixth">
			<div class="nf-filter-card finance-page__filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-search"></i>
					<span>筛选条件</span>
				</div>
				<div class="nf-filter-card__body finance-page__filter-body">
					<div class="finance-page__filter-fields">
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">查询维度</span>
							<el-select v-model="flag" class="finance-page__filter-select" @change="animeDat3">
								<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
								</el-option>
							</el-select>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">开始时间</span>
							<el-date-picker class="finance-page__filter-date" v-model="info1.stockDate1" align="right"
								type="datetime" format="yyyy-MM-dd hh:mm:ss" value-format="yyyy-MM-dd hh:mm:ss" placeholder="选择开始时间"
								@change="animeSelect3">
							</el-date-picker>
						</div>
					</div>
				</div>
			</div>
			<div class="finance-page__kpi-row">
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-money"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">充值总金额</div>
						<div class="finance-page__kpi-card__value"><span>{{rechgeData.allMoney ? rechgeData.allMoney : 0}}</span>元</div>
					</div>
				</div>
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-chat-dot-round"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">微信公众号充值金额</div>
						<div class="finance-page__kpi-card__value"><span>{{rechgeData.wxOfficial ? rechgeData.wxOfficial : 0}}</span>元</div>
					</div>
				</div>
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-mobile-phone"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">微信小程序充值金额</div>
						<div class="finance-page__kpi-card__value"><span>{{rechgeData.wxCourse ? rechgeData.wxCourse : 0}}</span>元</div>
					</div>
				</div>
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-phone"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">微信app充值金额</div>
						<div class="finance-page__kpi-card__value"><span>{{rechgeData.wxApp ? rechgeData.wxApp : 0}}</span>元</div>
					</div>
				</div>
			</div>
			<div class="finance-page__detail-card">
				<div class="finance-page__detail-card__head">支付宝充值</div>
				<div class="finance-page__stat-grid">
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝App充值金额</div>
						<div class="finance-page__stat-tile__value"><span>{{rechgeData.zfbApp ? rechgeData.zfbApp : 0}}</span>元</div>
					</div>
					<div class="finance-page__stat-tile">
						<div class="finance-page__stat-tile__label">支付宝H5充值金额</div>
						<div class="finance-page__stat-tile__value"><span>{{rechgeData.zfbH5 ? rechgeData.zfbH5 : 0}}</span>元</div>
					</div>
				</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="支付记录" name="fourth">
			<div class="nf-filter-card finance-page__filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-search"></i>
					<span>筛选条件</span>
				</div>
				<div class="nf-filter-card__body finance-page__filter-body">
					<div class="finance-page__filter-fields">
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">状态</span>
							<el-select v-model="state" placeholder="请选择状态" class="finance-page__filter-select" @change="selectTrigger(state)">
								<el-option v-for="item in states" :key="item.value" :label="item.label" :value="item.value">
								</el-option>
							</el-select>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">开始时间</span>
							<el-date-picker class="finance-page__filter-date" v-model="startTime" align="right"
								type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
							</el-date-picker>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">截止时间</span>
							<el-date-picker class="finance-page__filter-date" v-model="endTime" align="right" type="date"
								format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
							</el-date-picker>
						</div>
						<div class="finance-page__filter-actions">
							<el-button size="mini" type="primary" icon="document" @click="timeDate">查询</el-button>
						</div>
					</div>
					<span class="finance-page__filter-tip">
						<i class="el-icon-document"></i>
						共 {{ rechargeData.totalCount || 0 }} 条支付记录
					</span>
				</div>
			</div>
			<div class="nf-table-card finance-page__table">
			<el-table v-loading="tableDataLoading" :data="rechargeData.list" class="finance-page__table-inner">
				<el-table-column fixed prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户名称">
					<template slot-scope="scope">
						<span class="finance-page__link"
							@click="updates(scope.row)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="orderId" label="充值订单号" width="250">
				</el-table-column>
				<el-table-column prop="money" label="充值金额" width="100">
				</el-table-column>
				<el-table-column label="分类" width="120">
					<template slot-scope="scope">
						<span class="finance-page__link" v-if="scope.row.classify == 1">app微信</span>
						<span class="finance-page__link" v-else-if="scope.row.classify == 2">微信公众号</span>
						<span class="finance-page__link" v-else-if="scope.row.classify == 3">微信小程序</span>
						<span class="finance-page__link" v-else-if="scope.row.classify == 4">支付宝</span>
						<span class="finance-page__link" v-else-if="scope.row.classify == 5">支付宝</span>
						<span class="finance-page__link" v-else>暂无</span>
					</template>
				</el-table-column>
				<el-table-column label="状态" width="120">
					<template slot-scope="scope">
						<span class="finance-page__link" v-if="scope.row.state == 0">待充值</span>
						<span class="finance-page__link" v-if="scope.row.state == 1">充值成功</span>
						<span class="finance-page__link" v-if="scope.row.state == 2">充值失败</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="170">
				</el-table-column>
				<el-table-column prop="payTime" label="支付时间" width="170">
				</el-table-column>
			</el-table>
			<div class="finance-page__pagination">
				<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
					:page-sizes="[5, 10, 15]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="rechargeData.totalCount">
				</el-pagination>
			</div>
			</div>
		</el-tab-pane>
		<el-tab-pane label="保证金统计" name="eight">
			<div class="nf-filter-card finance-page__filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-search"></i>
					<span>筛选条件</span>
				</div>
				<div class="nf-filter-card__body finance-page__filter-body">
					<div class="finance-page__filter-fields">
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">查询维度</span>
							<el-select v-model="flag" class="finance-page__filter-select" @change="animeDatB">
								<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
								</el-option>
							</el-select>
						</div>
						<div class="finance-page__filter-item">
							<span class="finance-page__filter-label">开始时间</span>
							<el-date-picker class="finance-page__filter-date" v-model="info1.stockDate1" align="right"
								type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间"
								@change="animeSelect3">
							</el-date-picker>
						</div>
						<div class="finance-page__filter-actions">
							<el-button size="mini" type="primary" icon="document" @click="animeDatB">查询</el-button>
						</div>
					</div>
				</div>
			</div>
			<div class="finance-page__kpi-row finance-page__kpi-row--single">
				<div class="finance-page__kpi-card">
					<div class="finance-page__kpi-card__icon"><i class="el-icon-wallet"></i></div>
					<div class="finance-page__kpi-card__body">
						<div class="finance-page__kpi-card__label">保证金总金额</div>
						<div class="finance-page__kpi-card__value"><span>{{rechgeData.safetyMoney ? rechgeData.safetyMoney : 0}}</span>元</div>
					</div>
				</div>
			</div>
			<div class="nf-table-card finance-page__table">
			<el-table v-loading="tableDataLoading" :data="rechargeData.records" class="finance-page__table-inner">
				<el-table-column fixed prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="userName" label="用户名称">
					<template slot-scope="scope">
						<span class="finance-page__link"
							@click="updates(scope.row)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="标题"></el-table-column>
				<el-table-column prop="content" label="内容"></el-table-column>
				<el-table-column prop="money" label="金额" width="100">
					<template slot-scope="scope">
						<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
						<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
			</el-table>
			<div class="finance-page__pagination">
				<el-pagination @size-change="handleSizeChangeBzj" @current-change="handleCurrentChangeBzj"
					:page-sizes="[5, 10, 15]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="rechargeData.total">
				</el-pagination>
			</div>
			</div>
		</el-tab-pane>
	</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				balance: -1,
				zhifubao: '',
				tkstatus: -1,
				state: -1,
				states: [{
						label: '全部',
						value: -1
					},
					{
						label: '待充值',
						value: 0
					},
					{
						label: '充值成功',
						value: 1
					},
					{
						label: '充值失败',
						value: 2
					}
				],
				zhifubaoName: '',
				content: '',
				startTime: '',
				endTime: '',
				cashId: '',
				type: -1,
				totalnum: 0,
				totalnum2: 0,
				sqxTotal: '',
				userTotal: '',
				taunTotal: '',
				relationId: '',
				sumMoneyByTime: '',
				money: '',
				activeName: 'first',
				formLabelWidth: '200px',
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				tableDataLoading: false,
				tableData: [],
				rechargeData: {},
				rechgeData: {},
				withdrawData: {},
				depositData: [],
				MoneyData: {},
				checkBoxData: [], //多选框选择的值
				flag: 1,
				form: {
					cashId: '',
					content: '',
				},
				form2: {
					id: '',
					money: '',
					createTime: ''
				},
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info1: {
					stockDate1: this.getNowTime1(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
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
				phone:'',
				classify:'',
				classifyStates: [{
						label: '全部',
						value: ''
					},
					{
						label: '支付宝',
						value: 1
					},
					{
						label: '微信公众号',
						value: 3
					},
					{
						label: '微信小程序',
						value: 2
					}
				],
			}
		},
		methods: {
			// 会员详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			// 批量转账
			transferClcik(id) {

				var ids = id ? [id] : this.checkBoxData.map(item => {
					return item.id
				})
				for (var i in ids) {
					this.$http({
						url: this.$http.adornUrl(`cash/alipay/${ids[i]}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'warning'
							})
							return
						}
						if (data.code == 9999) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'error'
							})
							return
						}
					})
				}
			},
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			//转账
			batch(row) {
				if (row.state == 1) {
					this.$message({
						message: '已转账，请勿重复操作！',
						type: 'error',
						duration: 1500
					})
					return
				}
				this.$confirm(`确定转账?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`cash/alipay/${row.id}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: data.msg,
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
						if (data.code == 9999) {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
						if (data.code == 500) {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
					})
				})
			},
			// 拒绝
			refund(row) {
				if (row.state == -1) {
					this.$message({
						message: '已拒绝，请勿重复操作！',
						type: 'error',
						duration: 1500
					})
				} else {
					this.dialogFormVisible = true
					this.form.cashId = row.id
				}
			},
			// 拒绝操作
			refundNoticeTo() {
				if (this.form.content == '') {
					this.$message({
						message: '请输入拒绝原因',
						type: 'error',
						duration: 1500
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl(`cash/refund`),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'cashId':this.form.cashId,
						'content':this.form.content
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}
					if (data.code == 500) {
						this.dialogFormVisible = false
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}
					if (data.code == -100) {
						this.dialogFormVisible = false
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}
				})
			},
			timeDate() {
				this.rechargeSelect()
			},
			// 日期选择
			animeDat(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.incomeSelect()
				}
				if (vanumber === 2) {
					this.flag = 2
					this.incomeSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.incomeSelect()
				}
			},
			// 日期选择2
			animeDat2(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.withdrawSelect()
				}
				if (vanumber === 2) {

					this.flag = 2
					this.withdrawSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.withdrawSelect()
				}
			},
			// 日期选择3
			animeDat3(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.rechSelect()
				}
				if (vanumber === 2) {

					this.flag = 2
					this.rechSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.rechSelect()
				}
			},
			animeSelect() {
				this.incomeSelect()
			},
			animeSelect2() {
				this.withdrawSelect()
			},
			animeSelect3() {
				this.rechSelect()
			},
			//处理默认选中当前日期
			getNowTime1() {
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
			getNowTime2() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() - now.getMonth() //得到月份
				var date = now.getDate() - now.getDate() + 1 //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange1(val) {
				this.limit = val
				this.rechargeSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.rechargeSelect()
			},
			handleSizeChangeBzj(val) {
				this.limit = val
				this.baozhengjinSelect()
			},
			handleCurrentChangeBzj(val) {
				this.page = val
				this.baozhengjinSelect()
			},

			handleClick(tab, event) {
				this.startTime= ''
				this.endTime= ''
				if (tab._props.label == '提现管理') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
				if (tab._props.label == '收入统计') {
					this.flag = 1
					this.incomeSelect()
				}
				if (tab._props.label == '充值统计') {
					this.flag = 1
					this.rechSelect()
				}
				if (tab._props.label == '提现统计') {
					this.flag = 1
					this.withdrawSelect()
				}
				if (tab._props.label == '支付记录') {
					this.page = 1
					this.limit = 10
					this.rechargeSelect()
				}
				if (tab._props.label == '保证金统计') {
					this.page = 1
					this.limit = 10
					this.baozhengjinSelect()
				}
			},
			// 查询
			phoneSelect() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans2() {
				this.zhifubao = ''
				this.zhifubaoName = ''
				this.phone = ''
				this.startTime= ''
				this.endTime= ''
				this.classify = ''
				this.page = 1
				this.dataSelect()
			},
			// 支付宝账号查询
			//     zfbselect () {
			//       if (this.zhifubao == '') {
			//         this.$notify({
			//           title: '提示',
			//           duration: 1800,
			//           message: '请输入支付宝账号',
			//           type: 'error'
			//         })
			//         return
			//       }
			// this.page = 1
			//       this.tableDataLoading = true
			//       this.$http({
			//         url: this.$http.adornUrl('user/selectPayDetails'),
			//         method: 'get',
			//         params: this.$http.adornParams({
			// 	  'page':this.page,
			// 	  'limit':this.limit,
			// 	  'zhifubao':this.zhifubao
			//   })
			//       }).then(({data}) => {
			//         this.tableDataLoading = false
			//         let returnData = data.data
			//        this.tableData = returnData.list
			//        this.totalnum = returnData.totalCount
			//       })
			//     },
			//     // 支付宝名称
			//     qdselect () {
			//       if (this.zhifubaoName == '') {
			//         this.$notify({
			//           title: '提示',
			//           duration: 1800,
			//           message: '请输入渠道账号',
			//           type: 'error'
			//         })
			//         return
			//       }
			//       this.tableDataLoading = true
			//       this.$http({
			//         url: this.$http.adornUrl('user/selectPayDetails'),
			//         method: 'get',
			//         params: this.$http.adornParams({
			// 	  'page':this.page,
			// 	  'limit':this.limit,
			// 	  'zhifubaoName':this.zhifubaoName
			//   })
			//       }).then(({data}) => {
			//         this.tableDataLoading = false
			//         let returnData = data.data
			//         this.tableData = returnData.list
			//         this.totalnum = returnData.totalCount
			//       })
			//     },
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cash/selectAdminHelpProfit'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'zhifubaoName': this.zhifubaoName,
						'zhifubao': this.zhifubao,
						'phone':this.phone,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'classify':this.classify
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData.records
					this.totalnum = returnData.total
				})
			},
			// 收入统计
			incomeSelect() {
				this.$http({
					url: this.$http.adornUrl('statistical/statisticsIncomeMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.MoneyData = returnData
					}
				})
			},
			// 充值统计
			rechSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/payMember'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.rechgeData = returnData
					}
				})
			},
			// 提现统计
			withdrawSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/statisticsCashMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.withdrawData = returnData
				})
			},
			selectTrigger() {
				this.rechargeSelect()
			},
			// 获取充值记录
			rechargeSelect() {
				if (this.endTime == '') {
					this.endTime = this.info2.stockDate2
				}
				if (this.startTime == '') {
					this.startTime = this.info.stockDate
				}
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRecharge'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': this.state,
						'startTime': this.startTime,
						'endTime': this.endTime
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.rechargeData = returnData
					this.totalnum2 = returnData.totalCount
				})
			},
			// 导出
			exportBtn() {
				// if (this.endTime == '') {
				// 	this.endTime = this.info.stockDate
				// }
				// if (this.startTime == '') {
				// 	this.startTime = this.info2.stockDate2
				// }
				// var endTime = this.endTime
				// if (this.endTime != '') {
				// 	endTime = this.endTime + " 23:59:59"
				// }
				this.$http({
					url: this.$http.adornUrl('cash/exportExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'zhifubaoName': this.zhifubaoName,
						'zhifubao': this.zhifubao,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'phone':this.phone,
						'classify':this.classify
					})
				}).then(({
					data
				}) => {
					let blob = new Blob([data], {
						type: 'application/vnd.ms-excel,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
					})
					if (window.navigator.msSaveOrOpenBlob) {
						navigator.msSaveBlob(blob)
					} else {
						let url = window.URL.createObjectURL(blob)
						let elink = document.createElement('a')
						elink.download = '提现列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 保证金统计
			baozhengjinSelect(){
				this.tableDataLoading = true
				// 统计
				this.$http({
					url: this.$http.adornUrl('user/getSafetyMoneyData'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.rechgeData = returnData
					}
				})

				// 记录
				this.$http({
					url: this.$http.adornUrl('userMoney/getBondDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.rechargeData = returnData
					this.totalnum2 = returnData.totalCount
				})
			},
			animeDatB(){
				this.page = 1
				this.baozhengjinSelect()
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.finance-page {
	min-height: 0;
}

.finance-page__hero {
	margin-bottom: 12px;
}

.finance-page__filter {
	margin-bottom: 12px;
}

.finance-page__filter-body {
	display: flex;
	flex-direction: column;
	gap: 12px;
}

.finance-page__filter-fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.finance-page__filter-item {
	display: inline-flex;
	align-items: center;
	gap: 8px;
}

.finance-page__filter-label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
}

.finance-page__filter-input-wrap {
	position: relative;
	display: inline-flex;
	align-items: center;
}

.finance-page__filter-input {
	width: 200px;
}

.finance-page__filter-search {
	position: absolute;
	right: 8px;
	top: 50%;
	transform: translateY(-50%);
	cursor: pointer;
	display: inline-flex;
	align-items: center;
}

.finance-page__filter-select {
	width: 150px;
}

.finance-page__filter-date {
	width: 160px;
}

.finance-page__filter-actions {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	flex-wrap: wrap;
}

.finance-page__filter-tip {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	font-size: 13px;
	color: #909399;
}

.finance-page__filter-tip i {
	font-size: 15px;
	color: #02c87d;
}

.finance-page__filter-tip--warn {
	color: #e6a23c;
}

.finance-page__filter-tip--warn i {
	color: #e6a23c;
}

.finance-page__tabs {
	margin-bottom: 0;
}

.finance-page__tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.finance-page__tabs >>> .el-tabs__nav-wrap::after {
	background-color: #e8eaed;
}

.finance-page__tabs >>> .el-tabs__item {
	height: 40px;
	line-height: 40px;
	font-size: 13px;
	color: #606266;
}

.finance-page__tabs >>> .el-tabs__item.is-active {
	color: #02c87d;
}

.finance-page__tabs >>> .el-tabs__active-bar {
	background-color: #02c87d;
}

.finance-page__tabs >>> .el-tabs__content {
	padding-top: 12px;
}

.finance-page__table {
	padding: 0;
	margin-bottom: 0;
	overflow: hidden;
}

.finance-page__table-inner {
	width: 100%;
}

.finance-page__table >>> .el-table__header-wrapper th {
	background: #f7f8fa;
	color: #303133;
	font-weight: 500;
}

.finance-page__table >>> .el-table td,
.finance-page__table >>> .el-table th {
	border-color: #e8eaed;
}

.finance-page__table >>> .el-table::before {
	display: none;
}

.finance-page__table >>> .el-table__body tr:hover > td {
	background-color: #fafbfc;
}

.finance-page__link {
	color: #02c87d;
	cursor: pointer;
}

.finance-page__pagination {
	display: flex;
	justify-content: center;
	padding: 12px 16px;
	border-top: 1px solid #e8eaed;
}

.finance-page__kpi-row {
	display: grid;
	grid-template-columns: repeat(4, 1fr);
	gap: 12px;
	margin-bottom: 12px;
}

.finance-page__kpi-row--single {
	grid-template-columns: repeat(4, 1fr);
}

.finance-page__kpi-card {
	display: flex;
	align-items: center;
	gap: 12px;
	padding: 16px;
	background: #fff;
	border: 1px solid #e8eaed;
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
}

.finance-page__kpi-card__icon {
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

.finance-page__kpi-card__body {
	min-width: 0;
}

.finance-page__kpi-card__label {
	font-size: 13px;
	color: #909399;
	margin-bottom: 4px;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.finance-page__kpi-card__value {
	font-size: 14px;
	color: #303133;
}

.finance-page__kpi-card__value span {
	font-size: 22px;
	font-weight: 600;
	color: #02c87d;
	margin-right: 4px;
}

.finance-page__detail-card {
	background: #fff;
	border: 1px solid #e8eaed;
	border-radius: 8px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
	margin-bottom: 12px;
	padding: 16px;
}

.finance-page__detail-card__head {
	font-size: 14px;
	font-weight: 500;
	color: #1a2433;
	margin-bottom: 12px;
	padding-bottom: 8px;
	border-bottom: 1px solid #e8eaed;
}

.finance-page__stat-grid {
	display: grid;
	grid-template-columns: repeat(2, 1fr);
	gap: 12px;
}

.finance-page__stat-tile {
	padding: 12px 16px;
	background: #f7f8fa;
	border: 1px solid #e8eaed;
	border-radius: 6px;
}

.finance-page__stat-tile__label {
	font-size: 13px;
	color: #303133;
	margin-bottom: 8px;
}

.finance-page__stat-tile__value {
	font-size: 14px;
	color: #303133;
}

.finance-page__stat-tile__value span {
	font-size: 20px;
	font-weight: 600;
	color: #02c87d;
	margin-right: 4px;
}

@media (max-width: 1200px) {
	.finance-page__kpi-row,
	.finance-page__kpi-row--single {
		grid-template-columns: repeat(2, 1fr);
	}
}

@media (max-width: 768px) {
	.finance-page__filter-fields {
		flex-direction: column;
		align-items: flex-start;
	}

	.finance-page__filter-input,
	.finance-page__filter-select,
	.finance-page__filter-date {
		width: 100%;
		min-width: 0;
	}

	.finance-page__kpi-row,
	.finance-page__kpi-row--single {
		grid-template-columns: 1fr;
	}

	.finance-page__stat-grid {
		grid-template-columns: 1fr;
	}

	.finance-page__pagination {
		padding: 12px;
		overflow-x: auto;
	}
}
</style>
