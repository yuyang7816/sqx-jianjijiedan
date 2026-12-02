<template>
  <div class="vp-page">
    <div class="nf-page-hero vp-page__hero">
      <span class="nf-page-hero__badge">会员特权</span>
      <h2 class="nf-page-hero__title">会员特权</h2>
      <p class="nf-page-hero__desc">管理会员特权展示项，支持图片、名称、副标题与排序配置</p>
      <div class="nf-page-hero__bar"></div>
    </div>

    <div class="nf-filter-card vp-page__filter">
      <div class="nf-filter-card__head">
        <i class="el-icon-star-on"></i>
        <span>特权管理</span>
      </div>
      <div class="nf-filter-card__body vp-page__filter-body">
        <span class="vp-page__filter-tip">
          <i class="el-icon-document"></i>
          共 {{ tableData.totalCount || 0 }} 条特权记录
        </span>
        <div class="vp-page__filter-actions">
          <el-button size="mini" type="primary" icon="el-icon-refresh" @click="notice">刷新</el-button>
          <el-button size="mini" type="primary" icon="document" :disabled="!isAuth('bannerList:add')" @click="addNotice">添加会员特权</el-button>
        </div>
      </div>
    </div>

    <div class="nf-table-card vp-page__table">
      <el-table v-loading="tableDataLoading" :data="tableData.list" class="vp-page__table-inner">
        <el-table-column fixed prop="memberId" label="编号" width="50">
        </el-table-column>
        <el-table-column prop="memberImg" label="图片">
          <template slot-scope="scope">
            <img :src="scope.row.memberImg" width="60" height="60" class="vp-page__thumb" />
          </template>
        </el-table-column>
        <el-table-column prop="memberName" label="特权名称">
        </el-table-column>
        <el-table-column prop="content" label="副标题">
        </el-table-column>
        <el-table-column prop="sort" label="排序">
        </el-table-column>
        <el-table-column label="操作" width="180">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" :disabled="!isAuth('bannerList:update')"
              @click="amendBanner(scope.$index, scope.row)">修改
            </el-button>
            <el-button size="mini" type="danger" :disabled="!isAuth('bannerList:delete')" @click="deletes(scope.row)">删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="vp-page__pagination">
        <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
          :page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page" layout="total,sizes, prev, pager, next,jumper"
          :total="tableData.totalCount">
        </el-pagination>
      </div>
    </div>

    <el-dialog :title="title" :visible.sync="dialogFormVisible" center>
    	<div style="margin-bottom: 10px;display: flex;">
    		<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
    		<div style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
    			<el-upload
    				class="avatar-uploader"
    				v-model="memberImg"
    				:action="$http.adornUrl('alioss/upload')"
    				:show-file-list="false"
    				:on-success="handleAvatarSuccess"
    				>
    				<img v-if="memberImg" :src="memberImg" class="avatar" style="border-radius: 6px;width: 148px;height: 148px;"/>
    				<i v-else class="el-icon-plus avatar-uploader-icon"></i>
    			</el-upload>
    		</div>
    	</div>
    	<div style="margin-bottom: 10px;">
    		<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
    		<el-input style="width:50%;" v-model="memberName" placeholder="请输入名称"></el-input>
    	</div>
		<div style="margin-bottom: 10px;">
			<span style="width: 200px;display: inline-block;text-align: right;">副标题：</span>
			<el-input style="width:50%;" v-model="content" placeholder="请输入副标题"></el-input>
		</div>
		
      <div style="margin-bottom: 10px;">
      	<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
      	<el-input style="width:50%;" v-model="sort" placeholder="请输入排序" onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="addNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        page:1,
        limit:10,
        tableDataLoading: true,
        dialogFormVisible:false,
        tableData: [],
        memberName:'',
		content:'',
        memberImg:'',
        memberId:'',
        sort:'',
        title:'添加'
      }
    },
    methods: {
			notice(){
				this.page = 1
				this.dataSelect()
			},
      // 获取数据列表
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('member/selectMemberPage'),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.page,
            'limit': this.limit
          })
        }).then(({
          data
        }) => {
          if (data && data.code === 0) {
            console.log('会员列表',data)
            this.tableDataLoading = false
            let returnData = data.data;
            this.tableData = returnData;
          }

        })
      },
      //上传成功
      handleAvatarSuccess(file) {
      	this.memberImg= file.data
      },
      addNotice(){
		  this.memberImg = ''
		  	this.memberId = ''
		  	this.memberName=''
		  	this.sort = ''
		  	this.content = ''
		  this.title ='添加'
      	this.dialogFormVisible = true
      },
      handleCurrentChange(val){
        this.page = val
        this.dataSelect()
      },
      handleSizeChange(val){
        this.limit = val
        this.dataSelect()
      },
      // 添加banner图
      addNoticeTo(){
      	if (this.memberImg == '') {
      	    this.$notify({
      	        title: '提示',
      	        duration: 1800,
      	        message: '请上传图片',
      	        type: 'warning'
      	    });
      	    return
      	}
      	if (this.memberName == '') {
      	    this.$notify({
      	        title: '提示',
      	        duration: 1800,
      	        message: '请输入名称',
      	        type: 'warning'
      	    });
      	    return
      	}
		if (this.content == '') {
		    this.$notify({
		        title: '提示',
		        duration: 1800,
		        message: '请输入副标题',
		        type: 'warning'
		    });
		    return
		}
		
      	this.classify = 1
        if(this.title=='添加'){
          var url = 'member/insertMember'
        }else{
          var url = 'member/updateMember'
        }
      	this.$http({
      		url: this.$http.adornUrl(url),
      		method: 'post',
      		data: this.$http.adornData({
      			'memberImg':this.memberImg,
      			'memberId':this.memberId,
      			'memberName':this.memberName,
      			'sort':this.sort,
				'content':this.content
      		})
      	}).then(({data}) => {
			if(data.code==0){
				this.dialogFormVisible = false
				this.$message({
				  message: '操作成功',
				  type: 'success',
				  duration: 1500,
				  onClose: () => {
				  
				  this.dataSelect()
				  }
				})
			}else{
				this.$message({
				  message: data.msg,
				  type: 'warning',
				  duration: 1500,
				  onClose: () => {
				  }
				})
			}
      		
      	})
      },
      // 修改
      amendBanner(index,rows,a){
      	if(a==1){
      		this.pl = 1
      	}else{
      		this.pl = 0
      	}
      	this.dialogFormVisible = true
      	this.id = rows.id
      	this.memberImg = rows.memberImg
      	this.memberId = rows.memberId
      	this.sort = rows.sort
      	this.memberName = rows.memberName
		this.content = rows.content
        this.title = '修改'
      },
     
      //删除一级
      deletes(row) {
        let delid = row.memberId
        this.$confirm(`确定删除此条信息?`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$http({
            url: this.$http.adornUrl(`member/deleteMemberById/?memberId=${delid}`),
            method: 'post',
            data: this.$http.adornData({})
          }).then(({
            data
          }) => {
            this.$message({
              message: '删除成功',
              type: 'success',
              duration: 1500,
              onClose: () => {
                this.dataSelect()
              }
            })
          })
        }).catch(() => {})
      },
    },
    mounted() {
      this.dataSelect()
    }
  }
</script>

<style scoped>
.vp-page {
  min-height: 0;
  overflow-x: hidden;
}

.vp-page__hero {
  margin-bottom: 12px;
}

.vp-page__filter {
  margin-bottom: 12px;
}

.vp-page__filter-body {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 12px;
}

.vp-page__filter-tip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #909399;
}

.vp-page__filter-tip i {
  font-size: 15px;
  color: #02c87d;
}

.vp-page__filter-actions {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.vp-page__table {
  padding: 16px;
  margin-bottom: 0;
  overflow: hidden;
}

.vp-page__table-inner {
  width: 100%;
}

.vp-page__table >>> .el-table__header-wrapper th {
  background: #f7f8fa;
  color: #303133;
  font-weight: 500;
}

.vp-page__table >>> .el-table td,
.vp-page__table >>> .el-table th {
  border-color: #e8eaed;
}

.vp-page__table >>> .el-table::before {
  display: none;
}

.vp-page__table >>> .el-table__body tr:hover > td {
  background-color: #fafbfc;
}

.vp-page__thumb {
  border-radius: 6px;
  vertical-align: middle;
}

.vp-page__pagination {
  display: flex;
  justify-content: center;
  padding: 12px 0 0;
  border-top: 1px solid #e8eaed;
  margin-top: 12px;
}

@media (max-width: 768px) {
  .vp-page__table {
    padding: 12px;
  }

  .vp-page__filter-body {
    flex-direction: column;
    align-items: flex-start;
  }

  .vp-page__pagination {
    overflow-x: auto;
  }
}
</style>
