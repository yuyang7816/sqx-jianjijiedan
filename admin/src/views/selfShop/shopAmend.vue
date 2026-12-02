<template>
  <div class="sam-page">
    <div class="nf-page-hero sam-page__hero">
      <a href="#" class="sam-page__back" @click.prevent="prev">
        <icon-svg name="jiantou" class="sam-page__back-icon"></icon-svg>
        返回
      </a>
      <span class="nf-page-hero__badge">自营商城</span>
      <h2 class="nf-page-hero__title">商品修改</h2>
      <p class="nf-page-hero__desc">编辑自营商城商品基本信息、图片、规格属性与详情内容</p>
      <div class="nf-page-hero__bar"></div>
    </div>

    <div class="nf-filter-card sam-page__card">
      <div class="nf-filter-card__head">
        <i class="el-icon-edit"></i>
        <span>基本信息</span>
      </div>
      <div class="nf-filter-card__body sam-page__form-body">
        <el-row :gutter="16" class="sam-page__form-row">
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">商品标题：</span>
              <el-input class="sam-page__input" placeholder="请输入商品标题" v-model="title" autosize></el-input>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">商品分类：</span>
              <el-cascader class="sam-page__cascader" v-model="value" :options="typeDatas" placeholder="请选择商品分类"
                :show-all-levels="false" @change="handleChange1">
              </el-cascader>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">商品原价：</span>
              <el-input class="sam-page__input" placeholder="请输入商品原价" type="number" :min="0" :controls="false"
                v-model="originalPrice" autosize onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">商品价格：</span>
              <el-input class="sam-page__input" placeholder="请输入商品价格" type="number" :min="0" :controls="false"
                v-model="price" autosize onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="16" class="sam-page__form-row">
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">商品佣金：</span>
              <el-input class="sam-page__input" placeholder="请输入商品佣金" type="number" :min="0" :max="10"
                :controls="false" v-model="commissionPrice" autosize></el-input>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">商品销量：</span>
              <el-input class="sam-page__input" placeholder="请输入商品销量" type="number" :min="0" :controls="false"
                v-model="sales" autosize></el-input>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">商品状态：</span>
              <el-select v-model="status" class="sam-page__select" placeholder="请选择商品类型">
                <el-option v-for="(item,index) in statusmain2" :key="item.index" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">必买理由：</span>
              <el-input class="sam-page__input" placeholder="请输入必买理由" v-model="buyReason" autosize></el-input>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="16" class="sam-page__form-row">
          <el-col :span="6" :xs="24">
            <div class="sam-page__field">
              <span class="sam-page__label">是否发货：</span>
              <el-select v-model="isExpress" class="sam-page__select" placeholder="请选择商品是否发货">
                <el-option v-for="(item,index) in isExpressmain" :key="item.index" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field sam-page__field--radio">
              <span class="sam-page__label">精选好物：</span>
              <el-radio-group v-model="isSelect">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field sam-page__field--radio">
              <span class="sam-page__label">首页商品：</span>
              <el-radio-group v-model="homeGoods">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </div>
          </el-col>
          <el-col :span="6" :xs="24">
            <div class="sam-page__field sam-page__field--radio">
              <span class="sam-page__label">每日推荐：</span>
              <el-radio-group v-model="isRecommend">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </div>
          </el-col>
        </el-row>
        <div class="sam-page__field sam-page__field--radio">
          <span class="sam-page__label">是否包邮：</span>
          <el-radio-group v-model="positage" @change="agreeChange">
            <el-radio :label="0">是</el-radio>
            <el-radio :label="1">否</el-radio>
            <el-input v-if="priceshow" class="sam-page__postage-input" placeholder="请输入邮费" type="number" min="0"
              v-model="postagePrice" autosize onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
          </el-radio-group>
        </div>
      </div>
    </div>

    <div class="nf-filter-card sam-page__card">
      <div class="nf-filter-card__head">
        <i class="el-icon-picture-outline"></i>
        <span>商品图片</span>
      </div>
      <div class="nf-filter-card__body sam-page__media-body">
        <div class="sam-page__upload-row">
          <span class="sam-page__label">商品封面图：</span>
          <div class="sam-page__upload-box sam-page__upload-box--cover">
            <el-upload class="avatar-uploader" v-model="coverImg"
              :action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
              :on-success="handleAvatarSuccess1">
              <img v-if="coverImg" :src="coverImg" class="sam-page__cover-img" />
              <i v-else class="el-icon-plus sam-page__upload-icon"></i>
            </el-upload>
          </div>
        </div>
        <div class="sam-page__upload-row sam-page__upload-row--carousel">
          <span class="sam-page__label">商品轮播图：</span>
          <div class="sam-page__carousel-list">
            <div v-for="(item,index) of imgs" :key="index" class="sam-page__carousel-item">
              <img :src="item" class="sam-page__carousel-img" />
              <div @click="clear(index)" class="sam-page__carousel-del">
                <i class="el-icon-delete"></i>
              </div>
            </div>
            <el-upload :action="$http.adornUrlUp('alioss/upload')" list-type="picture-card"
              :on-success="handleUploadSuccess" :on-change="handleChange" :on-remove="handleRemove">
              <i class="el-icon-plus"></i>
            </el-upload>
          </div>
        </div>
      </div>
    </div>

    <div class="nf-filter-card sam-page__card">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-grid"></i>
        <span>商品规格</span>
      </div>
      <div class="nf-filter-card__body">
        <div class="sam-page__spec-row">
          <span class="sam-page__label">商品规格：</span>
          <el-radio-group v-model="guige" @change="guigeChange">
            <el-radio :label="0">单规格</el-radio>
            <el-radio :label="1">多规格</el-radio>
          </el-radio-group>
          <div v-if="guigeshow" class="sam-page__spec-select">
            <el-select v-model="ruleId" placeholder="请选择商品规格" class="sam-page__select" @change="selectTrigger(ruleId)">
              <el-option v-for="(item,index) in specifdata" :key="item.index" :label="item.ruleName" :value="item.id">
              </el-option>
            </el-select>
          </div>
        </div>
        <div v-if="ruleValue" class="sam-page__rule-list">
          <div class="sam-page__rule-item" v-for="(item,index) in ruleValue" :key="index">
            <div class="sam-page__rule-name">{{item.value}}
              <span @click="deleterule(index)">
                <icon-svg name="shanchu" class="sam-page__rule-icon"></icon-svg>
              </span>
            </div>
            <div class="sam-page__rule-tags">
              <el-tag :key="tag" v-for="(tag,j) in item.detail.split(',')" closable :disable-transitions="false"
                @close="handleClose(tag,j,item)">
                {{tag}}
              </el-tag>
              <el-input class="sam-page__tag-input" v-model="inputValues[index]" ref="saveTagInput" size="small"
                placeholder="请输入属性名" @keyup.enter.native="handleInputConfirm(index,item)">
              </el-input>
              <el-button class="sam-page__tag-btn" size="small" @click="handleInputConfirm(index,item)">添加</el-button>
            </div>
          </div>
          <div class="sam-page__rule-actions" v-if="ruleshow">
            <div v-if="isshow" class="sam-page__spec-btns">
              <el-button type="primary" @click="btnToclick()">添加新规格</el-button>
              <el-button type="success" @click="create()">立即生成</el-button>
            </div>
          </div>
          <div v-if="!isshow" class="sam-page__spec-form">
            <div class="sam-page__spec-form-item">
              <span class="sam-page__label">规格：</span>
              <el-input class="sam-page__spec-input" v-model="releobject.value" placeholder="例:颜色"></el-input>
            </div>
            <div class="sam-page__spec-form-item">
              <span class="sam-page__label">规格值：</span>
              <el-input class="sam-page__spec-input" v-model="releobject.detail" placeholder="例:黑色"></el-input>
            </div>
            <div class="sam-page__spec-form-item">
              <el-button type="primary" @click="speciTo()">确 定</el-button>
              <el-button @click="speciTotwo()">取 消</el-button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="nf-table-card sam-page__card" v-if="valueshow">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-operation"></i>
        <span>商品属性</span>
      </div>
      <div class="sam-page__property-table property_table">
        <table class="sam-page__attr-head-table">
          <tr class="sam-page__attr-head-row">
            <th v-for="item in headerData" :key="item">{{item}}</th>
          </tr>
        </table>
        <el-table :data="valueData" class="sam-page__attr-table">
          <el-table-column v-if="detailJson.length == 1 || detailJson.length == 0" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 2" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 2" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 3" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 3" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 3" prop="value2" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value2" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value3" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value2" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value3" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value4" width="120">
          </el-table-column>
          <el-table-column width="100">
            <template slot-scope="scope">
              <div class="sam-page__sku-upload imgWrap">
                <el-upload class="avatar-uploader" v-model="scope.row.skuImg"
                  :action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
                  :on-success="handleAvatarSuccess">
                  <img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="sam-page__sku-img"
                    @click="curRowIndex=scope.$index" />
                  <i v-else class="el-icon-plus avatar-uploader-icon" @click="curRowIndex=scope.$index"></i>
                </el-upload>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="skuOriginalPrice" width="120">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.skuOriginalPrice" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')" min="0">
              </el-input>
            </template>
          </el-table-column>
          <el-table-column prop="skuPrice" width="120">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.skuPrice" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')" min="0">
              </el-input>
            </template>
          </el-table-column>
          <el-table-column prop="stock" width="120">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.stock" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
              </el-input>
            </template>
          </el-table-column>
          <el-table-column prop="sales" width="120">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.sales" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
              </el-input>
            </template>
          </el-table-column>
          <el-table-column width="120">
            <template slot-scope="scope">
              <el-button :disabled="!isAuth('userList:delete')" size="mini" type="danger"
                @click="deleter(scope.$index)">删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <div class="nf-table-card sam-page__card" v-if="valueshow1">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-operation"></i>
        <span>商品属性</span>
      </div>
      <div class="sam-page__property-table property_table">
        <table class="sam-page__attr-head-table">
          <tr class="sam-page__attr-head-row">
            <th v-for="item in headerData2" :key="item">{{item}}</th>
          </tr>
        </table>
        <el-table :data="sku" class="sam-page__attr-table">
          <el-table-column width="130">
            <template slot-scope="scope">
              <div class="sam-page__sku-upload imgWrap">
                <el-upload class="avatar-uploader" v-model="scope.row.skuImg"
                  :action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
                  :on-success="handleAvatarSuccess3">
                  <img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="sam-page__sku-img"
                    @click="curRowIndex=scope.$index" />
                  <i v-else class="el-icon-plus avatar-uploader-icon" @click="curRowIndex=scope.$index"></i>
                </el-upload>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="skuOriginalPrice" width="150">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.skuOriginalPrice" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')" min="0">
              </el-input>
            </template>
          </el-table-column>
          <el-table-column prop="skuPrice" width="150">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.skuPrice" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')" min="0">
              </el-input>
            </template>
          </el-table-column>
          <el-table-column prop="stock" width="150">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.stock" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
              </el-input>
            </template>
          </el-table-column>
          <el-table-column prop="sales" width="150">
            <template slot-scope="scope">
              <el-input type="text" v-model="scope.row.sales" class="sam-page__cell-input"
                onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
              </el-input>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <div class="nf-filter-card sam-page__card">
      <div class="nf-filter-card__head">
        <i class="el-icon-document"></i>
        <span>商品详情</span>
      </div>
      <div class="nf-filter-card__body sam-page__editor-body">
        <quill-editor ref="myTextEditor" v-model="descrition" :options="quillOption"
          class="sam-page__editor">
        </quill-editor>
      </div>
    </div>

    <div class="sam-page__footer">
      <el-button size="mini" type="primary" icon="document" @click="prev">返回上一页</el-button>
      <el-button size="mini" type="primary" icon="document" @click="artiReleass">保存</el-button>
    </div>
  </div>
</template>

<script>
  
  import {
    quillEditor
  } from 'vue-quill-editor'
  import 'quill/dist/quill.core.css'
  import 'quill/dist/quill.snow.css'
  import 'quill/dist/quill.bubble.css'
  import quillConfig from '../mission/quill-config.js'
  export default {
    name: 'news',
    components: {
      quillEditor
    },
    data() {
      return {
        type: '',
        typeId: '',
        title: '',
        merchants: '',
        originalPrice: '',
        price: '',
        memberPrice: '',
        coverImg: '',
        guige: '',
        commissionPrice: '',
        postagePrice: 0,
        img: '',
        buyReason: '',
        sales: '',
        status: '',
        typeDatas: [],
        detailJson: [],
        imgs: [],
        value: [],
        potost: '',
        attr: [],
        brandId: '',
        brandIds: [],
        statusmain2: [{
            value: 1,
            label: '上架'
          },
          {
            value: 2,
            label: '下架'
          }
        ],
        isExpress: '',
        isExpressmain: [{
            value: 1,
            label: '普通商品需要发货'
          },
          {
            value: 2,
            label: '虚拟商品无需发货'
          },
          {
            value: 3,
            label: '门店核销无需发货'
          }
        ],
        positage: 0,
        valueshow: true,
        valueshow1: true,
        priceshow: false,
        specifdata: [],
        ruleValue: [],
        headerData: [],
        valueData: [],
        sku: [],
        releobject: {
          value: '',
          detail: ''
        },
        isshow: true,
        ruleshow: false,
        inputValues: {
          inputValue0: '',
          inputValue1: '',
          inputValue2: '',
          inputValue3: '',
          inputValue4: '',
          inputValue5: ''
        },
        ruleId: '',
        specif: '',
        propshow: false,
        guigeshow: true,
        attrName: '',
        headerData2: [],
        attrValue: [],
        skuImg: '',
        isSelect: '',
        homeGoods: '',
        isRecommend: '',
        isShow: false,
        hideUpload: false,
        limit: 1,
        hasChange: false,
        hasInit: false,
        tinymceId: 'tinymceId',
        height: 435,
        toolbar: [],
        menubar: 'file edit insert view format table',
        languageTypeList: {
          'en': 'en',
          'zh': 'zh_CN'
        },
        artiCletypes: [],
        // 富文本内容
        descrition: '',
        curRowIndex: null,
				quillOption: quillConfig,
      }
    },
    methods: {
      // 返回上一级
      prev() {
        this.$router.back()
      },
      // 图标上传
      handleAvatarSuccess(file) {
        if (this.curRowIndex == 0) {
          this.skuImg = file.data;
          this.valueData[0].skuImg = this.skuImg
          return
        } else {
          this.skuImg = file.data;
          this.valueData[this.curRowIndex].skuImg = this.skuImg
        }
      },
      // 图标上传
      handleAvatarSuccess3(file) {
        this.skuImg = file.data;
        this.sku[0].skuImg = this.skuImg
      },
      // 是否包邮
      agreeChange(val) {
        if (val == 1) {
          this.priceshow = true
          this.postagePrice = ''
        } else {
          this.priceshow = false
          this.postagePrice = 0
        }
      },
      // 是否多规格
      guigeChange(val) {
        if (val == 0) {
          this.ruleId = 0
          this.valueshow1 = true
          this.valueshow = false
          this.guigeshow = false
          this.attr = []
          this.ruleshow = false
          this.ruleValue = []
          this.dansku()
        }
        if (val == 1) {
          this.ruleId = ''
          this.sku = []
          this.guigeshow = true
          this.valueshow1 = false
        }
      },
      // 获取单规格的sku
      dansku() {
        if (this.originalPrice == '') {
          this.originalPrice = '0'
        }
        if (this.price == '') {
          this.price = '0'
        }
        if (this.memberPrice == '') {
          this.memberPrice = '0'
        }
        this.$http({
          url: this.$http.adornUrl('goods/onlyFormatAttr'),
          method: 'get',
          params: this.$http.adornParams({
            'originalPrice': this.originalPrice,
            'price': this.price,
            'memberPrice': this.price,
            'coverImg': this.coverImg,
          })
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.sku = returnData.value
          this.headerData2 = returnData.header
          this.valueshow = false
          this.propshow = true
          this.guigeshow = false
        })
      },
      // 回显规格
      echo(goodsId) {
        this.$http({
          url: this.$http.adornUrl('goods/formatAttr'),
          method: 'get',
          params: this.$http.adornParams({
            'goodsId': goodsId,
          })
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.sku = returnData.value
          this.headerData2 = returnData.header
          this.valueshow = false
          this.propshow = true
          this.guigeshow = false
        })
      },
      handleChange1(value) {
        this.value.forEach(element => {
          this.typeId = element;
        });
      },
      // 删除
      clear(index) {
        this.imgs.splice(index, 1);
      },
      handleChange(file, fileList) {
        this.hideUpload = fileList.length >= this.limit;
      },
      handleRemove(file, fileList) {
        this.hideUpload = fileList.length >= this.limit;
      },
      handleAvatarSuccess1(file, fileList) {
        this.coverImg = file.data
      },
      //上传成功
      handleUploadSuccess(file, fileList) {
        this.potost += file.data + ','
      },
      init() {
        
        let id = this.$route.query.id
        this.$http({
          url: this.$http.adornUrl('goods/find'),
          method: 'get',
          params: this.$http.adornParams({
            'id': id
          })
        }).then(({
          data
        }) => {
          console.log('data.data',data.data)
          let returnData = data.data;
          let imgs = returnData.img.split(',')
          this.title = returnData.title
          this.id = returnData.id;
          this.imgs = imgs;
          this.buyReason = returnData.buyReason
          this.coverImg = returnData.coverImg
          this.title = returnData.title;
          this.commissionPrice = returnData.commissionPrice,
            this.originalPrice = returnData.originalPrice;
          this.typeId = returnData.typeId;
          this.merchants = returnData.merchants;
          this.price = returnData.price;
          this.sales = returnData.sales;
          this.memberPrice = returnData.price;
          this.descrition = returnData.descrition;
          this.status = returnData.status;
          this.createAt = returnData.createAt;
          this.isSelect = returnData.isSelect;
          this.homeGoods = returnData.homeGoods;
          this.isRecommend = returnData.isRecommend;
          this.isExpress = returnData.isExpress;
          this.createAt = returnData.createAt;
          this.brandId = returnData.brandId;
          let label = JSON.parse(returnData.type.parentId)
          let value = JSON.parse(returnData.type.id)
          this.value = [label, value]
          // this.postagePrice = returnData.postagePrice
					if(returnData.postagePrice){
						if(returnData.postagePrice==''){
							this.postagePrice = 0
						}else{
							this.postagePrice = returnData.postagePrice
						}
						
					}else{
						this.postagePrice = 0
					}

          if (this.postagePrice > 0) {
            this.positage = 1
            this.priceshow = true
          } else {
            this.positage = 0
            this.priceshow = false
          }
          if(returnData.attr){
             this.attr = returnData.attr
          }

          if (this.attr.length > 0) {
            this.guige = 1
            this.Triggerselect()
            this.create2()
            this.attrName = returnData.attr[0].attrName
            this.attrValue = returnData.attr[0].attrValue
            this.ruleId = returnData.attr[0].ruleId
            this.goodsId = returnData.attr[0].goodsId
            this.id = returnData.attr[0].id
          } else {
            this.attrValue= returnData.attr.attrValue
            this.guige = 0
            this.echo(this.id)
            this.ruleId = 0
            this.sku = returnData.sku
          }
        })
      },
      // 修改商品
      artiReleass() {
        console.log(this.attr)
        let id = this.$route.query.id
        if (this.imgs == '') {
          this.img = this.potost
          this.img = this.img.substr(0, this.img.length - 1)
        } else {
          this.img = this.potost + this.imgs
        }
        if (this.sku.length == 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择商品规格',
            type: 'warning'
          });
          return
        }
        if(this.positage==1){
        	if (this.postagePrice === '') {
        	  this.$notify({
        	    title: '提示',
        	    duration: 1800,
        	    message: '请输入邮费',
        	    type: 'warning'
        	  });
        	  return
        	}
        	if (this.postagePrice <=0 ) {
        	  this.$notify({
        	    title: '提示',
        	    duration: 1800,
        	    message: '邮费必须大于0',
        	    type: 'warning'
        	  });
        	  return
        	}
        }
		if (this.commissionPrice === '') {
		  this.$notify({
		    title: '提示',
		    duration: 1800,
		    message: '请输入商品佣金',
		    type: 'warning'
		  });
		  return
		}
        for(var i  in this.valueData){
          if(this.valueData[i].skuImg==''){
            this.$notify({
              title: '提示',
              duration: 1800,
              message: '请上传商品属性图片',
              type: 'warning'
            });
            return
          }
        }

        this.$http({
          url: this.$http.adornUrl('goods/update'),
          method: 'post',
          data: this.$http.adornData({
            'id': id,
            'img': this.img,
            'title': this.title,
            'typeId': this.typeId,
            'merchants': this.merchants,
            'originalPrice': this.originalPrice,
            'price': this.price,
            'memberPrice': this.price,
            'sales': this.sales,
            'brandId': this.brandId,
            'status': this.status,
            'coverImg': this.coverImg,
            'descrition': this.descrition,
            'commissionPrice': this.commissionPrice,
            'isSelect': this.isSelect,
            'homeGoods': this.homeGoods,
            'buyReason': this.buyReason,
            'isRecommend': this.isRecommend,
            'isExpress': this.isExpress,
            'postagePrice': this.postagePrice,
            'sku': this.sku,
            'attr': this.attr,
            'createAt': this.createAt
          })
        }).then(({
          data
        }) => {
          this.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.$router.push({
                path: '/shopAdmin'
              })
            }
          })
        })
      },
      // 商品规格
      specifSelect() {
        this.$http({
          url: this.$http.adornUrl('goods/info'),
          method: 'get',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.specifdata = returnData;
        })
      },
      // 商品规格
      Triggerselect() {
        let id = this.$route.query.id
        this.$http({
          url: this.$http.adornUrl('goods/findAttrValue'),
          method: 'get',
          params: this.$http.adornParams({
            'goodsId': id
          })
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.ruleValue = returnData.attrValue
          this.attrName = returnData.attrName
          this.ruleshow = true
        })
      },
      // 删除商品属性
      deleter(index) {
        let length = this.sku.length
        if (length == 1) {
          this.$message({
            title: '提示',
            type: 'error',
            duration: 1800,
            message: '属性至少要有一个',
            type: 'warning'
          });
          return
        } else {
          this.sku.splice(index, 1);
        }
      },
      // 查询商品规格
      selectTrigger(val) {
        this.$http({
          url: this.$http.adornUrl('selfGoodsRule/find'),
          method: 'get',
          params: this.$http.adornParams({
            'id': val
          })
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.ruleValue = returnData.ruleValue
          this.attrName = returnData.ruleName
          this.ruleshow = true
          this.ruleId = returnData.id
          this.create()
        })
      },
      deleterule(index) {
        this.ruleValue.splice(index, 1);
      },
      btnToclick() {
        this.isshow = false
        this.releobject.value = ''
        this.releobject.detail = ''
      },
      speciTotwo() {
        this.isshow = true
        this.releobject.value = ''
        this.releobject.detail = ''
      },
      speciTo() {
        if (this.releobject.value == '') {
          this.$message({
            title: '提示',
            type: 'error',
            duration: 1800,
            message: '请输入规格',
            type: 'warning'
          });
          return
        }
        if (this.releobject.detail == '') {
          this.$message({
            title: '提示',
            duration: 1800,
            type: 'error',
            message: '请输入规格值',
            type: 'warning'
          });
          return
        }
        this.ruleValue.push({
          value: this.releobject.value,
          detail: this.releobject.detail
        });
        this.isshow = true
        this.releobject.value = ''
        this.releobject.detail = ''
      },
      handleClose(tag, j, item) {
        var detailarr = item.detail.split(',')
        detailarr.splice(j, 1);
        if (detailarr.length < 1) {
          this.$message({
            title: '提示',
            type: 'error',
            duration: 1800,
            message: '规格值至少要有一个',
            type: 'warning'
          });
          return
        } else {
          item.detail = String(detailarr)
        }
      },
      handleInputConfirm(index, item) {
        let inputValue = this.inputValues[index];
        if (inputValue) {
          var detailarr = item.detail.split(',')
          detailarr.push(inputValue)
          for (var i = 0; i < detailarr.length; i++) {
            for (var j = 0; j < detailarr.length; j++) {
              if (detailarr[i] == detailarr[j] && i != j) {
                detailarr.splice(j, 1);
              }
            }
          }
          item.detail = String(detailarr)
          this.inputValues[index] = '';
        }
        this.inputVisible = false;
      },
      // 初始化立即生成
      create2() {
        let id = this.$route.query.id
        this.$http({
          url: this.$http.adornUrl('goods/formatAttr'),
          method: 'get',
          params: this.$http.adornParams({
            'goodsId': id
          })
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.headerData = returnData.header
          this.valueData = returnData.value
          this.valueshow = true
          this.valueshow1 = false
          this.sku = returnData.value
          this.detailJson = returnData.value[0].detailJson.split(',')
        })
      },
      // 立即生成
      create() {
        this.attr = []
        this.attr.push({
          attrName: this.attrName,
          attrValue: this.ruleValue,
          ruleId: this.ruleId
        })
        if (this.originalPrice == '') {
          this.originalPrice = '0'
        }
        if (this.price == '') {
          this.price = '0'
        }
        if (this.memberPrice == '') {
          this.memberPrice = '0'
        }
        this.$http({
          url: this.$http.adornUrl(
            `goods/isFormatAttr?coverImg=${this.coverImg}&originalPrice=${this.originalPrice}&price=${this.price}&memberPrice=${this.price}`
            ),
          method: 'post',
          data: this.attr[0]
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.headerData = returnData.header
          this.valueData = returnData.value
          this.valueshow = true
          this.valueshow1 = false
          this.sku = returnData.value
          this.detailJson = returnData.value[0].detailJson.split(',')
        })
      },
      // 获取品牌
      brandSelect() {
        let page = this.page - 1
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('selfGoodsBrand/result'),
          method: 'get',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.brandIds = returnData
        })
      },
      // 商品分类
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('goodsType/result'),
          method: 'get',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.typeDatas = returnData
        })
      }
    },
    mounted() {
      this.init()
      this.dataSelect()
      this.specifSelect()
      // this.brandSelect()
    },
    
  }
</script>

<style scoped>
.sam-page {
  min-height: 0;
}

.sam-page__hero {
  margin-bottom: 12px;
}

.sam-page__back {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  margin-bottom: 8px;
  font-size: 14px;
  color: #606266;
  text-decoration: none;
}

.sam-page__back:hover {
  color: #02c87d;
}

.sam-page__back-icon {
  width: 1.2em;
  height: 1.2em;
}

.sam-page__card {
  margin-bottom: 12px;
}

.sam-page__form-body {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.sam-page__form-row {
  margin-bottom: 0 !important;
}

.sam-page__field {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
  min-height: 32px;
}

.sam-page__field--radio {
  flex-wrap: wrap;
}

.sam-page__label {
  flex-shrink: 0;
  font-size: 13px;
  color: #606266;
  white-space: nowrap;
}

.sam-page__input,
.sam-page__select,
.sam-page__cascader {
  flex: 1;
  min-width: 0;
  max-width: 200px;
}

.sam-page__postage-input {
  width: 200px;
  margin-left: 8px;
}

.sam-page__media-body {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.sam-page__upload-row {
  display: flex;
  align-items: flex-start;
  gap: 12px;
}

.sam-page__upload-row--carousel {
  flex-wrap: wrap;
}

.sam-page__upload-box {
  width: 148px;
  height: 148px;
  background-color: #fbfdff;
  border: 1px dashed #c0ccda;
  border-radius: 6px;
  text-align: center;
  line-height: 148px;
  overflow: hidden;
}

.sam-page__upload-box--cover >>> .el-upload {
  width: 148px;
  height: 148px;
  line-height: 148px;
}

.sam-page__cover-img {
  width: 140px;
  height: 140px;
  object-fit: cover;
  vertical-align: middle;
}

.sam-page__upload-icon {
  font-size: 28px;
  color: #8c939d;
}

.sam-page__carousel-list {
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
  gap: 8px;
}

.sam-page__carousel-item {
  position: relative;
  margin: 0;
}

.sam-page__carousel-img {
  width: 148px;
  height: 148px;
  object-fit: cover;
  border-radius: 6px;
  border: 1px solid #e8eaed;
}

.sam-page__carousel-del {
  position: absolute;
  width: 100%;
  height: 100%;
  left: 0;
  top: 0;
  opacity: 0;
  cursor: default;
  text-align: center;
  padding-top: 50%;
  border-radius: 6px;
  background-color: rgba(0, 0, 0, .5);
  transition: opacity .3s;
}

.sam-page__carousel-del i {
  margin: 0;
  font-size: 18px;
  color: #fff;
}

.sam-page__carousel-del:hover {
  opacity: 0.8;
}

.sam-page__spec-row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 12px;
}

.sam-page__spec-select {
  margin-left: 8px;
}

.sam-page__rule-list {
  padding-left: 10px;
}

.sam-page__rule-item {
  padding: 12px 0;
  border-bottom: 1px solid #e8eaed;
}

.sam-page__rule-item:last-child {
  border-bottom: none;
}

.sam-page__rule-name {
  font-size: 14px;
  color: #303133;
  margin-bottom: 8px;
}

.sam-page__rule-icon {
  position: relative;
  top: 3px;
  left: 2px;
  width: 1.2em;
  height: 1.2em;
  cursor: pointer;
}

.sam-page__rule-tags {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 8px;
}

.sam-page__tag-input {
  width: 120px;
}

.sam-page__tag-btn {
  height: 32px;
  line-height: 31px;
  padding-top: 0;
  padding-bottom: 0;
  border-radius: 4px;
  border-top-left-radius: 0;
  border-bottom-left-radius: 0;
  background-color: #f5f7fa;
  position: relative;
  left: -5px;
  border: 1px solid #dcdfe6;
}

.sam-page__rule-actions {
  margin-top: 12px;
}

.sam-page__spec-btns {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.sam-page__spec-form {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px;
  margin-top: 12px;
}

.sam-page__spec-form-item {
  display: inline-flex;
  align-items: center;
  gap: 8px;
}

.sam-page__spec-input {
  width: 160px;
}

.sam-page__property-table {
  overflow-x: auto;
}

.sam-page__attr-head-table {
  width: 100%;
}

.sam-page__attr-head-row {
  display: flex;
  text-align: left;
  padding: 8px 0;
  background: #f7f8fa;
  border-bottom: 1px solid #e8eaed;
}

.sam-page__attr-head-row th {
  width: 120px;
  flex-shrink: 0;
  font-size: 13px;
  font-weight: 500;
  color: #303133;
  padding: 0 8px;
}

.sam-page__attr-table {
  width: 100%;
}

.sam-page__attr-table >>> .el-table__header-wrapper th {
  background: #f7f8fa;
  color: #303133;
  font-weight: 500;
}

.sam-page__attr-table >>> .el-table td,
.sam-page__attr-table >>> .el-table th {
  border-color: #e8eaed;
}

.sam-page__attr-table >>> .el-table::before {
  display: none;
}

.sam-page__attr-table >>> .el-table__body tr:hover > td {
  background-color: #fafbfc;
}

.sam-page__attr-table >>> .el-table .cell {
  text-align: center !important;
}

.sam-page__sku-upload {
  width: 60px;
  height: 60px;
  background-color: #fbfdff;
  border: 1px dashed #c0ccda;
  border-radius: 6px;
  text-align: center;
  line-height: 60px;
  margin: 0 auto;
}

.sam-page__sku-upload >>> .avatar-uploader .el-upload {
  width: 60px;
  height: 60px;
  line-height: 60px;
}

.sam-page__sku-img {
  border-radius: 6px;
  width: 50px;
  height: 50px;
  object-fit: cover;
}

.sam-page__cell-input {
  width: 80px;
  font-size: 14px;
}

.sam-page__editor-body {
  padding-top: 0;
}

.sam-page__editor {
  padding-bottom: 50px;
  height: 300px;
  width: 100%;
  max-width: 900px;
  display: inline-table;
  margin-bottom: 16px;
}

.sam-page__footer {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 16px;
  padding: 16px 0 8px;
}

.sam-page >>> .el-tag + .el-tag {
  margin-left: 0;
}

.sam-page >>> .el-tag {
  margin-right: 0;
}

.sam-page >>> .el-input--small .el-input__inner {
  border-top-right-radius: 0;
  border-bottom-right-radius: 0;
}

.sam-page >>> .hide .el-upload--picture-card {
  display: none;
}

@media (max-width: 768px) {
  .sam-page__field {
    flex-direction: column;
    align-items: flex-start;
  }

  .sam-page__input,
  .sam-page__select,
  .sam-page__cascader {
    max-width: 100%;
    width: 100%;
  }

  .sam-page__upload-row {
    flex-direction: column;
  }

  .sam-page__editor {
    max-width: 100%;
  }

  .sam-page__footer {
    flex-wrap: wrap;
  }
}
</style>
