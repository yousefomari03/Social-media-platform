package com.example.posting_website_backend.repository;


import com.example.posting_website_backend.DTOs.FriendshipsRequestDto;
import com.example.posting_website_backend.DTOs.UserResponseDto;
import com.example.posting_website_backend.mapper.FriendshipsMapper;
import com.example.posting_website_backend.model.Friendships;
import com.example.posting_website_backend.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FriendshipsRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private FriendshipsMapper friendshipsMapper;

    public void sendFriendRequest(FriendshipsRequestDto dto) {
        jdbcTemplate.update(
                "INSERT INTO friendships (sender_id, receiver_id) VALUES (?, ?)",
                dto.getSenderId(),
                dto.getReceiverId()

        );
    }

    public List<Friendships> getIncomingRequests(long receiver_id) {
        return jdbcTemplate.query("SELECT * FROM friendships WHERE receiver_id = ? AND status = 'pending' ",
                new Object[]{receiver_id}, friendshipsMapper);

    }
    public void acceptFriendRequest(long requestId, String accepted){
        jdbcTemplate.update("UPDATE friendships SET status = 'accepted', updated_at = CURRENT_TIMESTAMP WHERE id = ?",
                requestId);
    }




}
