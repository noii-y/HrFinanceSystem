import { defineConfig } from 'vite'
import { resolve } from 'path'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src'),
      '@types': resolve(__dirname, 'src/types'),
      '@mock': resolve(__dirname, 'src/mock')
    }
  },
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8098/',
        changeOrigin: true
        // 如果后端不带 /api 前缀，可开启重写：
        // rewrite: (path) => path.replace(/^\/api/, '')
      }
    }
  }
})