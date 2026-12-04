package com.practice.hnreaderlc.client;

import com.practice.hnreaderlc.config.WebClientConfig;
import com.practice.hnreaderlc.model.HnItem;
import com.practice.hnreaderlc.model.HnUpdates;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Slf4j
@Component
public class HackerNewsClient {

    private static final String TOP_STORIES = "/v0/topstories.json";
    private static final String ASK_STORIES = "/v0/askstories.json";
    private static final String UPDATES = "/v0/updates.json";
    private static final String ITEM = "/v0/item/{id}.json";

    private final WebClient hnWebClient;

    public HackerNewsClient(@Qualifier(WebClientConfig.HN_WEB_CLIENT) WebClient hnWebClient) {
        this.hnWebClient = hnWebClient;
    }

    public List<Long> getTopStoryIds() {
        return getIds(TOP_STORIES);
    }

    public List<Long> getAskStoryIds() {
        return getIds(ASK_STORIES);
    }

    public HnUpdates getUpdates() {
        log.debug("Fetching HN updates from {}", UPDATES);
        return hnWebClient.get()
                .uri(UPDATES)
                .retrieve()
                .bodyToMono(HnUpdates.class)
                .block();
    }

    public HnItem getItem(long id) {
        log.debug("Fetching HN item {}", id);
        return hnWebClient.get()
                .uri(ITEM, id)
                .retrieve()
                .bodyToMono(HnItem.class)
                .block();
    }

    private List<Long> getIds(String path) {
        log.debug("Fetching HN ids from {}", path);
        List<Long> ids = hnWebClient.get()
                .uri(path)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Long>>() {
                })
                .block();
        return ids == null ? List.of() : ids;
    }
}
