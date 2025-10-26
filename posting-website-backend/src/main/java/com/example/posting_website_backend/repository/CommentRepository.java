package com.example.posting_website_backend.repository;


import com.example.posting_website_backend.DTOs.CommentRequestDto;
import com.example.posting_website_backend.mapper.CommentMapper;
import com.example.posting_website_backend.model.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CommentRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private CommentMapper commentMapper;

    public void createComment(CommentRequestDto dto) {
        jdbcTemplate.update("INSERT INTO comment(post_Id,content) values(?,?)",
                dto.getPost_Id(),
                dto.getContent());
    }

    public List<Comment> getAllCommentsByPostId(long postId) {

        return jdbcTemplate.query("SELECT * FROM comment WHERE post_id = ?", new Object[]{postId}, commentMapper);
    }

    public void deleteComment(long commentid) {

        jdbcTemplate.update("DELETE FROM comment WHERE commentid = ?",

                commentid);
    }

    public void updateComment(long commentid, String newContent) {
        jdbcTemplate.update("UPDATE comment SET content = ? WHERE commentid = ?",
                newContent,
                commentid
        );
    }



}
