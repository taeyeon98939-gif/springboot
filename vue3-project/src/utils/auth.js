import storage from './storage'

const TOKEN_KEY = 'Token'
const USER_INFO_KEY = 'userInfo'
const LOGIN_TABLE_KEY = 'loginTable'

export function getToken() {
  return storage.get(TOKEN_KEY) || ''
}

export function setToken(token) {
  storage.set(TOKEN_KEY, token)
}

export function removeToken() {
  storage.remove(TOKEN_KEY)
}

export function getUserInfo() {
  return storage.getObj(USER_INFO_KEY)
}

export function setUserInfo(userInfo) {
  storage.set(USER_INFO_KEY, userInfo)
}

export function removeUserInfo() {
  storage.remove(USER_INFO_KEY)
}

export function getLoginTable() {
  return storage.get(LOGIN_TABLE_KEY) || ''
}

export function setLoginTable(tableName) {
  storage.set(LOGIN_TABLE_KEY, tableName)
}

export function removeLoginTable() {
  storage.remove(LOGIN_TABLE_KEY)
}

// 权限检查函数
export function isAuth(tableName, buttonName) {
  // 从菜单配置中获取当前用户的按钮权限
  // 这里需要结合菜单状态管理来实现
  // 暂时返回 true，后续在菜单模块中完善
  return true
}

