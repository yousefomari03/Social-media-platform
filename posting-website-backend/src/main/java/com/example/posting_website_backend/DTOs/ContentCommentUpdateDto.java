package com.example.posting_website_backend.DTOs;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ContentCommentUpdateDto {
    private long commentid;
    private String newContent;

    public ContentCommentUpdateDto(long commentid, String newContent) {
        this.commentid = commentid;
        this.newContent = newContent;
    }
}
