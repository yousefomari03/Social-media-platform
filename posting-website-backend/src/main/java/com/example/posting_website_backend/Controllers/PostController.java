package com.example.posting_website_backend.Controllers;

import com.example.posting_website_backend.DTOs.ContentPostDto;
import com.example.posting_website_backend.DTOs.PostRequestDto;
import com.example.posting_website_backend.model.Post;
import com.example.posting_website_backend.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {
    @Autowired
    PostService postService;

    @GetMapping("/post/{user_id}")
    public List<Post> getPostByUserId(@PathVariable long user_id) {
        return postService.getPostByUserId(user_id);

    }

    @GetMapping("/post")
    public List<Post> getAllPost() {
        return postService.findAllRecentPosts();
    }

    @PostMapping("/post")
    public void creatPost(@RequestBody PostRequestDto dto) {
        postService.creatPost(dto);
    }

    @DeleteMapping("/post/{postId}")
    public void deletePost(@PathVariable long postId) {
        postService.deletePost(postId);
    }
    @PutMapping("/post")
    public void updatePost(@RequestBody ContentPostDto dto){
        postService.updatePost(dto);
    }


}
