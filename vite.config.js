import { defineConfig } from 'vite'
import { resolve } from 'path'
import { readdirSync } from 'fs'

const scssDir = resolve(__dirname, 'src/main/resources/static/scss')

const input = Object.fromEntries(
  readdirSync(scssDir)
    .filter(f => f.endsWith('.scss') && !f.startsWith('_'))
    .map(f => [f.replace('.scss', ''), resolve(scssDir, f)])
)

export default defineConfig({
  css: {
    preprocessorOptions: {
      scss: {
        quietDeps: true,
      },
    },
  },
  build: {
    outDir: 'src/main/resources/static/css',
    emptyOutDir: true,
    cssMinify: true,
    rollupOptions: {
      input,
      output: {
        assetFileNames: '[name][extname]',
      },
    },
  },
})
