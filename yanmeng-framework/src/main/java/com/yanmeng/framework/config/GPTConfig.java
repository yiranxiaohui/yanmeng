package com.yanmeng.framework.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "chatgpt")
@Data
public class GPTConfig {
    private String apiKey;
    private String mode;
    private String chatEndpoint;
    private String maxTokens;
    private String temperature;
    private String maxChatNum;
    private String isContinuous;
    private String langchainUrl;
    private String knowledgeBaseName;
    private String langchainMode;
}
