package com.springai.ragdemo.service.impl;

import com.springai.ragdemo.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    @Value("classpath:templates/prompts/systemPromptRandomDataTemplate.st")
    Resource systemPromptRandomDataTemplate;

    @Override
    public String randomChat(String username, String message) {
        log.trace("ChatServiceImpl::randomChat() execution started...");
        SearchRequest searchRequest = SearchRequest.builder()
                .query(message)
                .topK(3)
                .similarityThreshold(0.5)
                .build();

        List<Document> similarDocuments = vectorStore.similaritySearch(searchRequest);
        String similarContext = similarDocuments.stream().map(Document::getText).collect(Collectors.joining(System.lineSeparator()));
        String response = chatClient
                .prompt()
                .system(promptSystemSpec -> promptSystemSpec.text(systemPromptRandomDataTemplate).param("documents", similarContext))
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, username))
                .user(message)
                .call()
                .content();

        log.trace("ChatServiceImpl::randomChat() execution ended...");

        return response;
    }
}
