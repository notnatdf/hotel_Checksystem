package org.example.hotellist.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatHistory {
    private Long id;
    private String sessionId;
    private String userMessage;
    private String aiReply;
    private Boolean success;
    private String error;
    private String provider;
    private LocalDateTime createdAt;
}

