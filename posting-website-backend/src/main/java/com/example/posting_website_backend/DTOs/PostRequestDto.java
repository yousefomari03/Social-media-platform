package com.example.posting_website_backend.DTOs;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostRequestDto {
    private long user_Id;
    private String content;

    public PostRequestDto(long user_Id, String content) {
        this.user_Id = user_Id;
        this.content = content;
    }
}

