import { createApp } from 'vue'
import './style.css'
import App from './App.vue'

// 引入 Element Plus
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

// 引入 Pinia
import pinia from './store'

// 引入路由（后续步骤创建）
// import router from './router'

const app = createApp(App)

// 使用 Element Plus
app.use(ElementPlus)

// 使用 Pinia
app.use(pinia)

// 使用路由（后续步骤添加）
// app.use(router)

// 注册所有图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

app.mount('#app')
