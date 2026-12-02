import Vue from 'vue'
import Vuex from 'vuex'
Vue.use(Vuex)

const store = new Vuex.Store({
	state: {
		list: [{
			// // pagePath(需以"/"开头)属性即可
			iconPath: "/static/tabbar/index.png",
			selectedIconPath: "/static/tabbar/index_.png",
			text: '首页',
			midButton: false,
			pagePath: '/pages/index/index', // 1.5.6新增，路径需要以"/"开头
		}, {
			iconPath: "/static/tabbar/dt.png",
			selectedIconPath: "/static/tabbar/dt_.png",
			text: '动态',
			midButton: false,
			pagePath: '/pages/dongtai/index', // 1.5.6新增，路径需要以"/"开头
		}, {
			iconPath: "/static/tabbar/renwu.png",
			selectedIconPath: "/static/tabbar/renwu.png",
			text: '发布',
			midButton: true,
			pagePath: '/pages/renwu/index', // 1.5.6新增，路径需要以"/"开头
		}, {
			iconPath: "/static/tabbar/order.png",
			selectedIconPath: "/static/tabbar/order_.png",
			text: '订单',
			midButton: false,
			pagePath: '/pages/order/index', // 1.5.6新增，路径需要以"/"开头
		}, {
			count: 0,
			iconPath: "/static/tabbar/my.png",
			selectedIconPath: "/static/tabbar/my_.png",
			text: '我的',
			midButton: false,
			pagePath: '/pages/my/index', // 1.5.6新增，路径需要以"/"开头
		}]
	},
	mutations: {
		setTagNum(val, num) {
			// alert(1)
			val.list[4].count = num
		},
	}
})

export default store