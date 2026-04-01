package org.example.gitaiauto.service;

import org.example.gitaiauto.model.entity.QuestionUser;
import reactor.core.publisher.Flux;

public interface AiService {
    Flux<String> chatToGenCode(String message, QuestionUser loginUser);
}
