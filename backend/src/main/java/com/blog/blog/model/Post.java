package com.blog.blog.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

// @Entity  = menandakan class ini adalah tabel di database
// @Table   = menentukan nama tabelnya adalah "posts"
// @Data    = Lombok otomatis buat getter, setter, toString, dll
@Entity
@Table(name = "posts")
@Data
public class Post {

    // @Id = kolom ini adalah Primary Key
    // @GeneratedValue = nilainya auto-increment (1, 2, 3, ...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // nullable = false artinya kolom ini WAJIB diisi (NOT NULL)
    @Column(nullable = false)
    private String title;

    // columnDefinition = "TEXT" agar bisa menyimpan teks panjang
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    // Nilai default: waktu saat data dibuat
    private LocalDateTime createdAt = LocalDateTime.now();
}