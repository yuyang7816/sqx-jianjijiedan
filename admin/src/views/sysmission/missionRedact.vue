<template>
  <div class="mr-page">
    <div class="nf-page-hero mr-page__hero">
      <span class="nf-page-hero__badge">服务管理</span>
      <h2 class="nf-page-hero__title">修改服务</h2>
      <p class="nf-page-hero__desc">编辑服务标题、分类、幸运值、标题图片与服务内容</p>
      <div class="nf-page-hero__bar"></div>
    </div>

    <div class="nf-filter-card mr-page__form">
      <div class="nf-filter-card__head">
        <i class="el-icon-edit-outline"></i>
        <span>基本信息</span>
      </div>
      <div class="nf-filter-card__body mr-page__form-body">
        <div class="mr-page__form-row">
          <span class="mr-page__field-label">服务标题：</span>
          <el-input v-model="title" class="mr-page__field-input" autosize></el-input>
        </div>
        <div class="mr-page__form-row">
          <span class="mr-page__field-label">服务分类：</span>
          <el-select v-model="classifyId" placeholder="请选择服务分类" class="mr-page__field-input">
            <el-option v-for="(item,index) in artiCletypes" :key="item.index" :label="item.classifyName" :value="item.id">
            </el-option>
          </el-select>
        </div>
        <div class="mr-page__form-row">
          <span class="mr-page__field-label">幸运值：</span>
          <el-input class="mr-page__field-input" type="number" v-model="luckyValue" autosize></el-input>
        </div>
        <div class="mr-page__upload-row">
          <span class="mr-page__field-label">标题图片：</span>
          <div class="mr-page__upload-box">
            <el-upload
              v-model="titlePicture"
              :class="{hide:hideUpload}"
              :action="$http.adornUrl('alioss/upload')"
              :limit=1
              :on-success="handleUploadSuccess"
              list-type="picture-card"
              :on-remove="handleRemove"
              :on-change="handleChange"
            >
              <img v-if="titlePicture" :src="titlePicture" class="avatar mr-page__cover-img" />
              <i v-else class="el-icon-plus"></i>
            </el-upload>
          </div>
        </div>
      </div>
    </div>

    <div class="nf-table-card mr-page__editor-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-document"></i>
        <span>服务内容</span>
      </div>
      <div class="mr-page__editor-wrap tinymce-content">
        <textarea id="tinymceId" :value="content" class="tinymce-textarea"/>
      </div>
    </div>

    <div class="mr-page__actions">
      <el-button type="primary" icon="document" @click="artiReleass">修改服务</el-button>
    </div>
  </div>
</template>

<script>
    import load from './tinymce-components/dynamicLoadScript'
    import toolbar from './tinymce-components/toolbar'
    import plugins from './tinymce-components/plugins'

    const tinymceCDN = 'https://cdn.jsdelivr.net/npm/tinymce-all-in-one@4.9.3/tinymce.min.js'

    export default {
        name: 'Tinymce',
        data() {
            return {
                classifyId: '',
                title: '',
                luckyValue: '',
				titlePicture:'',
				isShow: false,
				hideUpload: false,
				limit:1,
				userId:'',
				id:'',
                hasChange: false,
                hasInit: false,
                tinymceId: 'tinymceId',
                height: 235,
                toolbar: [],
                menubar: 'file edit insert view format table',
                languageTypeList: {
                    'en': 'en',
                    'zh': 'zh_CN'
                },
				artiCletypes: [],
                // 富文本内容
                content: ''
            }
        },
        watch: {
            content(val) {
                if (!this.hasChange && this.hasInit) {
                    this.$nextTick(() => window.tinymce.get(this.tinymceId).setContent(val || ''))
                }
            }
        },
        methods: {
			handleChange(file, fileList){
				this.hideUpload = fileList.length >= this.limit;
			},
			handleRemove(file, fileList) {
				this.hideUpload = fileList.length >= this.limit;
			},
			//上传成功
			handleUploadSuccess(file,fileList) {
			  this.titlePicture= file.data
			},
			// 修改服务
			artiReleass(){
				if (this.title == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请输入服务标题',
				        type: 'warning'
				    });
				    return
				}
				if (this.classifyId == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请选择服务分类',
				        type: 'warning'
				    });
				    return
				}
				if (this.luckyValue == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请选择服务幸运值',
				        type: 'warning'
				    });
				    return
				}
				if (this.content == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请选择服务内容',
				        type: 'warning'
				    });
				    return
				}
				let id = this.$route.query.id
				this.$http({
				  url: this.$http.adornUrl('helpTaskPlatform/updateHelpTaskPlatform'),
				  method: 'post',
				  data: this.$http.adornData({
					 'id':id,
				    'title':this.title,
					'state':this.state,
				    'classifyId':this.classifyId,
				    'content':this.content,
				    'luckyValue':this.luckyValue,
				    'titlePicture':this.titlePicture,
					'createTime' : this.createTime
				  })
				}).then(({data}) => {
					this.dialogFormVisible = false
				    this.$message({
				      message: '修改成功',
				      type: 'success',
				      duration: 1500,
				      onClose: () => {
				        this.$router.push({path: '/missionsye'});
				      }
				    })
				})
			},
            init() {
                load(tinymceCDN, (err) => {
                    if (err) {
                        this.$message.error(err.message)
                        return
                    }
                    this.initTinymce()
                })
				let id = this.$route.query.id
				this.$http({
					url: this.$http.adornUrl('helpTaskPlatform/selectHelpTaskPlatformById'),
					method: 'get',
					params: this.$http.adornParams({
						'id':id
					})
				}).then(({data}) => {
					let returnData = data.data;
					this.title = returnData.title
					this.classifyId = returnData.classifyId
					this.title = returnData.title
					this.state = returnData.state
					this.content = returnData.content
					this.titlePicture = returnData.titlePicture
					this.luckyValue = returnData.luckyValue
					this.createTime = returnData.createTime
				})
            },

            initTinymce() {
                const _this = this
                window.tinymce.init({
                    selector: `#${this.tinymceId}`,
                    images_upload_handler: function (blobInfo, success, failure) {
                        var xhr, formData;

                        xhr = new XMLHttpRequest();
                        xhr.withCredentials = false;
                        xhr.open('POST', this.$http.adornUrl('alioss/upload'));
                        xhr.onload = function () {
                            var json;

                            if (xhr.status != 200) {
                                failure('HTTP Error: ' + xhr.status);
                                return;
                            }
                            json = xhr.responseText;
                            if (json == "" || json == null) {
                                failure('Invalid JSON: ' + xhr.responseText);
                                return;
                            }
                            success(json);
                        };
                        formData = new FormData();
                        formData.append('file', blobInfo.blob(), blobInfo.filename());
                        xhr.send(formData);
                    },
                    language: this.languageTypeList['zh'],
                    height: this.height,
                    body_class: 'panel-body ',
                    object_resizing: false,
                    toolbar: this.toolbar.length > 0 ? this.toolbar : toolbar,
                    plugins,
                    menubar: this.menubar,
                    end_container_on_empty_block: true,
                    powerpaste_word_import: 'clean',
                    code_dialog_height: 450,
                    code_dialog_width: 1000,
                    advlist_bullet_styles: 'square',
                    advlist_number_styles: 'default',
                    imagetools_cors_hosts: ['www.tinymce.com', 'codepen.io'],
                    default_link_target: '_blank',
                    link_title: false,
                    // Image
                    imagetools_toolbar: 'rotateleft rotateright | flipv fliph | editimage imageoptions',
                    nonbreaking_force_tab: true, // inserting nonbreaking space &nbsp; need Nonbreaking Space Plugin
                    init_instance_callback: editor => {
                        if (_this.content) {
                            editor.setContent(_this.content)
                        }
                        _this.hasInit = true
                        editor.on('NodeChange Change KeyUp SetContent', () => {
                            this.hasChange = true
                            this.content = editor.getContent()
                        })
                    },
                    setup(editor) {
                        editor.on('FullscreenStateChanged', (e) => {
                            _this.fullscreen = e.state
                        })
                    }
                })
            },
            destroyTinymce() {
                const tinymce = window.tinymce.get(this.tinymceId)
                if (this.fullscreen) {
                    tinymce.execCommand('mceFullScreen')
                }
                if (tinymce) {
                    tinymce.destroy()
                }
            },
			// 获取分类
			classifySelect () {
			  this.tableDataLoading = true
			  this.$http({
				url: this.$http.adornUrl('platformClassify/selectClassifyList'),
				method: 'get',
				params: this.$http.adornParams({
				})
			  }).then(({data}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.artiCletypes = returnData
			  })
			},
        },
        mounted() {
            this.init()
			this.classifySelect()
        },
        beforeDestroy() {
            this.destroyTinymce()
        },
        activated() {
            if (window.tinymce) {
                this.initTinymce()
            }
        },
        deactivated() {
            this.destroyTinymce()
        }
    }
</script>

<style scoped>
.mr-page {
  min-height: 0;
  padding-bottom: 16px;
}

.mr-page__hero {
  margin-bottom: 12px;
}

.mr-page__form {
  margin-bottom: 12px;
}

.mr-page__form-body {
  padding-top: 4px;
}

.mr-page__form-row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  margin-bottom: 12px;
  gap: 8px;
}

.mr-page__field-label {
  display: inline-block;
  flex-shrink: 0;
  width: 120px;
  text-align: right;
  font-size: 14px;
  color: #606266;
  line-height: 32px;
}

.mr-page__field-input {
  width: 280px;
  min-width: 200px;
}

.mr-page__upload-row {
  display: flex;
  align-items: flex-start;
  margin-top: 4px;
  gap: 8px;
}

.mr-page__upload-box {
  flex: 1;
  min-width: 0;
}

.mr-page__cover-img {
  width: 100%;
  height: 100%;
  border-radius: 6px;
  object-fit: cover;
}

.mr-page__editor-card {
  padding: 16px;
  margin-bottom: 12px;
}

.mr-page__editor-wrap {
  position: relative;
  line-height: normal;
}

.mr-page__editor-wrap >>> .mce-fullscreen {
  z-index: 10000;
}

.mr-page__actions {
  display: flex;
  justify-content: center;
  padding-top: 8px;
}

.tinymce-textarea {
  visibility: hidden;
  z-index: -1;
}

.mr-page__upload-box >>> .hide .el-upload--picture-card {
  display: none;
}

@media (max-width: 768px) {
  .mr-page__field-label {
    width: 100%;
    text-align: left;
  }

  .mr-page__field-input {
    width: 100%;
  }

  .mr-page__upload-row {
    flex-direction: column;
    align-items: flex-start;
  }

  .mr-page__actions {
    flex-wrap: wrap;
  }
}
</style>
