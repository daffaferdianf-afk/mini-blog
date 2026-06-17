package com.blog.blog.controller;

import com.blog.blog.model.Post;
import com.blog.blog.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController    = class ini adalah REST API Controller
// @RequestMapping   = semua endpoint diawali dengan /api/posts
// @CrossOrigin("*") = izinkan request dari semua origin (termasuk frontend di port 3000)
@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*")
public class PostController {

    // @Autowired = Spring otomatis inject instance PostRepository
    @Autowired
    private PostRepository postRepository;

    // GET /api/posts → ambil semua artikel
    @GetMapping
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // POST /api/posts → tambah artikel baru
    // @RequestBody = data artikel dikirim dalam format JSON di body request
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postRepository.save(post);
    }

    // GET /api/posts/{id} → ambil satu artikel berdasarkan id
    // @PathVariable = ambil nilai {id} dari URL
    @GetMapping("/{id}")
    public Post getPostById(@PathVariable Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post tidak ditemukan"));
    }
}