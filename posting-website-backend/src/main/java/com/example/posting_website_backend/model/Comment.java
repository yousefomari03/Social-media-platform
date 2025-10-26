package com.example.posting_website_backend.model;


import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;


@Setter
@Getter
public class Comment {
    private long commentId;
    private long postId;
    private String content;
    private Timestamp createdAt;

    public Comment() {
    }

    public Comment( long commentId,long postId, String content, Timestamp createdAt) {
        this.commentId= commentId;
        this.postId = postId;
        this.content = content;
        this.createdAt = createdAt;
    }
}
