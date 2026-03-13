import Vue from 'vue'
import App from './App.vue'
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import './assets/gloabl.css'
import axios from 'axios'
import router from './router'
Vue.use(ElementUI)
Vue.prototype.$axios=axios
Vue.config.productionTip = false
Vue.prototype.$httpUrl="http://localhost:8090"
new Vue({
  router,
  render: h => h(App)
}).$mount('#app')