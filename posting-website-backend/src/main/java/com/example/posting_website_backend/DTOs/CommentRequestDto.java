package com.example.posting_website_backend.DTOs;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CommentRequestDto {

    private long post_Id;
    private String content;

    public CommentRequestDto(long post_Id, String content) {
        this.post_Id = post_Id;
        this.content = content;
    }
}
