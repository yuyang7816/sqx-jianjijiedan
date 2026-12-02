'use strict'
// 复刻 gulpfile.js 的 default 任务流程（绕过 gulp 3 与 Node 18 的不兼容问题）
const fs = require('fs')
const path = require('path')
const { execSync } = require('child_process')
const rimraf = require('rimraf')

const projectRoot = path.resolve(__dirname, '..')
const distPath = path.join(projectRoot, 'dist')
const cfg = require('../config')

// 生成版本号(年月日时分)
const d = new Date()
const yy = String(d.getFullYear()).slice(2)
const MM = d.getMonth() + 1 >= 10 ? (d.getMonth() + 1) : '0' + (d.getMonth() + 1)
const DD = d.getDate() >= 10 ? d.getDate() : '0' + d.getDate()
const h = d.getHours() >= 10 ? d.getHours() : '0' + d.getHours()
const mm = d.getMinutes() >= 10 ? d.getMinutes() : '0' + d.getMinutes()
const version = yy + MM + DD + h + mm
const versionPath = path.join(distPath, version)
const env = process.env.npm_config_qa ? 'qa' : process.env.npm_config_uat ? 'uat' : 'prod'

function copyDir(src, dest) {
  fs.mkdirSync(dest, { recursive: true })
  for (const entry of fs.readdirSync(src, { withFileTypes: true })) {
    const s = path.join(src, entry.name)
    const t = path.join(dest, entry.name)
    if (entry.isDirectory()) copyDir(s, t)
    else fs.copyFileSync(s, t)
  }
}

console.log('[1/6] webpack build ...')
execSync('node build/build.js', { cwd: projectRoot, stdio: 'inherit' })

console.log('[2/6] create version catalog -> ' + version)
copyDir(path.join(distPath, 'static'), path.join(versionPath, 'static'))

console.log('[3/6] replace cdnUrl in manifest.js')
const manifestPath = path.join(versionPath, 'static', 'js', 'manifest.js')
let manifest = fs.readFileSync(manifestPath, 'utf8')
const assetsPublicPath = cfg.build.assetsPublicPath
manifest = manifest.replace(new RegExp(JSON.stringify(assetsPublicPath), 'g'), 'window.SITE_CONFIG.cdnUrl + "/"')
fs.writeFileSync(manifestPath, manifest)

console.log('[4/6] replace version in index-' + env + '.js')
const envConfigPath = path.join(versionPath, 'static', 'config', 'index-' + env + '.js')
let envConfig = fs.readFileSync(envConfigPath, 'utf8')
envConfig = envConfig.replace(/window\.SITE_CONFIG\['version'\] = '.*'/g, "window.SITE_CONFIG['version'] = '" + version + "'")
fs.writeFileSync(envConfigPath, envConfig)

console.log('[5/6] concat config -> dist/config/index.js')
const initJs = fs.readFileSync(path.join(versionPath, 'static', 'config', 'init.js'), 'utf8')
fs.mkdirSync(path.join(distPath, 'config'), { recursive: true })
fs.writeFileSync(path.join(distPath, 'config', 'index.js'), envConfig + '\n' + initJs)

console.log('[6/6] cleanup')
rimraf.sync(path.join(distPath, 'static'))
rimraf.sync(path.join(versionPath, 'static', 'config'))

console.log('\nBuild package complete.')
console.log('  version: ' + version)
console.log('  dist/index.html')
console.log('  dist/config/index.js')
console.log('  dist/' + version + '/static/...')
