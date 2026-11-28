package com.springai.simpleadvisordemo.service;

import reactor.core.publisher.Flux;

public interface ITAssistantService {
    Flux<String> ask(String question);
}
