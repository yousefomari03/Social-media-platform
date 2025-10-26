package com.example.posting_website_backend.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Friendships {
    private long id;          // Optional: DB primary key
    private long senderId;
    private long receiverId;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Friendships() {
    }

    public Friendships(long senderId, long receiverId, String status) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.status = status;
    }

    public Friendships(long id, long senderId, long receiverId, String status,
                       LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}