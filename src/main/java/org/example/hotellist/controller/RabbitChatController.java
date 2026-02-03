package org.example.hotellist.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.hotellist.dto.ChatRequest;
import org.example.hotellist.dto.ChatResponse;
import org.example.hotellist.service.AiChatService;
import org.example.hotellist.service.ChatHistoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rabbit")
@RequiredArgsConstructor
@Slf4j
public class RabbitChatController {

    private final AiChatService aiChatService;
    private final ChatHistoryService chatHistoryService;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String sessionId = request.getSessionId();
        String userMessage = request.getMessage();

        log.info("RabbitChat 요청 수신 - sessionId={}, hasMessage={}", sessionId, userMessage != null);

        try {
            if (userMessage == null || userMessage.trim().isEmpty()) {
                log.warn("빈 메시지 요청 - sessionId={}", sessionId);
                return new ChatResponse("메시지를 입력해주세요.", false, "Empty message");
            }

            String aiReply = aiChatService.getChatResponse(userMessage);
            log.info("RabbitChat 응답 성공 - sessionId={}, replyLength={}", sessionId,
                    aiReply != null ? aiReply.length() : 0);
            chatHistoryService.saveHistory(sessionId, userMessage, aiReply, true, null, null);
            return new ChatResponse(aiReply, true);

        } catch (Exception e) {
            log.error("RabbitChat 처리 중 예외 발생 - sessionId={}", sessionId, e);
            chatHistoryService.saveHistory(sessionId, userMessage, null, false, e.getMessage(), null);
            return new ChatResponse(
                    "죄송합니다. 일시적인 오류가 발생했습니다. 잠시 후 다시 시도해주세요.",
                    false,
                    e.getMessage());
        }
    }
}


