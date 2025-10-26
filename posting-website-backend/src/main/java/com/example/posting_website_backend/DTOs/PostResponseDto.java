package com.example.posting_website_backend.DTOs;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;


@Setter
@Getter
public class PostResponseDto {
    private long user_Id;
    private String content;
    private Timestamp createdAt;

}
