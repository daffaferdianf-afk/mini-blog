package com.blog.blog.repository;

import com.blog.blog.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JpaRepository<Post, Long> berarti:
//   - Entity yang dikelola: Post
//   - Tipe Primary Key-nya: Long
//
// Dengan extends JpaRepository, kita OTOMATIS mendapat method:
//   - findAll()      → ambil semua data
//   - findById(id)   → ambil berdasarkan id
//   - save(post)     → simpan/update data
//   - deleteById(id) → hapus data
@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
}