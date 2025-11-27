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

