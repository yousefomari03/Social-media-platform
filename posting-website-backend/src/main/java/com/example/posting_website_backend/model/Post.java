package com.example.posting_website_backend.model;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter

public class Post {

    private Long postId;
    private Long userId;
    private String content;
    private Timestamp createdAt;


    public Post() {

    }

    public Post(Long postId,Long user_Id ,String content, Timestamp createdAt) {
        this.postId = postId;
        this.userId = user_Id;
        this.createdAt = createdAt;
        this.content = content;
    }



}

