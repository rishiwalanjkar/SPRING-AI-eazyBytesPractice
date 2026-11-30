package com.springai.simpleadvisordemo.service;

import reactor.core.publisher.Flux;

public interface ITAssistantService {
    String ask(String question);
}
