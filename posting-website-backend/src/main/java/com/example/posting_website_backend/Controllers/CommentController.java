package com.example.posting_website_backend.Controllers;

import com.example.posting_website_backend.DTOs.CommentRequestDto;
import com.example.posting_website_backend.DTOs.ContentCommentUpdateDto;
import com.example.posting_website_backend.model.Comment;
import com.example.posting_website_backend.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CommentController {
    @Autowired
    CommentService commentService;

    @PostMapping("/comment")
    public void createComment(@RequestBody CommentRequestDto dto) {
        commentService.createComment(dto);
    }

    @GetMapping("/comment/{post_Id}")
    public List<Comment> getAllCommentsByPostId(@PathVariable long post_Id) {
        return commentService.getAllCommentsByPostId(post_Id);

    }
    @DeleteMapping("/comment/{comment_Id}")
    public void deleteComment( @PathVariable long comment_Id){

        commentService.deleteComment(comment_Id);
    }
    @PutMapping("/comment")
    public void updateComment(@RequestBody ContentCommentUpdateDto dto) {

        if (dto.getNewContent() == null || dto.getNewContent().trim().isEmpty()) {
            throw new IllegalArgumentException("Comment content cannot be empty.");
        }
        commentService.updateComment(dto);
    }

}
