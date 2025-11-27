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

