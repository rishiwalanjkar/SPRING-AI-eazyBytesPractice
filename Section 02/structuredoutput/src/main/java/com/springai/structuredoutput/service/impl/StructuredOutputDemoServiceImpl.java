package com.springai.structuredoutput.service.impl;

import com.springai.structuredoutput.model.CountryCities;
import com.springai.structuredoutput.service.StructuredOutputDemoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Slf4j
@Service
public class StructuredOutputDemoServiceImpl implements StructuredOutputDemoService {

    private final ChatClient chatClient;

    @Override
    public CountryCities getCoutryCities(String question) {
        return chatClient
                .prompt()
                .user(question)
                .call()
                .entity(CountryCities.class);
    }

    @Override
    public List<String> getCities(String question) {
        return chatClient
                .prompt()
                .user(question)
                .call()
                .entity(new ListOutputConverter());
    }

    @Override
    public Map<String, Object> getCityDetails(String question) {
        return chatClient
                .prompt()
                .user(question)
                .call()
                .entity(new MapOutputConverter());
    }

    @Override
    public CountryCities getCountryCitiesBean(String question) {
        return chatClient
                .prompt()
                .user(question)
                .call()
                .entity(new BeanOutputConverter<CountryCities>(CountryCities.class));
    }

    @Override
    public List<CountryCities> getCountryCitiesListBean(String question) {
        return chatClient
                .prompt()
                .user(question)
                .call()
                .entity(new ParameterizedTypeReference<List<CountryCities>>() {});
    }
}
