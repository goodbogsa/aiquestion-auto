package org.example.gitaiauto.config.dto;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "deepseek")
public class DeepSeekConfigDto {
    private Api api = new Api();

    @Data
    public static class Api {
        private String baseUrl;
        private String key;
        private String model;
        private Integer timeoutSeconds = 60;
        private Integer maxTokens = 8192;
        private Boolean logRequests = true;
        private Boolean logResponses = true;
        private String responseFormat;
    }
}
