package com.example.posting_website_backend.service;


import com.example.posting_website_backend.DTOs.FriendshipsRequestDto;
import com.example.posting_website_backend.model.Friendships;
import com.example.posting_website_backend.repository.FriendshipsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FriendshipsService {

    @Autowired
    FriendshipsRepository friendshipsRepository;

    public void sendFriendRequest(FriendshipsRequestDto dto) {
        friendshipsRepository.sendFriendRequest(dto);
    }

    public List<Friendships> getIncomingRequests(long receiver_id) {
        return friendshipsRepository.getIncomingRequests(receiver_id);
    }
    public void acceptFriendRequest(long requestId){
        friendshipsRepository.acceptFriendRequest(requestId,"accepted");
    }
}
