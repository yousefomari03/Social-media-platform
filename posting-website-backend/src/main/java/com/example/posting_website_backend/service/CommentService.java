package com.example.posting_website_backend.service;


import com.example.posting_website_backend.DTOs.CommentRequestDto;
import com.example.posting_website_backend.DTOs.ContentCommentUpdateDto;
import com.example.posting_website_backend.model.Comment;
import com.example.posting_website_backend.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    @Autowired
    CommentRepository commentRepository;

    public void createComment(CommentRequestDto dto) {
        commentRepository.createComment(dto);
    }

    public List<Comment> getAllCommentsByPostId(long post_Id) {
        return commentRepository.getAllCommentsByPostId(post_Id);
    }

    public void deleteComment( long comment_id) {
        commentRepository.deleteComment( comment_id);
    }

    public void updateComment(ContentCommentUpdateDto dto) {

        if (dto.getNewContent() == null || dto.getNewContent().trim().isEmpty()) {
            throw new IllegalArgumentException("Comment content cannot be empty.");
        }
        commentRepository.updateComment(dto.getCommentid(), dto.getNewContent());


    }


}
