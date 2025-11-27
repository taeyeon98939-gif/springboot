import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login, logout, getUserInfo } from '@/api/auth'
import { setToken, getToken, removeToken, setUserInfo, getUserInfo as getStoredUserInfo, removeUserInfo, setLoginTable, getLoginTable, removeLoginTable } from '@/utils/auth'
import { ElMessage } from 'element-plus'

export const useUserStore = defineStore('user', () => {
  // State
  const token = ref(getToken() || '')
  const userInfo = ref(getStoredUserInfo() || null)
  const roles = ref([])
  const loginTable = ref(getLoginTable() || '')

  // Actions
  const loginAction = async (loginForm) => {
    try {
      const { username, password, role } = loginForm
      
      // 根据角色选择登录接口
      let loginApi = null
      let tableName = ''
      if (role === '管理员') {
        tableName = 'users'
        loginApi = login('users', { username, password })
      } else if (role === '用户') {
        tableName = 'yonghu'
        loginApi = login('yonghu', { username, password })
      } else if (role === '维修工') {
        tableName = 'weixiugong'
        loginApi = login('weixiugong', { username, password })
      }
      
      const res = await loginApi
      if (res.code === 0) {
        token.value = res.token
        setToken(res.token)
        loginTable.value = tableName
        setLoginTable(tableName)
        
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
      if (!loginTable.value) return
      const res = await getUserInfo(loginTable.value)
      if (res.code === 0) {
        userInfo.value = res.data
        setUserInfo(res.data)
        roles.value = [res.data.role || '用户']
      }
    } catch (error) {
      console.error('获取用户信息失败', error)
    }
  }

  const logoutAction = async () => {
    try {
      if (loginTable.value) {
        await logout(loginTable.value)
      }
      token.value = ''
      userInfo.value = null
      roles.value = []
      loginTable.value = ''
      removeToken()
      removeUserInfo()
      removeLoginTable()
      ElMessage.success('退出成功')
    } catch (error) {
      console.error('退出失败', error)
      // 即使退出接口失败，也清除本地数据
      token.value = ''
      userInfo.value = null
      roles.value = []
      loginTable.value = ''
      removeToken()
      removeUserInfo()
      removeLoginTable()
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

