package com.vietfly.backend.config.web;

import com.vietfly.backend.config.provider.DatacomProviderProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfig {
    private final DatacomProviderProperties properties;
    @Bean
    public RestClient datacomRestClient(){
        return RestClient.builder().baseUrl(properties.baseUrl()).build();
    }
}
