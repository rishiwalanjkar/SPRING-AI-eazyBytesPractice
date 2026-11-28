package com.springai.promptstuffing.controller;

import com.springai.promptstuffing.service.HRAssistantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hr")
@Slf4j
@RequiredArgsConstructor
public class PromptStuffingController {
    private final HRAssistantService hrAssistantService;

    @GetMapping("/ask")
    public ResponseEntity<String> ask(@RequestParam String question) {
        log.trace("PromptStuffingController::ask() execution started...");
        String response = hrAssistantService.ask(question);
        log.trace("PromptStuffingController::ask() execution ended...");
        return ResponseEntity.ok(response);
    }
}
