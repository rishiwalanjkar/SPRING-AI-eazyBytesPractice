package com.springai.chatmemorywithdefaulconversationid.controller;

import com.springai.chatmemorywithdefaulconversationid.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
@Slf4j
public class ChatController {

    private final ChatService chatService;

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam String message) {
        log.trace("ChatController::chat() execution started...");
        String response = chatService.chat(message);
        log.trace("ChatController::chat() execution ended...");

        return ResponseEntity.ok(response);
    }
}
