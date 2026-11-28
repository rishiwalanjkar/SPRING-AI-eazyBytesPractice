package com.springai.simpleadvisordemo.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
@Slf4j
public class ChatClientConfig {

    @Value("classpath:/templates/prompts/SystemStuff.st")
    private Resource systemDefault;

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
        log.trace("ChatClientConfig::chatClient() is initializing..");

        return chatClientBuilder
                .defaultSystem(systemDefault)
                .build();
    }
}
