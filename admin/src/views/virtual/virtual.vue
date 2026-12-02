<template>
  <div class="virtual-page">
    <div class="nf-page-hero virtual-page__hero">
      <span class="nf-page-hero__badge">虚拟商品</span>
      <h2 class="nf-page-hero__title">虚拟商品管理</h2>
      <p class="nf-page-hero__desc">管理虚拟商品库存与卡密，支持按标题筛选、补货与编辑</p>
      <div class="nf-page-hero__bar"></div>
    </div>

    <div class="nf-filter-card virtual-page__filter">
      <div class="nf-filter-card__head">
        <i class="el-icon-search"></i>
        <span>筛选条件</span>
      </div>
      <div class="nf-filter-card__body virtual-page__filter-body">
        <div class="virtual-page__filter-fields">
          <div class="virtual-page__filter-item">
            <span class="virtual-page__filter-label">商品标题</span>
            <el-input class="virtual-page__filter-input" @keydown.enter.native="select" clearable placeholder="请输入商品标题" v-model="title"></el-input>
          </div>
          <div class="virtual-page__filter-actions">
            <el-button size="mini" type="primary" icon="document" @click="select">查询</el-button>
            <el-button size="mini" type="primary" icon="document" @click="cleans">重置</el-button>
            <el-button size="mini" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
          </div>
        </div>
        <span class="virtual-page__filter-tip">
          <i class="el-icon-document"></i>
          共 {{ tableData.totalElements || 0 }} 条虚拟商品
        </span>
      </div>
    </div>

    <div class="nf-table-card virtual-page__table">
      <el-table
        v-loading="tableDataLoading"
        :data="tableData.content"
        class="virtual-page__table-inner">
        <el-table-column
          prop="id"
          label="编号"
          width="80">
        </el-table-column>
        <el-table-column
          prop="coverImg"
          label="商品图片">
          <template slot-scope="scope">
            <img :src="scope.row.coverImg" alt="" width="60" height="60" class="virtual-page__thumb">
          </template>
        </el-table-column>
        <el-table-column
          prop="title"
          label="商品标题"
          width="200">
        </el-table-column>
        <el-table-column
          prop="originalPrice"
          label="商品原价">
        </el-table-column>
        <el-table-column
          prop="price"
          label="商品价格">
        </el-table-column>
        <el-table-column
          prop="memberPrice"
          label="会员价格">
        </el-table-column>
        <el-table-column
          prop="virtualSum"
          label="虚拟商品总数">
        </el-table-column>
        <el-table-column
          prop="virtualCount"
          label="虚拟商品库存">
        </el-table-column>
        <el-table-column
          fixed="right"
          label="操作"
          width="150">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              :disabled="!isAuth('virtual:replen')"
              @click="program(scope.row)">补货
            </el-button>
            <el-button
              size="mini"
              type="primary"
              @click="compile(scope.row)">编辑
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="virtual-page__pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :page-sizes="[10, 15, 20, 25]"
          :page-size="size"
          :current-page="page"
          layout="total,sizes, prev, pager, next"
          :total="tableData.totalElements">
        </el-pagination>
      </div>
    </div>

    <!-- 补货 -->
    <el-dialog title="补货" :visible.sync="dialogFormVisible" center>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;">卡密链接：</span>
        <el-input style="width:60%;" v-model="linkUrl" placeholder="请输入卡密链接"></el-input>
      </div>
      <div style="margin-bottom: 10px;">
        <span style="width: 200px;display: inline-block;text-align: right;position: relative;top: -110px;">卡密内容：</span>
        <el-input style="width:60%;" v-model="content" type="textarea" :rows="6"  placeholder="请输入卡密内容"></el-input>
        <p style="font-size: 13px;color: #999999;padding-left: 200px;margin-top: 5px;">*可以批量新增，每行一个，可以智能去重</p>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="programNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
	export default {
        data() {
          return {
          size:10,
          page:1,
          title:'',
		  title1:'',
          linkUrl:'',
          content:'',
          goodsId:'',
          coverImg:'',
          type:'',
          status:0,
          formLabelWidth:'200px',
          tableDataLoading:false,
          dialogFormVisible:false,
          tableData:[],
        }
      },
      methods: {
        handleSizeChange(val) {
          this.size = val;
          this.shopSelect()
        },
        handleCurrentChange(val) {
          this.page = val;
          this.shopSelect()
        },
        //搜索
        select(){
           this.shopSelect()
        },
        // 重置
        cleans(){
          this.title = ''
          this.status = 0
          this.shopSelect()
        },
        // 刷新
        refresh(){
          this.shopSelect()
        },
        // 编辑
        compile(rows){
           this.$router.push({path: '/virtualAmend', query: {goodsId: rows.id}});
        },
        // 补货弹框
        program(row){
          this.dialogFormVisible = true
          this.title1 = row.title
          this.coverImg = row.coverImg
          this.goodsId = row.id
        },
        // 补货
        programNoticeTo(){
            let content = this.content.replace(/\r\n/g, ',').replace(/\n/g, ',').replace(/\s/g, ',')
			let cont = content.split(',')
			cont  = [...new Set(cont)]
			this.content = cont.join(',')
			if (this.linkUrl == '') {
              this.$notify({
                  title: '提示',
                  duration: 1800,
                  message: '请输入卡密链接',
                  type: 'warning'
              });
              return
          }
          if (this.content == '') {
              this.$notify({
                  title: '提示',
                  duration: 1800,
                  message: '请输入卡密内容',
                  type: 'warning'
              });
              return
          }
          this.$http({
            url: this.$http.adornUrl('/selfGoodsVirtual/save'),
            method: 'post',
            data: this.$http.adornData({
            'title':this.title1,
            'content':this.content,
            'linkUrl':this.linkUrl,
            'goodsId':this.goodsId,
            'coverImg':this.coverImg,
            })
          }).then(({data}) => {
			  if(data.status==0){
				this.dialogFormVisible = false
				this.$message({
					message: data.data,
					type: 'success',
					duration: 3500,
					onClose: () => {
					 this.linkUrl = ''
					 this.content = ''	
					 this.shopSelect()
					}
				})  
			  }else{
				this.$message({
					message: data.data,
					type: 'error',
					duration: 3500,
					onClose: () => {
						this.linkUrl = ''
						this.content = ''
						this.shopSelect()
					}
				})  
			  }
           
          })
        },
        // 获取商品数据
        shopSelect () {
         let page = this.page-1
          let status = 0
          this.tableDataLoading = true
          this.$http({
           url: this.$http.adornUrl('/goods/goodsList'),
           method: 'get',
           params: this.$http.adornParams({
            'page':page,
            'size':this.size,
            'title':this.title,
            'type':this.type,
            'isExpress':2,
            'status':status
           })
          }).then(({data}) => {
            this.tableDataLoading = false
            let returnData = data.data;
            this.tableData = returnData
          })
        },
      },
      mounted() {
        this.shopSelect()
      }
	  };
</script>

<style scoped>
.virtual-page {
  min-height: 0;
  overflow-x: hidden;
}

.virtual-page__hero {
  margin-bottom: 12px;
}

.virtual-page__filter {
  margin-bottom: 12px;
}

.virtual-page__filter-body {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.virtual-page__filter-fields {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px 16px;
}

.virtual-page__filter-item {
  display: inline-flex;
  align-items: center;
  gap: 8px;
}

.virtual-page__filter-label {
  flex-shrink: 0;
  font-size: 13px;
  color: #606266;
}

.virtual-page__filter-input {
  width: 180px;
}

.virtual-page__filter-actions {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}

.virtual-page__filter-tip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #909399;
}

.virtual-page__filter-tip i {
  font-size: 15px;
  color: #02c87d;
}

.virtual-page__table {
  padding: 16px;
  margin-bottom: 0;
  overflow: hidden;
}

.virtual-page__table-inner {
  width: 100%;
}

.virtual-page__table >>> .el-table__header-wrapper th {
  background: #f7f8fa;
  color: #303133;
  font-weight: 500;
}

.virtual-page__table >>> .el-table td,
.virtual-page__table >>> .el-table th {
  border-color: #e8eaed;
}

.virtual-page__table >>> .el-table::before {
  display: none;
}

.virtual-page__table >>> .el-table__body tr:hover > td {
  background-color: #fafbfc;
}

.virtual-page__thumb {
  border-radius: 6px;
  vertical-align: middle;
}

.virtual-page__pagination {
  display: flex;
  justify-content: center;
  padding: 12px 0 0;
  border-top: 1px solid #e8eaed;
  margin-top: 12px;
}

@media (max-width: 768px) {
  .virtual-page__table {
    padding: 12px;
  }

  .virtual-page__filter-fields {
    flex-direction: column;
    align-items: flex-start;
  }

  .virtual-page__filter-input {
    width: 100%;
  }

  .virtual-page__pagination {
    overflow-x: auto;
  }
}
</style>
