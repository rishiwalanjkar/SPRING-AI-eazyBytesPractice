package com.springai.promptstuffing.service.impl;

import com.springai.promptstuffing.service.HRAssistantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class HRAssistantServiceImpl implements HRAssistantService {

    private final ChatClient chatClient;

    @Value("classpath:/templates/prompts/HRAssistantStuff.st")
    private Resource hrAssistantStuff;

    @Override
    public String ask(String question) {
        return chatClient
                .prompt()
                .system(hrAssistantStuff)
                .user(question)
                .call()
                .content();
    }
}
