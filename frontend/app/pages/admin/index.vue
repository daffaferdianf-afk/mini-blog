<template>
  <div style="max-width: 900px; margin: 40px auto; padding: 20px; font-family: sans-serif; color: #333;">
    <h2 style="border-bottom: 2px solid #eee; padding-bottom: 10px;">
      {{ isEditing ? 'Edit Artikel' : 'Tambah Artikel Baru' }}
    </h2>
    
    <form @submit.prevent="handleSubmit" style="display: flex; flex-direction: column; gap: 15px; background: #f9f9f9; padding: 20px; border-radius: 8px; margin-bottom: 40px;">
      <div>
        <label style="display: block; margin-bottom: 5px; font-weight: bold;">Judul Artikel:</label>
        <input 
          v-model="form.title" 
          type="text" 
          placeholder="Masukkan judul artikel..." 
          required 
          style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;"
        />
      </div>

      <div>
        <label style="display: block; margin-bottom: 5px; font-weight: bold;">Konten Artikel:</label>
        <textarea 
          v-model="form.content" 
          rows="5" 
          placeholder="Tuliskan isi konten artikel di sini..." 
          required 
          style="width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; resize: vertical; box-sizing: border-box;"
        ></textarea>
      </div>

      <div style="display: flex; gap: 10px;">
        <button 
          type="submit" 
          :disabled="loading"
          style="flex: 1; padding: 12px; border: none; border-radius: 4px; color: white; cursor: pointer; font-weight: bold;"
          :style="{ backgroundColor: isEditing ? '#3498db' : '#2ecc71' }"
        >
          {{ loading ? 'Memproses...' : (isEditing ? 'Simpan Perubahan' : 'Publikasikan Artikel') }}
        </button>
        
        <button 
          v-if="isEditing" 
          type="button" 
          @click="cancelEdit"
          style="padding: 12px 20px; background-color: #95a5a6; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;"
        >
          Batal
        </button>
      </div>
    </form>

    <p v-if="message" style="padding: 12px; border-radius: 4px; text-align: center; font-weight: bold; margin-bottom: 20px;"
       :style="message.includes('❌') ? { backgroundColor: '#fdebd0', color: '#e67e22' } : { backgroundColor: '#e8f8f5', color: '#27ae60' }">
      {{ message }}
    </p>

    <h3 style="margin-top: 20px;">Kelola Artikel Yang Sudah Ada</h3>
    <div style="overflow-x: auto;">
      <table style="width: 100%; border-collapse: collapse; margin-top: 10px; text-align: left;">
        <thead>
          <tr style="background-color: #34495e; color: white;">
            <th style="padding: 12px; border: 1px solid #ddd; width: 8%;">ID</th>
            <th style="padding: 12px; border: 1px solid #ddd; width: 62%;">Judul</th>
            <th style="padding: 12px; border: 1px solid #ddd; width: 30%; text-align: center;">Tindakan</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="post in posts" :key="post.id" style="border-bottom: 1px solid #ddd;">
            <td style="padding: 12px; border: 1px solid #ddd; font-weight: bold;">{{ post.id }}</td>
            <td style="padding: 12px; border: 1px solid #ddd;">{{ post.title }}</td>
            <td style="padding: 12px; border: 1px solid #ddd; text-align: center;">
              <button 
                @click="startEdit(post)" 
                style="padding: 6px 12px; background-color: #f1c40f; color: #333; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; margin-right: 5px;"
              >
                Edit
              </button>
              <button 
                @click="hapusArtikel(post.id)" 
                style="padding: 6px 12px; background-color: #e74c3c; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;"
              >
                Hapus
              </button>
            </td>
          </tr>
          <tr v-if="posts.length === 0">
            <td colspan="3" style="padding: 20px; text-align: center; color: #7f8c8d;">Belum ada artikel di database.</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'

// Ambil konfigurasi API dari nuxt.config.ts (http://localhost:8080/api)
const config = useRuntimeConfig()
const apiBase = config.public.apiBase

// State Data
const posts = ref([])
const form = ref({ title: '', content: '' })
const loading = ref(false)
const message = ref('')

// State Mode Edit
const isEditing = ref(false)
const editId = ref(null)

// 1. Ambil daftar artikel saat halaman dibuka (Read)
const fetchPosts = async () => {
  try {
    posts.value = await $fetch(`${apiBase}/posts`)
  } catch (error) {
    console.error(error)
    message.value = '❌ Gagal mengambil data artikel dari backend.'
  }
}

onMounted(() => {
  fetchPosts()
})

// 2. Fungsi Utama saat Tombol Submit ditekan (Create / Update)
const handleSubmit = async () => {
  loading.value = true
  message.value = ''

  try {
    if (isEditing.value) {
      // Jalankan logika Edit (Menggunakan POST/PUT sesuai dengan endpoint Spring Boot Anda)
      // Catatan: Karena Spring Boot Controller Anda menggunakan @PostMapping tanpa validasi ID baru, 
      // kita mengirimkan ID lama di dalam body agar menimpa data yang lama secara otomatis.
      await $fetch(`${apiBase}/posts`, {
        method: 'POST',
        body: {
          id: editId.value,
          title: form.value.title,
          content: form.value.content
        }
      })
      message.value = 'Artikel berhasil diperbarui!'
    } else {
      // Jalankan logika Tambah Baru
      await $fetch(`${apiBase}/posts`, {
        method: 'POST',
        body: form.value
      })
      message.value = 'Artikel baru berhasil diterbitkan!'
    }

    // Reset Form dan Refresh Tabel Data
    cancelEdit()
    await fetchPosts()
  } catch (error) {
    console.error(error)
    message.value = '❌ Terjadi kesalahan sistem. Periksa koneksi backend.'
  } finally {
    loading.value = false
  }
}

// 3. Fungsi memicu mode Edit ketika tombol "Edit" di tabel ditekan
const startEdit = (post) => {
  isEditing.value = true
  editId.value = post.id
  form.value.title = post.title
  form.value.content = post.content
  message.value = `Mengedit artikel ID: ${post.id}`
  window.scrollTo({ top: 0, behavior: 'smooth' }) // Otomatis scroll ke atas (ke arah form)
}

// 4. Fungsi membatalkan mode edit
const cancelEdit = () => {
  isEditing.value = false
  editId.value = null
  form.value.title = ''
  form.value.content = ''
}

// 5. Fungsi untuk menghapus artikel
const hapusArtikel = async (id) => {
  if (confirm(`Apakah Anda yakin ingin menghapus artikel dengan ID ${id}?`)) {
    try {
      // Menembak endpoint DELETE ke Spring Boot (Sesuaikan jika backend Anda mendukung DELETE)
      await $fetch(`${apiBase}/posts/${id}`, {
        method: 'DELETE'
      })
      message.value = 'Artikel berhasil dihapus!'
      await fetchPosts() // Refresh data tabel
    } catch (error) {
      console.error(error)
      // Jika di backend Controller Anda belum ditambahkan method @DeleteMapping, 
      // baris catch ini akan terpicu.
      message.value = 'Gagal menghapus. Pastikan Backend sudah memiliki fitur @DeleteMapping.'
    }
  }
}
</script>