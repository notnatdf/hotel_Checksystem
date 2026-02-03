package org.example.hotellist.service;

import lombok.RequiredArgsConstructor;
import org.example.hotellist.mapper.ChatHistoryMapper;
import org.example.hotellist.model.ChatHistory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatHistoryService {

    private final ChatHistoryMapper chatHistoryMapper;

    public void saveHistory(String sessionId,
                            String userMessage,
                            String aiReply,
                            boolean success,
                            String error,
                            String provider) {
        ChatHistory history = new ChatHistory();
        history.setSessionId(sessionId);
        history.setUserMessage(userMessage);
        history.setAiReply(aiReply);
        history.setSuccess(success);
        history.setError(error);
        history.setProvider(provider);
        history.setCreatedAt(LocalDateTime.now());

        chatHistoryMapper.insertChatHistory(history);
    }

    public List<ChatHistory> getHistoryBySessionId(String sessionId) {
        return chatHistoryMapper.findBySessionId(sessionId);
    }
}

