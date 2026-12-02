<template>
  <div class="site-wrapper site-page--login login-page">
    <div class="login-page__glow"></div>
    <div class="login-card">
      <div class="login-card__brand">
        <span class="login-card__badge">管理端</span>
        <h2 class="login-card__title">{{ entryName }}</h2>
        <p class="login-card__desc">高效、安全的管理后台，助力业务运营与数据决策。</p>
        <ul class="login-card__checks">
          <li>统一权限与菜单管理</li>
          <li>实时数据监控与统计</li>
          <li>多端业务一体化运营</li>
        </ul>
      </div>
      <div class="login-card__form">
        <div class="login-card__form-bar"></div>
        <h3 class="login-card__form-title">欢迎登录</h3>
        <p class="login-card__form-sub">请使用管理员账号登录系统</p>
        <el-form
          :model="dataForm"
          :rules="dataRule"
          ref="dataForm"
          label-position="top"
          @keyup.enter.native="dataFormSubmit()"
          status-icon>
          <el-form-item label="账号" prop="userName">
            <el-input v-model="dataForm.userName" placeholder="帐号"></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="dataForm.password" type="password" placeholder="密码"></el-input>
          </el-form-item>
          <el-form-item label="验证码" prop="captcha">
            <el-row :gutter="20">
              <el-col :span="14">
                <el-input v-model="dataForm.captcha" placeholder="验证码"></el-input>
              </el-col>
              <el-col :span="10" class="login-captcha">
                <img :src="captchaPath" @click="getCaptcha()" alt="验证码">
              </el-col>
            </el-row>
          </el-form-item>
          <el-form-item>
            <el-button class="login-btn-submit nf-login-submit" type="primary" @click="dataFormSubmit()">登录</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
  import { getUUID } from '@/utils'
  import { entryName } from '@/utils/httpRequest'
  export default {
    data () {
      return {
        dataForm: {
          userName: '',
          password: '',
          uuid: '',
          captcha: ''
        },
        dataRule: {
          userName: [
            { required: true, message: '帐号不能为空', trigger: 'blur' }
          ],
          password: [
            { required: true, message: '密码不能为空', trigger: 'blur' }
          ],
          captcha: [
            { required: true, message: '验证码不能为空', trigger: 'blur' }
          ]
        },
        captchaPath: '22',
        entryName: ''
      }
    },
    created () {
      this.entryName = entryName
      this.getCaptcha()
    },
    methods: {
      // 提交表单
      dataFormSubmit () {
        this.$refs['dataForm'].validate((valid) => {
          if (valid) {
            this.$http({
              url: this.$http.adornUrl('sys/login'),
              method: 'post',
              data: this.$http.adornData({
                'username': this.dataForm.userName,
                'password': this.dataForm.password,
                'uuid': this.dataForm.uuid,
                'captcha': this.dataForm.captcha
              })
            }).then(({data}) => {
              if (data && data.code === 0) {
                this.$cookie.set('token', data.token)
                this.$router.replace({ name: 'home' })
              } else {
                this.getCaptcha()
                this.$message.error(data.msg)
              }
            })
          }
        })
      },
      // 获取验证码
      getCaptcha () {
        this.dataForm.uuid = getUUID()
        this.captchaPath = this.$http.adornUrl(`/captcha.jpg?uuid=${this.dataForm.uuid}`)
      }
    }
  }
</script>

<style lang="scss">
/* 登录页皮肤 · yanglao-admin-v1 · Brand #02c87d（锁定配方 §2.3） */
.site-wrapper.site-page--login.login-page {
  position: fixed;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  background: var(--nf-page-bg, #f4f6fa);
  overflow: auto;
  min-width: auto;
}

.login-page__glow {
  position: fixed;
  top: -20%;
  right: -10%;
  width: 60%;
  height: 60%;
  background: radial-gradient(circle, rgba(2, 200, 125, 0.06) 0%, transparent 70%);
  pointer-events: none;
  z-index: 0;
}

.login-card {
  position: relative;
  z-index: 1;
  display: flex;
  width: 100%;
  max-width: 920px;
  min-height: 520px;
  margin: var(--nf-space-xl, 24px);
  background: var(--nf-card-bg, #fff);
  border-radius: var(--nf-radius-lg, 10px);
  border: 1px solid var(--nf-border, #e8eaed);
  box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
  overflow: hidden;
}

.login-card__brand {
  flex: 1;
  padding: var(--nf-space-xl, 24px);
  background: linear-gradient(180deg, var(--nf-brand, #02c87d) 0%, var(--nf-brand-deep, #01965d) 100%);
  color: #fff;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.login-card__badge {
  display: inline-block;
  align-self: flex-start;
  padding: 4px 12px;
  margin-bottom: var(--nf-space-md, 16px);
  font-size: 12px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: var(--nf-radius-sm, 6px);
}

.login-card__title {
  margin: 0 0 var(--nf-space-sm, 12px);
  font-size: 28px;
  font-weight: 600;
  line-height: 1.3;
}

.login-card__desc {
  margin: 0 0 var(--nf-space-lg, 20px);
  font-size: 14px;
  line-height: 1.6;
  opacity: 0.85;
}

.login-card__checks {
  margin: 0;
  padding: 0;
  list-style: none;
}

.login-card__checks li {
  position: relative;
  padding-left: 22px;
  margin-bottom: var(--nf-space-sm, 12px);
  font-size: 14px;
  line-height: 1.5;
  opacity: 0.9;
}

.login-card__checks li::before {
  content: "✓";
  position: absolute;
  left: 0;
  font-weight: 700;
}

.login-card__form {
  flex: 1;
  padding: var(--nf-space-xl, 24px);
  position: relative;
}

.login-card__form-bar {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: var(--nf-brand, #02c87d);
}

.login-card__form-title {
  margin: var(--nf-space-sm, 12px) 0 4px;
  font-size: 22px;
  font-weight: 600;
  color: var(--nf-text-primary, #1a2433);
}

.login-card__form-sub {
  margin: 0 0 var(--nf-space-lg, 20px);
  font-size: 13px;
  color: var(--nf-text-secondary, #909399);
}

.login-card__form .el-form-item__label {
  padding-bottom: 4px;
  line-height: 1.4;
  color: var(--nf-text-regular, #303133);
}

.login-captcha > img {
  width: 100%;
  height: 40px;
  object-fit: cover;
  border-radius: var(--nf-radius-sm, 6px);
  cursor: pointer;
  border: 1px solid var(--nf-border, #e8eaed);
}

.login-btn-submit {
  width: 100%;
  margin-top: var(--nf-space-md, 16px);
}

.login-page .el-button--primary,
.nf-login-submit.el-button--primary,
.login-btn-submit.el-button--primary {
  background-color: var(--nf-brand, #02c87d) !important;
  border-color: var(--nf-brand, #02c87d) !important;
  color: #fff !important;
}

.login-page .el-button--primary:hover,
.nf-login-submit.el-button--primary:hover,
.login-btn-submit.el-button--primary:hover {
  background-color: var(--nf-brand-deep, #01965d) !important;
  border-color: var(--nf-brand-deep, #01965d) !important;
  color: #fff !important;
}

@media (max-width: 768px) {
  .login-card {
    flex-direction: column;
    min-height: auto;
  }
  .login-card__brand {
    padding: var(--nf-space-lg, 20px);
  }
}
</style>
