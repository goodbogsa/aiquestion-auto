package org.example.gitaiauto.ai.inter;

import dev.langchain4j.service.SystemMessage;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public interface AiCodeGeneratorService {
    /**
     * 自动生成题库信息（流式）
     *
     * @param userMessage 用户消息
     * @return 生成的题库和题目的流式文本集
     */
    @SystemMessage(fromResource = "prompt/question-genarate-prompt.txt")
    Flux<String> generateQuestion(String userMessage);
}
