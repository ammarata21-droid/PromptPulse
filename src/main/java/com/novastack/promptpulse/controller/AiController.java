package com.novastack.promptpulse.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestHeader;
import reactor.core.publisher.Flux;
import com.novastack.promptpulse.service.AiAssistantService;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiAssistantService aiAssistantService;

    public AiController(AiAssistantService aiAssistantService) {
        this.aiAssistantService = aiAssistantService;
    }

    @PostMapping("/ask")
    public String ask(@RequestBody AiRequest request) {
        return aiAssistantService.ask(
                request.getQuestion(),
                request.getConversationId()
        );
    }

    public static class AiRequest {

        private String question;
        private String conversationId;

        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }

        public String getConversationId() {
            return conversationId;
        }

        public void setConversationId(String conversationId) {
            this.conversationId = conversationId;
        }
    }
    @GetMapping(value = "/stream", produces = "text/event-stream")
    public Flux<String> stream(
            @RequestParam String question,
            @RequestParam String conversationId) {

        return aiAssistantService.stream(question, conversationId);
    }}

