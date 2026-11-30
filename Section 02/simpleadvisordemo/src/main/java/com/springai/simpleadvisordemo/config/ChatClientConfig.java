package com.springai.simpleadvisordemo.config;

import com.springai.simpleadvisordemo.advisor.TokenUsageAdvisor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.util.List;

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
                .defaultAdvisors(List.of(new SimpleLoggerAdvisor(), new TokenUsageAdvisor()))
                .defaultOptions(OpenAiChatOptions.builder().model("gpt-5.4-mini").temperature(0.8))
                .build();
    }
}
