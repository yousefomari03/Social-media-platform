package com.example.posting_website_backend.mapper;

import com.example.posting_website_backend.model.Friendships;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class FriendshipsMapper implements RowMapper<Friendships> {

    @Override
    public Friendships mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Friendships(
                rs.getLong("id"),
                rs.getLong("sender_id"),
                rs.getLong("receiver_id"),
                rs.getString("status"),
                rs.getTimestamp("created_at").toLocalDateTime(),
                rs.getTimestamp("updated_at").toLocalDateTime()
        );
    }
}
