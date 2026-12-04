package com.practice.hnreaderlc.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    public static final String HN_WEB_CLIENT = "hnWebClient";

    @Bean(name = HN_WEB_CLIENT)
    public WebClient hnWebClient(WebClient.Builder builder,
                                 @Value("${hn.api.base-url:https://hacker-news.firebaseio.com}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }
}
