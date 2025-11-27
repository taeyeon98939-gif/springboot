import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { resolve } from 'path'

// https://vitejs.dev/config/
export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src')
    }
  },
  server: {
    host: '0.0.0.0',
    port: 5173,
    proxy: {
      '/springbootrxw1g': {
        target: 'http://localhost:8080',
        changeOrigin: false,
        secure: false,
        // 不需要重写路径，因为后端已经有 context-path
      }
    }
  }
})
