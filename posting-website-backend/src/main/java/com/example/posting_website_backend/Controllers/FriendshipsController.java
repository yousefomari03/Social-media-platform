package com.example.posting_website_backend.Controllers;

import com.example.posting_website_backend.DTOs.FriendshipsRequestDto;
import com.example.posting_website_backend.model.Friendships;
import com.example.posting_website_backend.service.FriendshipsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FriendshipsController {
    @Autowired
    FriendshipsService friendshipsService;

    @PostMapping("Friendships")
    public void sendFriendRequest(@RequestBody FriendshipsRequestDto dto) {
        friendshipsService.sendFriendRequest(dto);
    }
    @GetMapping("Friendships/{receiver_id}")
    public List<Friendships> getIncomingRequests(@PathVariable long receiver_id){
        return friendshipsService.getIncomingRequests(receiver_id);
    }
    @PutMapping("Friendships/{requestId}")
    public void acceptFriendRequest( @PathVariable long requestId){
        friendshipsService.acceptFriendRequest(requestId);
    }

}
