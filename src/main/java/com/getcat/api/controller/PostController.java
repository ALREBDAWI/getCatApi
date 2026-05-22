package com.getcat.api.controller;


import com.getcat.api.dto.PostRequestDTO;
import com.getcat.api.dto.PostResponseDTO;
import com.getcat.api.model.Post;
import com.getcat.api.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;
    @GetMapping("/all-posts")
    public List<PostResponseDTO> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/{id}")
    public Post getPostById(@PathVariable Integer id) {
        return postService.getPostById(id);
    }

    @PostMapping("/create_post")
    public PostResponseDTO createPost(@RequestBody PostRequestDTO postRequestDTO,
                                      Authentication authentication
                                    ){
        String email = authentication.getName();
        return postService.createPost(postRequestDTO, email);
    }

    @PutMapping("/{id}")
    public Post updatePost(@RequestBody Integer id, Post post) {
        return postService.updatePost(id,post);
    }

    @DeleteMapping("/{id}")
    public void softDeletePost(@PathVariable Integer id) {
        postService.hardDeletePost(id);
    }

    @DeleteMapping
    public void HardDeletePost(@RequestBody Integer id) {
        postService.hardDeletePost(id);
    }
}
