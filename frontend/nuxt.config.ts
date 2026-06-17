// nuxt.config.ts
export default defineNuxtConfig({
  compatibilityDate: '2025-07-15',
  devtools: { enabled: true },

  // Konfigurasi untuk integrasi API Blog
  runtimeConfig: {
    public: {
      apiBase: 'http://localhost:8080/api'
    }
  }
})