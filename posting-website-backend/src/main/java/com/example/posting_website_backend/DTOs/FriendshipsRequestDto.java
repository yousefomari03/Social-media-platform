package com.example.posting_website_backend.DTOs;


import lombok.Getter;
import lombok.Setter;

import java.security.SecureRandom;

@Getter
@Setter
public class FriendshipsRequestDto {
    private long  senderId;
    private long receiverId;
    private String status;

    public FriendshipsRequestDto(long senderId, long receiverId, String status) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.status = status;
    }
}
