package com.example.posting_website_backend.mapper;

import com.example.posting_website_backend.model.Comment;
import com.example.posting_website_backend.model.Post;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class CommentMapper implements RowMapper<Comment> {

    @Override
    public Comment mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Comment(rs.getLong("commentId"),
                rs.getLong("Post_id"),
                rs.getString("content"),
                rs.getTimestamp("created_at")
        );
    }

//    rs.getLong("commentId"),
//            rs.getLong("Post_id"),
//            rs.getString("content"),
//            rs.getTimestamp("created_at")
}
