/**
 * less 的 npm 包自带 build.gradle，仅用于 Less 官方源码测试。
 * IDE 会把它当成 Gradle 根项目并拉取已下架的 jcenter 插件，导致报错。
 * 前端实际通过 webpack + less-loader 使用，不需要该文件。
 */
const fs = require('fs')
const path = require('path')

const buildGradle = path.join(__dirname, '../node_modules/less/build.gradle')
const disabled = buildGradle + '.bak'

if (fs.existsSync(buildGradle)) {
  fs.renameSync(buildGradle, disabled)
}
