package com.example.posting_website_backend.repository;

import com.example.posting_website_backend.DTOs.PostRequestDto;
import com.example.posting_website_backend.DTOs.PostResponseDto;
import com.example.posting_website_backend.DTOs.UserResponseDto;
import com.example.posting_website_backend.mapper.PostMapper;
import com.example.posting_website_backend.mapper.UserMapper;
import com.example.posting_website_backend.model.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.awt.*;
import java.util.List;

@Repository
public class PostRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private PostMapper postMapper;
    @Autowired
    private UserMapper userMapper;

    public List<Post>findAllRecentPosts(){
        return jdbcTemplate.query("SELECT * FROM post ORDER BY created_at DESC", postMapper);
    }
    public List<Post> getPostByUserId(long user_Id){
        return  jdbcTemplate.query("SELECT * FROM post WHERE user_Id = ?", new Object[]{user_Id}, postMapper);

    }
    public void creatPost(PostRequestDto dto){
        jdbcTemplate.update(
                "INSERT INTO Post(user_Id,content) values(?,?)",
                dto.getUser_Id(),
                dto.getContent()
        );
    }
    public void deletePost(long postId){
        jdbcTemplate.update("DELETE FROM post WHERE postId = ?",
                postId);
    }
    public int updatePost(long postId , String newContent){
        return jdbcTemplate.update("UPDATE post SET content = ? WHERE postId = ?",
             newContent,
             postId);
    }

}
