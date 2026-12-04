package com.practice.hnreaderlc.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response of the /v0/updates.json endpoint.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class HnUpdates {

    /**
     * Ids of changed items.
     */
    private List<Long> items;

    /**
     * Names of changed profiles.
     */
    private List<String> profiles;
}
