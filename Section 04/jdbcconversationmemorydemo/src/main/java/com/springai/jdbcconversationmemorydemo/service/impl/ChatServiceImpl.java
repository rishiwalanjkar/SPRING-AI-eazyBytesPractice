package com.springai.jdbcconversationmemorydemo.service.impl;

import com.springai.jdbcconversationmemorydemo.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RequiredArgsConstructor
@Slf4j
@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    @Override
    public String chat(String username, String message) {
        log.trace("ChatServiceImpl::chat() execution started...");
        String response = chatClient
                            .prompt()
                            .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, username))
                            .user(message)
                            .call()
                            .content();
        log.trace("ChatServiceImpl::chat() execution ended...");

        return response;
    }
}
