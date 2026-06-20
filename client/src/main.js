import 'babel-polyfill';
import Vue from 'vue';
import App from './App';
import router from './router/client';
import store from './store';
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import locale from 'element-ui/lib/locale/lang/zh-CN'

import VueAnimateNumber from 'vue-animate-number'

import './assets/css/common.less';
import './assets/font/iconfont.css';

Vue.config.productionTip = false;
Vue.use(ElementUI, { locale })
Vue.use(VueAnimateNumber);
/* eslint-disable no-new */
new Vue({
  el: '#app',
  router,
  store,
  template: '<App/>',
  components: {App}
});
