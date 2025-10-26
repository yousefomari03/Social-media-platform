package com.example.posting_website_backend.mapper;

import com.example.posting_website_backend.model.Post;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class PostMapper implements RowMapper<Post> {

    @Override
    public Post mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Post(rs.getLong("PostId"),
                rs.getLong("user_Id"),
                rs.getString("content"),
                rs.getTimestamp("created_at")
        );
    }
}
