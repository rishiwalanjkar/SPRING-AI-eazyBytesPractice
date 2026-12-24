package com.springai.ragdemo.controller;

import com.springai.ragdemo.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rag")
@RequiredArgsConstructor
@Slf4j
public class RagController {

    private final ChatService chatService;

    @GetMapping("/random/chat")
    public ResponseEntity<String> randomChat(@RequestParam String username, @RequestParam String message) {
        log.trace("RagController::randomChat() execution started...");
        String response = chatService.randomChat(username, message);
        log.trace("RagController::randomChat() execution ended...");

        return ResponseEntity.ok(response);
    }
}
