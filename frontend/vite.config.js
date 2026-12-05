import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import tailwindcss from '@tailwindcss/vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react(), tailwindcss()],
  server: {
    watch: {
      // The taste-skill kit's screenshots and Chrome profiles live here;
      // their writes must not reload the page.
      ignored: ['**/.taste-skill/**']
    }
  }
})
