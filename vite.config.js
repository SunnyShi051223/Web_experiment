import { defineConfig } from 'vite'
import vue2 from '@vitejs/plugin-vue2'

export default defineConfig({
  plugins: [vue2()],
  root: '.',
  server: {
    port: 5173,
    host: true
  }
})
