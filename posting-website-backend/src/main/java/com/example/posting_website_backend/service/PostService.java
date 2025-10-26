package com.example.posting_website_backend.service;

import com.example.posting_website_backend.DTOs.ContentPostDto;
import com.example.posting_website_backend.DTOs.PostRequestDto;
import com.example.posting_website_backend.model.Post;
import com.example.posting_website_backend.repository.PostRepository;
import com.example.posting_website_backend.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    @Autowired
    PostRepository postRepository;

    public List<Post> getPostByUserId(long user_Id){
        return postRepository.getPostByUserId(user_Id);
    }
    public void creatPost(PostRequestDto dto){
        if (dto.getContent() == null || dto.getContent().trim().isEmpty()) {

            throw new IllegalArgumentException("the post must have a word");
        }
        postRepository.creatPost(dto);
    }
    public void deletePost(long postId){
        postRepository.deletePost(postId);
    }
    public List<Post>findAllRecentPosts() {
        return postRepository.findAllRecentPosts();
    }
    public void updatePost(ContentPostDto dto){
        if (dto.getNewContent() == null || dto.getNewContent().trim().isEmpty()) {
            throw new IllegalArgumentException("Comment content cannot be empty.");
        }
        postRepository.updatePost(dto.getPost_id(),dto.getNewContent());

    }
}
