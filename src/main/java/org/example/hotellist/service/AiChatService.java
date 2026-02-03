package org.example.hotellist.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class AiChatService {

    // Anthropic 설정 (유료 API)
    @Value("${anthropic.api.key:}")
    private String anthropicApiKey;

    @Value("${anthropic.api.url:https://api.anthropic.com/v1/messages}")
    private String anthropicApiUrl;

    @Value("${anthropic.model:claude-3-5-sonnet-20241022}")
    private String anthropicModel;

    /**
     * AI 공급자 선택
     * - mock : 외부 API 없이 로컬 모의 응답 (기본값, 사실상 무료 모드)
     * - anthropic : Anthropic Claude API 호출
     */
    @Value("${ai.provider:mock}")
    private String provider;

    @Value("${ai.system-prompt:당신은 그랜드 호텔의 친절한 토끼 매니저입니다. 고객의 질문에 정중하고 도움이 되는 답변을 제공하세요. 객실 예약, 체크인/체크아웃, 호텔 시설 등에 대한 질문에 답변할 수 있습니다.}")
    private String systemPrompt;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String getChatResponse(String userMessage) {
        log.info("AI 요청 시작 - provider={}, messageLength={}", provider,
                userMessage != null ? userMessage.length() : 0);

        // 1. 모의(mock) 모드 또는 키 미설정: 외부 API 없이 무료 동작
        if ("mock".equalsIgnoreCase(provider) || anthropicApiKey == null || anthropicApiKey.isEmpty()) {
            log.debug("AI 모의 모드 동작 (외부 API 호출 없음)");
            return buildMockReply(userMessage);
        }

        // 2. Anthropic 호출
        try {
            long start = System.currentTimeMillis();

            ObjectNode requestBody = objectMapper.createObjectNode();
            requestBody.put("model", anthropicModel);
            requestBody.put("max_tokens", 1024);

            // system message
            ArrayNode systemArray = objectMapper.createArrayNode();
            ObjectNode systemMessage = objectMapper.createObjectNode();
            systemMessage.put("type", "text");
            systemMessage.put("text", systemPrompt);
            systemArray.add(systemMessage);
            requestBody.set("system", systemArray);

            // user message
            ArrayNode messagesArray = objectMapper.createArrayNode();
            ObjectNode userMessageNode = objectMapper.createObjectNode();
            userMessageNode.put("role", "user");

            ArrayNode contentArray = objectMapper.createArrayNode();
            ObjectNode contentNode = objectMapper.createObjectNode();
            contentNode.put("type", "text");
            contentNode.put("text", userMessage);
            contentArray.add(contentNode);

            userMessageNode.set("content", contentArray);
            messagesArray.add(userMessageNode);
            requestBody.set("messages", messagesArray);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("x-api-key", anthropicApiKey);
            headers.set("anthropic-version", "2023-06-01");

            HttpEntity<String> entity = new HttpEntity<>(requestBody.toString(), headers);

            ResponseEntity<String> response = restTemplate.exchange(
                    anthropicApiUrl,
                    HttpMethod.POST,
                    entity,
                    String.class);

            long elapsed = System.currentTimeMillis() - start;
            log.info("AI API 호출 완료 - status={}, elapsedMs={}", response.getStatusCode(), elapsed);

            if (response.getStatusCode() == HttpStatus.OK) {
                ObjectNode responseBody = (ObjectNode) objectMapper.readTree(response.getBody());
                ArrayNode content = (ArrayNode) responseBody.get("content");
                if (content != null && content.size() > 0) {
                    String reply = content.get(0).get("text").asText();
                    log.debug("AI 응답 수신 - replyLength={}", reply != null ? reply.length() : 0);
                    return reply;
                }
            }

            log.warn("AI 응답 파싱 실패 또는 content 비어있음");
            return "AI 응답을 받지 못했습니다. 잠시 후 다시 시도해주세요.";

        } catch (Exception e) {
            log.error("AI 서비스 연결 중 오류 발생", e);
            return "AI 서비스 연결 중 오류가 발생했습니다: " + e.getMessage();
        }
    }

    /**
     * 외부 API 없이 동작하는 모의 응답 생성기 (무료 모드).
     */
    private String buildMockReply(String userMessage) {
        if (userMessage == null || userMessage.isBlank()) {
            return "안녕하세요, 그랜드 호텔 토끼 매니저입니다. 객실 문의나 체크인/체크아웃 관련해서 무엇이든 물어보세요.";
        }
        return """
                (모의 응답입니다 – 실제 AI API 없이 동작 중)

                손님, 말씀해 주신 내용은 다음과 같아요:
                "%s"

                현재 데모 모드이기 때문에 구체적인 예약 시스템 연동은 없지만,
                - 객실 유형/가격이 궁금하시면 층수와 인원수를 알려주시고,
                - 체크인/체크아웃 시간 조정이 필요하시면 원하는 시간을 적어주시면,
                실제 운영 환경에서는 여기에 맞춰 안내 드리도록 설계할 수 있습니다.
                """.formatted(userMessage.trim());
    }
}

