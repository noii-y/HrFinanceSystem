import { createApp } from 'vue'
import App from './App.vue'
import { createPinia } from 'pinia'
import router from './router'
import ElementPlus from 'element-plus'
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'
import 'element-plus/dist/index.css'
import 'element-plus/theme-chalk/dark/css-vars.css'
import './assets/styles.scss'
import permission from './directives/permission'
import { useUiStore } from './stores/ui'
import { watchEffect } from 'vue'

const app = createApp(App)
app.use(createPinia())
app.use(router)
app.use(ElementPlus, { locale: zhCn })
app.directive('permission', permission)
app.mount('#app')

// 主题与暗色模式应用
const ui = useUiStore()
watchEffect(() => {
  const root = document.documentElement
  if (ui.isDark) root.classList.add('dark')
  else root.classList.remove('dark')
  root.style.setProperty('--el-color-primary', ui.primaryColor)
})