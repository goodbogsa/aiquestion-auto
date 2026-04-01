package org.example.gitaiauto.config;

import org.example.gitaiauto.config.dto.DeepSeekConfigDto;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class ChatModelConfig {

    private DeepSeekConfigDto deepSeekConfigDto;

    // 构造器注入
    public ChatModelConfig(DeepSeekConfigDto deepSeekConfigDto) {
        this.deepSeekConfigDto = deepSeekConfigDto;
    }

    @Bean
    public ChatModel chatModel() {
        var api = deepSeekConfigDto.getApi();
        var builder = OpenAiChatModel.builder()
                .baseUrl(api.getBaseUrl())
                .maxTokens(api.getMaxTokens())
                .apiKey(api.getKey())
                .modelName(api.getModel())
                .logRequests(api.getLogRequests())
                .logResponses(api.getLogResponses())
                .timeout(Duration.ofSeconds(api.getTimeoutSeconds()));

        // 可选配置：responseFormat
        if (api.getResponseFormat() != null && !api.getResponseFormat().isEmpty()) {
            builder.responseFormat(api.getResponseFormat());
        }

        return builder.build();
    }

    @Bean
    public StreamingChatModel streamingChatModel() {
        var api = deepSeekConfigDto.getApi();
        var builder = OpenAiStreamingChatModel.builder()
                .baseUrl(api.getBaseUrl())
                .maxTokens(api.getMaxTokens())
                .apiKey(api.getKey())
                .modelName(api.getModel())
                .logRequests(api.getLogRequests())
                .logResponses(api.getLogResponses())
                .timeout(Duration.ofSeconds(api.getTimeoutSeconds()));

        // 可选配置：responseFormat
        if (api.getResponseFormat() != null && !api.getResponseFormat().isEmpty()) {
            builder.responseFormat(api.getResponseFormat());
        }

        return builder.build();
    }
}
