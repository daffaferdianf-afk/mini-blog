<template>
  <div style="font-family: sans-serif; margin: 0; padding: 0;">
    
    <nav style="background-color: #2c3e50; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 5px rgba(0,0,0,0.1);">
      <NuxtLink to="/" style="color: white; text-decoration: none; font-size: 20px; font-weight: bold; letter-spacing: 1px;">
        Mini Blog App
      </NuxtLink>
      
      <div style="display: flex; gap: 20px;">
        <NuxtLink 
          to="/" 
          exact-active-class="active-link"
          style="color: #ecf0f1; text-decoration: none; font-weight: bold; padding: 8px 12px; border-radius: 4px; transition: 0.3s;"
        >
        HOME
        </NuxtLink>
        
        <NuxtLink 
          to="/admin" 
          exact-active-class="active-link"
          style="color: #ecf0f1; text-decoration: none; font-weight: bold; padding: 8px 12px; border-radius: 4px; transition: 0.3s;"
        >
        ADMIN PANEL
        </NuxtLink>
      </div>
    </nav>

    <main style="min-height: calc(100vh - 70px); background-color: #ffffff;">
      <NuxtPage />
    </main>

  </div>
</template>

<style scoped>
/* Style tambahan untuk menandai menu mana yang sedang aktif/diklik */
.router-link-active, .active-link {
  background-color: #34495e !important;
  color: #2ecc71 !important;
}

/* Efek hover saat mouse mendekati menu */
a:hover {
  color: #2ecc71 !important;
}
</style>