package com.vietfly.backend.config.provider;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.providers.datacom")
public record DatacomProviderProperties(String baseUrl,
                                        Integer timeoutSeconds) {
}
