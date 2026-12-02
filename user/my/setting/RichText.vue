<template>
	<view class="">
		<view class="helpCon" v-html="content"></view>
	</view>
</template>

<script>
	export default {
	    data() {
	        return {
				content:''
			}
	    },
		onLoad() {
			this.getGuize();
		},
	    methods: {
			getGuize(){
				// 公司介绍	658
				this.$Request.getT('/app/common/type/658').then(res =>{
					if(res.code === 0){
						
						uni.setNavigationBarTitle({
							title: res.data.min
						})
						this.content = res.data.value.replace(new RegExp("img","g"),'img style="width:100%;height:auto;"')
						
					}
				});
			}
		}
	}
</script>

<style>
	page {
		background: #FFFFFF;
	}
	.helpCon {
		font-size: 30rpx;
		margin: 30rpx 30rpx 50rpx;
		color: #000;
		line-height: 2em;
	}
</style>
