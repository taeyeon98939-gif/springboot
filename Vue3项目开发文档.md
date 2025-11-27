# 校园报修管理系统 - Vue3 项目开发文档

## 一、项目概述

### 1.1 项目简介
本项目是将原有的 Spring Boot 后端项目的前端部分（Vue2 + Element UI）迁移到 Vue3 + Vite4 + Element Plus 的现代化前端项目。

### 1.2 技术栈
- **框架**: Vue 3.3.4
- **构建工具**: Vite 4.4.5
- **UI 组件库**: Element Plus 2.11.8
- **状态管理**: Pinia 3.0.4
- **路由**: Vue Router 4.6.3
- **HTTP 客户端**: Axios
- **开发语言**: JavaScript (ES6+)

### 1.3 后端接口信息
- **后端地址**: `http://localhost:8080`
- **Context Path**: `/springbootrxw1g`
- **完整 API 基础路径**: `http://localhost:8080/springbootrxw1g`
- **Vite 代理配置**: 已配置，前端请求 `/springbootrxw1g` 会自动代理到后端

---

## 二、项目结构设计

```
vue3-project/
├── public/                 # 静态资源
├── src/
│   ├── api/               # API 接口封装
│   │   ├── modules/       # 按模块划分的接口
│   │   │   ├── user.js    # 用户相关接口
│   │   │   ├── yonghu.js  # 用户（前端用户）接口
│   │   │   ├── weixiugong.js # 维修工接口
│   │   │   ├── yonghubaoxiu.js # 用户报修接口
│   │   │   └── ...        # 其他模块接口
│   │   └── index.js       # 统一导出
│   ├── assets/            # 资源文件
│   │   ├── images/        # 图片
│   │   ├── styles/        # 样式文件
│   │   └── icons/         # 图标
│   ├── components/        # 公共组件
│   │   ├── common/        # 通用组件
│   │   │   ├── FileUpload.vue    # 文件上传
│   │   │   ├── Editor.vue        # 富文本编辑器
│   │   │   ├── BreadCrumbs.vue   # 面包屑
│   │   │   └── ImageView.vue     # 图片预览
│   │   └── layout/        # 布局组件
│   │       ├── Header.vue        # 头部
│   │       ├── Sidebar.vue       # 侧边栏
│   │       └── Main.vue          # 主内容区
│   ├── layouts/           # 布局页面
│   │   ├── AdminLayout.vue       # 管理端布局
│   │   └── FrontLayout.vue       # 前端用户布局
│   ├── router/            # 路由配置
│   │   ├── index.js       # 路由主文件
│   │   ├── modules/       # 路由模块
│   │   │   ├── admin.js   # 管理端路由
│   │   │   └── front.js   # 前端路由
│   │   └── guards.js      # 路由守卫
│   ├── store/             # Pinia 状态管理
│   │   ├── modules/       # 状态模块
│   │   │   ├── user.js    # 用户状态
│   │   │   ├── menu.js    # 菜单状态
│   │   │   └── app.js     # 应用状态
│   │   └── index.js       # Store 入口
│   ├── utils/             # 工具函数
│   │   ├── request.js     # Axios 封装
│   │   ├── storage.js    # 本地存储封装
│   │   ├── auth.js       # 认证工具
│   │   ├── menu.js       # 菜单工具
│   │   └── validate.js   # 表单验证
│   ├── views/             # 页面组件
│   │   ├── admin/         # 管理端页面
│   │   │   ├── login.vue  # 登录页
│   │   │   ├── home.vue   # 首页
│   │   │   └── modules/   # 功能模块
│   │   │       ├── yonghu/        # 用户管理
│   │   │       ├── weixiugong/    # 维修工管理
│   │   │       ├── yonghubaoxiu/  # 用户报修管理
│   │   │       └── ...            # 其他模块
│   │   └── front/         # 前端用户页面
│   │       ├── login.vue  # 登录页
│   │       ├── home.vue   # 首页
│   │       └── modules/   # 功能模块
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── vite.config.js         # Vite 配置
└── package.json           # 项目配置
```

---

## 三、开发步骤

### 3.1 第一阶段：基础架构搭建

#### 步骤 1: 配置 Vite 代理（已完成）
✅ 已在 `vite.config.js` 中配置代理，将 `/springbootrxw1g` 代理到 `http://localhost:8080`

#### 步骤 2: 安装必要依赖
```bash
cd vue3-project
npm install axios
```

#### 步骤 3: 创建工具函数
- [ ] 创建 `src/utils/request.js` - Axios 封装
- [ ] 创建 `src/utils/storage.js` - 本地存储封装
- [ ] 创建 `src/utils/auth.js` - 认证工具
- [ ] 创建 `src/utils/menu.js` - 菜单工具（从原项目迁移）

#### 步骤 4: 配置 Pinia 状态管理
- [ ] 创建 `src/store/index.js` - Pinia 入口
- [ ] 创建 `src/store/modules/user.js` - 用户状态
- [ ] 创建 `src/store/modules/menu.js` - 菜单状态
- [ ] 创建 `src/store/modules/app.js` - 应用状态

#### 步骤 5: 配置 Vue Router
- [ ] 创建 `src/router/index.js` - 路由主文件
- [ ] 创建 `src/router/guards.js` - 路由守卫（认证拦截）
- [ ] 创建基础路由配置

---

### 3.2 第二阶段：用户认证系统

#### 步骤 1: 创建认证相关 API
- [ ] 创建 `src/api/auth.js` - 认证接口
  - 登录接口：`/users/login` (管理员)
  - 登录接口：`/yonghu/login` (用户)
  - 登录接口：`/weixiugong/login` (维修工)
  - 注册接口
  - 退出接口
  - 获取当前用户信息接口

#### 步骤 2: 创建用户状态管理（Pinia）
- [ ] 创建 `src/store/modules/user.js`
  - state: token, userInfo, roles
  - actions: login, logout, getUserInfo, setToken, clearToken

#### 步骤 3: 创建登录页面
- [ ] 创建 `src/views/admin/login.vue`
  - 用户名/密码输入
  - 角色选择（管理员/用户/维修工）
  - 登录按钮
  - 调用登录 API
  - 存储 token 和用户信息
  - 跳转到首页

#### 步骤 4: 配置路由守卫
- [ ] 在 `src/router/guards.js` 中实现：
  - 检查 token 是否存在
  - 验证 token 有效性
  - 未登录跳转到登录页
  - 已登录访问登录页跳转到首页

---

### 3.3 第三阶段：菜单系统设计

#### 步骤 1: 菜单数据结构
根据原项目的 `menu.js`，菜单数据结构如下：
```javascript
{
  backMenu: [  // 后台菜单
    {
      menu: "用户管理",
      child: [
        {
          menu: "用户",
          menuJump: "列表",
          tableName: "yonghu",
          buttons: ["新增", "查看", "修改", "删除", "男女比例", "导出"],
          appFrontIcon: "cuIcon-album"
        }
      ]
    }
  ],
  frontMenu: [],  // 前端菜单
  roleName: "管理员",
  tableName: "users",
  hasBackLogin: "是",
  hasBackRegister: "否",
  hasFrontLogin: "否",
  hasFrontRegister: "否"
}
```

#### 步骤 2: 创建菜单状态管理
- [ ] 创建 `src/store/modules/menu.js`
  - state: menuList, activeMenu
  - actions: setMenuList, setActiveMenu, getMenuByRole

#### 步骤 3: 创建菜单工具函数
- [ ] 在 `src/utils/menu.js` 中：
  - 菜单数据转换（转换为路由格式）
  - 菜单权限检查
  - 按钮权限检查

#### 步骤 4: 创建侧边栏组件
- [ ] 创建 `src/components/layout/Sidebar.vue`
  - 使用 Element Plus 的 `el-menu`
  - 动态渲染菜单
  - 支持多级菜单
  - 菜单图标显示
  - 菜单激活状态

#### 步骤 5: 动态路由生成
- [ ] 在路由守卫中：
  - 根据用户角色获取菜单
  - 将菜单转换为路由配置
  - 动态添加路由

---

### 3.4 第四阶段：布局系统

#### 步骤 1: 创建管理端布局
- [ ] 创建 `src/layouts/AdminLayout.vue`
  - 使用 Element Plus 的 `el-container`
  - 包含 Header、Sidebar、Main 区域
  - 响应式设计

#### 步骤 2: 创建头部组件
- [ ] 创建 `src/components/layout/Header.vue`
  - 显示系统标题
  - 用户信息显示
  - 退出登录按钮
  - 面包屑导航（可选）

#### 步骤 3: 创建主内容区组件
- [ ] 创建 `src/components/layout/Main.vue`
  - 路由视图 `<router-view>`
  - 页面过渡动画

---

### 3.5 第五阶段：功能模块开发

#### 模块列表（按优先级）
1. **用户管理** (`yonghu`)
   - 列表页：查询、分页、排序
   - 新增/编辑页：表单验证、提交
   - 删除功能
   - 导出功能
   - 男女比例统计

2. **维修工管理** (`weixiugong`)
   - 同用户管理功能

3. **用户报修管理** (`yonghubaoxiu`)
   - 列表页
   - 查看详情
   - 报修分配
   - 审核功能

4. **报修分配管理** (`baoxiufenpei`)
   - 列表页
   - 分配功能

5. **维修信息管理** (`weixiuxinxi`)
   - 列表页
   - 审核功能
   - 评价反馈

6. **其他模块**（按需开发）
   - 报修类型管理
   - 耗材信息管理
   - 耗材使用记录
   - 通知公告
   - 评价反馈
   - 系统管理（轮播图、校园信息、关于我们、系统简介）

#### 每个模块的开发步骤
1. 创建 API 接口文件
2. 创建列表页面组件
3. 创建新增/编辑页面组件
4. 创建详情页面组件（如需要）
5. 配置路由
6. 测试功能

---

## 四、Pinia 状态管理详细设计

### 4.1 用户状态模块 (`store/modules/user.js`)

```javascript
import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login, logout, getUserInfo } from '@/api/auth'
import { setToken, getToken, removeToken } from '@/utils/auth'
import { ElMessage } from 'element-plus'

export const useUserStore = defineStore('user', () => {
  // State
  const token = ref(getToken() || '')
  const userInfo = ref(null)
  const roles = ref([])
  const loginTable = ref('') // 登录表名：users/yonghu/weixiugong

  // Actions
  const loginAction = async (loginForm) => {
    try {
      const { username, password, role } = loginForm
      // 根据角色选择登录接口
      let loginApi = null
      if (role === '管理员') {
        loginApi = login('users', { username, password })
      } else if (role === '用户') {
        loginApi = login('yonghu', { username, password })
      } else if (role === '维修工') {
        loginApi = login('weixiugong', { username, password })
      }
      
      const res = await loginApi
      if (res.code === 0) {
        token.value = res.token
        setToken(res.token)
        loginTable.value = role === '管理员' ? 'users' : role === '用户' ? 'yonghu' : 'weixiugong'
        // 获取用户信息
        await getUserInfoAction()
        ElMessage.success('登录成功')
        return true
      } else {
        ElMessage.error(res.msg || '登录失败')
        return false
      }
    } catch (error) {
      ElMessage.error('登录失败：' + error.message)
      return false
    }
  }

  const getUserInfoAction = async () => {
    try {
      const res = await getUserInfo(loginTable.value)
      if (res.code === 0) {
        userInfo.value = res.data
        roles.value = [res.data.role || '用户']
      }
    } catch (error) {
      console.error('获取用户信息失败', error)
    }
  }

  const logoutAction = async () => {
    try {
      await logout()
      token.value = ''
      userInfo.value = null
      roles.value = []
      loginTable.value = ''
      removeToken()
      ElMessage.success('退出成功')
    } catch (error) {
      console.error('退出失败', error)
    }
  }

  return {
    token,
    userInfo,
    roles,
    loginTable,
    loginAction,
    getUserInfoAction,
    logoutAction
  }
})
```

### 4.2 菜单状态模块 (`store/modules/menu.js`)

```javascript
import { defineStore } from 'pinia'
import { ref } from 'vue'
import menuData from '@/utils/menu'

export const useMenuStore = defineStore('menu', () => {
  // State
  const menuList = ref([])
  const activeMenu = ref('')

  // Actions
  const setMenuList = (menus) => {
    menuList.value = menus
  }

  const getMenuByRole = (roleName) => {
    const allMenus = menuData.list()
    const roleMenu = allMenus.find(item => item.roleName === roleName)
    return roleMenu || null
  }

  const setActiveMenu = (menu) => {
    activeMenu.value = menu
  }

  return {
    menuList,
    activeMenu,
    setMenuList,
    getMenuByRole,
    setActiveMenu
  }
})
```

### 4.3 应用状态模块 (`store/modules/app.js`)

```javascript
import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useAppStore = defineStore('app', () => {
  // State
  const sidebarCollapse = ref(false)
  const loading = ref(false)

  // Actions
  const toggleSidebar = () => {
    sidebarCollapse.value = !sidebarCollapse.value
  }

  const setLoading = (value) => {
    loading.value = value
  }

  return {
    sidebarCollapse,
    loading,
    toggleSidebar,
    setLoading
  }
})
```

---

## 五、用户认证详细设计

### 5.1 认证流程

1. **登录流程**
   ```
   用户输入用户名、密码、选择角色
   → 调用对应角色的登录接口
   → 后端返回 token
   → 存储 token 到 localStorage
   → 获取用户信息
   → 获取用户菜单权限
   → 跳转到首页
   ```

2. **Token 管理**
   - Token 存储在 localStorage，key: `Token`
   - 每次请求在请求头中携带：`Token: xxx`
   - Token 失效（401）时自动跳转登录页

3. **路由守卫**
   ```javascript
   // router/guards.js
   router.beforeEach((to, from, next) => {
     const token = getToken()
     
     // 白名单路由（不需要登录）
     const whiteList = ['/login', '/register']
     
     if (token) {
       // 已登录
       if (to.path === '/login') {
         next('/')
       } else {
         next()
       }
     } else {
       // 未登录
       if (whiteList.includes(to.path)) {
         next()
       } else {
         next('/login')
       }
     }
   })
   ```

### 5.2 权限控制

1. **菜单权限**
   - 根据用户角色从菜单配置中获取可访问的菜单
   - 动态生成路由

2. **按钮权限**
   - 在组件中使用 `v-if="isAuth('tableName', '按钮名')"` 控制按钮显示
   - 工具函数 `isAuth` 检查当前用户是否有该按钮权限

---

## 六、API 接口封装

### 6.1 Axios 封装 (`utils/request.js`)

```javascript
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { getToken, removeToken } from './auth'
import router from '@/router'

const service = axios.create({
  baseURL: '/springbootrxw1g',
  timeout: 86400000, // 24小时
  withCredentials: true,
  headers: {
    'Content-Type': 'application/json; charset=utf-8'
  }
})

// 请求拦截器
service.interceptors.request.use(
  config => {
    const token = getToken()
    if (token) {
      config.headers['Token'] = token
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
service.interceptors.response.use(
  response => {
    const res = response.data
    
    // 如果返回的状态码为 401，说明 token 失效
    if (res.code === 401) {
      removeToken()
      router.push('/login')
      ElMessage.error('登录已过期，请重新登录')
      return Promise.reject(new Error('登录已过期'))
    }
    
    return res
  },
  error => {
    ElMessage.error(error.message || '请求失败')
    return Promise.reject(error)
  }
)

export default service
```

### 6.2 认证接口 (`api/auth.js`)

```javascript
import request from '@/utils/request'

// 登录
export function login(tableName, data) {
  return request({
    url: `/${tableName}/login`,
    method: 'post',
    params: data
  })
}

// 注册
export function register(tableName, data) {
  return request({
    url: `/${tableName}/register`,
    method: 'post',
    data
  })
}

// 退出
export function logout(tableName) {
  return request({
    url: `/${tableName}/logout`,
    method: 'get'
  })
}

// 获取当前用户信息
export function getUserInfo(tableName) {
  return request({
    url: `/${tableName}/session`,
    method: 'get'
  })
}
```

### 6.3 模块接口示例 (`api/modules/yonghu.js`)

```javascript
import request from '@/utils/request'

// 用户列表
export function getYonghuList(params) {
  return request({
    url: '/yonghu/page',
    method: 'get',
    params
  })
}

// 用户详情
export function getYonghuDetail(id) {
  return request({
    url: `/yonghu/info/${id}`,
    method: 'get'
  })
}

// 新增用户
export function addYonghu(data) {
  return request({
    url: '/yonghu/save',
    method: 'post',
    data
  })
}

// 修改用户
export function updateYonghu(data) {
  return request({
    url: '/yonghu/update',
    method: 'post',
    data
  })
}

// 删除用户
export function deleteYonghu(ids) {
  return request({
    url: '/yonghu/delete',
    method: 'post',
    data: ids
  })
}
```

---

## 七、路由配置

### 7.1 路由结构 (`router/index.js`)

```javascript
import { createRouter, createWebHistory } from 'vue-router'
import { setupGuards } from './guards'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/admin/login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('@/layouts/AdminLayout.vue'),
    redirect: '/home',
    children: [
      {
        path: 'home',
        name: 'Home',
        component: () => import('@/views/admin/home.vue'),
        meta: { title: '首页', icon: 'HomeFilled' }
      }
      // 动态路由将在这里添加
    ]
  },
  {
    path: '/404',
    name: '404',
    component: () => import('@/views/404.vue')
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/404'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 设置路由守卫
setupGuards(router)

export default router
```

### 7.2 动态路由生成

```javascript
// 在路由守卫中动态添加路由
import { useMenuStore } from '@/store/modules/menu'
import { useUserStore } from '@/store/modules/user'

export function generateRoutes(menuList) {
  const routes = []
  
  menuList.forEach(menu => {
    menu.child.forEach(child => {
      routes.push({
        path: `/${child.tableName}`,
        name: child.menu,
        component: () => import(`@/views/admin/modules/${child.tableName}/list.vue`),
        meta: {
          title: child.menu,
          icon: child.appFrontIcon,
          buttons: child.buttons
        }
      })
    })
  })
  
  return routes
}
```

---

## 八、组件开发规范

### 8.1 列表页组件规范

```vue
<template>
  <div class="page-container">
    <!-- 搜索表单 -->
    <el-form :inline="true" :model="searchForm" class="search-form">
      <el-form-item label="关键词">
        <el-input v-model="searchForm.keyword" placeholder="请输入关键词" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSearch">查询</el-button>
        <el-button @click="handleReset">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <div class="toolbar">
      <el-button 
        v-if="isAuth('tableName', '新增')" 
        type="primary" 
        @click="handleAdd"
      >
        新增
      </el-button>
      <el-button 
        v-if="isAuth('tableName', '删除')" 
        type="danger" 
        :disabled="selectedRows.length === 0"
        @click="handleDelete"
      >
        删除
      </el-button>
    </div>

    <!-- 数据表格 -->
    <el-table
      v-loading="loading"
      :data="tableData"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" />
      <el-table-column type="index" label="序号" width="60" />
      <!-- 其他列 -->
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button 
            v-if="isAuth('tableName', '查看')" 
            link 
            @click="handleView(row)"
          >
            查看
          </el-button>
          <el-button 
            v-if="isAuth('tableName', '修改')" 
            link 
            @click="handleEdit(row)"
          >
            修改
          </el-button>
          <el-button 
            v-if="isAuth('tableName', '删除')" 
            link 
            type="danger"
            @click="handleDelete(row)"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
      v-model:current-page="page"
      v-model:page-size="pageSize"
      :total="total"
      :page-sizes="[10, 20, 50, 100]"
      layout="total, sizes, prev, pager, next, jumper"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getList, deleteItem } from '@/api/modules/tableName'
import { isAuth } from '@/utils/auth'

// 数据
const loading = ref(false)
const tableData = ref([])
const selectedRows = ref([])
const searchForm = ref({})
const page = ref(1)
const pageSize = ref(10)
const total = ref(0)

// 方法
const loadData = async () => {
  loading.value = true
  try {
    const res = await getList({
      page: page.value,
      limit: pageSize.value,
      ...searchForm.value
    })
    if (res.code === 0) {
      tableData.value = res.data.list
      total.value = res.data.total
    }
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  page.value = 1
  loadData()
}

const handleReset = () => {
  searchForm.value = {}
  handleSearch()
}

const handleAdd = () => {
  // 跳转到新增页面
}

const handleEdit = (row) => {
  // 跳转到编辑页面
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除吗？', '提示', {
      type: 'warning'
    })
    const ids = row ? [row.id] : selectedRows.value.map(item => item.id)
    const res = await deleteItem(ids)
    if (res.code === 0) {
      ElMessage.success('删除成功')
      loadData()
    }
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleSelectionChange = (selection) => {
  selectedRows.value = selection
}

const handleSizeChange = () => {
  loadData()
}

const handleCurrentChange = () => {
  loadData()
}

// 生命周期
onMounted(() => {
  loadData()
})
</script>
```

### 8.2 表单页组件规范

```vue
<template>
  <div class="form-container">
    <el-form
      ref="formRef"
      :model="formData"
      :rules="rules"
      label-width="120px"
    >
      <el-form-item label="字段1" prop="field1">
        <el-input v-model="formData.field1" />
      </el-form-item>
      <!-- 其他表单项 -->
      <el-form-item>
        <el-button type="primary" @click="handleSubmit">提交</el-button>
        <el-button @click="handleCancel">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getDetail, addItem, updateItem } from '@/api/modules/tableName'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)
const formData = ref({})
const isEdit = ref(false)

const rules = {
  field1: [{ required: true, message: '请输入字段1', trigger: 'blur' }]
}

const loadData = async () => {
  if (route.params.id) {
    isEdit.value = true
    const res = await getDetail(route.params.id)
    if (res.code === 0) {
      formData.value = res.data
    }
  }
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    const res = isEdit.value 
      ? await updateItem(formData.value)
      : await addItem(formData.value)
    if (res.code === 0) {
      ElMessage.success(isEdit.value ? '修改成功' : '新增成功')
      router.back()
    }
  } catch (error) {
    console.error(error)
  }
}

const handleCancel = () => {
  router.back()
}

onMounted(() => {
  loadData()
})
</script>
```

---

## 九、样式规范

### 9.1 使用 Element Plus 主题
- 保持 Element Plus 默认主题
- 如需自定义，在 `main.js` 中引入自定义样式

### 9.2 页面布局样式
- 使用 Element Plus 的布局组件
- 保持统一的间距和边距
- 响应式设计，适配不同屏幕尺寸

### 9.3 组件样式
- 使用 scoped 样式，避免样式污染
- 使用 CSS 变量统一管理颜色、字体等

---

## 十、开发流程

### 10.1 开发一个新模块的流程

1. **创建 API 接口文件**
   - 在 `src/api/modules/` 下创建对应的接口文件
   - 定义增删改查等接口方法

2. **创建页面组件**
   - 在 `src/views/admin/modules/` 下创建模块文件夹
   - 创建 `list.vue`（列表页）
   - 创建 `add-or-update.vue`（新增/编辑页）
   - 如需要，创建 `detail.vue`（详情页）

3. **配置路由**
   - 在路由配置中添加该模块的路由
   - 或通过动态路由自动生成

4. **测试功能**
   - 测试列表查询
   - 测试新增功能
   - 测试编辑功能
   - 测试删除功能
   - 测试权限控制

### 10.2 代码提交规范

- 每次完成一个功能模块后提交
- 提交信息格式：`feat: 添加xxx模块` 或 `fix: 修复xxx问题`

---

## 十一、注意事项

1. **API 接口路径**
   - 所有接口路径以 `/springbootrxw1g` 开头
   - Vite 代理会自动转发到后端

2. **Token 管理**
   - Token 存储在 localStorage，key 为 `Token`
   - 请求头中携带 `Token` 字段

3. **权限控制**
   - 菜单权限：根据用户角色动态生成
   - 按钮权限：使用 `isAuth` 函数控制显示

4. **数据格式**
   - 后端返回格式：`{ code: 0, msg: '成功', data: {} }`
   - code 为 0 表示成功，其他表示失败

5. **分页参数**
   - 使用 `page` 和 `limit` 作为分页参数
   - 后端返回：`{ list: [], total: 0 }`

6. **文件上传**
   - 使用统一的文件上传组件
   - 上传接口：`/springbootrxw1g/file/upload`

---

## 十二、开发时间估算

- **第一阶段（基础架构）**: 2-3 天
- **第二阶段（认证系统）**: 1-2 天
- **第三阶段（菜单系统）**: 2-3 天
- **第四阶段（布局系统）**: 1-2 天
- **第五阶段（功能模块）**: 每个模块 1-2 天，共约 15-20 天

**总计**: 约 21-30 个工作日

---

## 十三、后续优化建议

1. **性能优化**
   - 路由懒加载
   - 组件按需加载
   - 图片懒加载

2. **用户体验优化**
   - 添加加载动画
   - 优化错误提示
   - 添加操作确认提示

3. **代码优化**
   - 提取公共逻辑
   - 统一错误处理
   - 添加 TypeScript 支持（可选）

4. **功能增强**
   - 添加数据导出功能
   - 添加数据统计图表
   - 添加操作日志

---

## 十四、参考资料

- [Vue 3 官方文档](https://cn.vuejs.org/)
- [Vite 官方文档](https://cn.vitejs.dev/)
- [Element Plus 官方文档](https://element-plus.org/zh-CN/)
- [Pinia 官方文档](https://pinia.vuejs.org/zh/)
- [Vue Router 官方文档](https://router.vuejs.org/zh/)

---

**文档版本**: v1.0  
**最后更新**: 2024-11-27  
**维护人**: 开发团队

