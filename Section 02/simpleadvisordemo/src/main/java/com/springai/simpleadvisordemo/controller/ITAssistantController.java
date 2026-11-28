package com.springai.simpleadvisordemo.controller;

import com.springai.simpleadvisordemo.service.ITAssistantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/it/assistant")
@Slf4j
@RequiredArgsConstructor
public class ITAssistantController {

    private final ITAssistantService itAssistantService;

    @GetMapping("/ask")
    public ResponseEntity<Flux<String>> ask(@RequestParam String question) {
        log.trace("ITAssistantController::ask() execution started...");
        Flux<String> response = itAssistantService.ask(question);
        log.trace("ITAssistantController::ask() execution started...");

        return ResponseEntity.ok(response);
    }

}
