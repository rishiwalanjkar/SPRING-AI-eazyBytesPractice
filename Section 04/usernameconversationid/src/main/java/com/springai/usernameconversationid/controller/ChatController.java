package com.springai.usernameconversationid.controller;

import com.springai.usernameconversationid.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Slf4j
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam String message, @RequestHeader String username) {
        log.trace("ChatController::chat() execution started...");
        String response = chatService.chat(message, username);
        log.trace("ChatController::chat() execution started...");

        return ResponseEntity.ok(response);
    }
}
