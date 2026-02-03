package org.example.hotellist.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.hotellist.model.ChatHistory;

import java.util.List;

@Mapper
public interface ChatHistoryMapper {

    void insertChatHistory(ChatHistory history);

    List<ChatHistory> findBySessionId(String sessionId);
}

