package com.springai.simpleadvisordemo.service.impl;

import com.springai.simpleadvisordemo.service.ITAssistantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
@Slf4j
@Service
public class ITAssistantServiceImpl implements ITAssistantService {

    private final ChatClient chatClient;

    @Override
    public Flux<String> ask(String question) {
        return chatClient
                .prompt()
                .advisors(new SimpleLoggerAdvisor())
                .stream()
                .content();
    }
}
