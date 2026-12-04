package com.practice.hnreaderlc.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class HnItem {

    private Long id;

    private Boolean deleted;

    private ItemType type;

    private String by;

    private Long time;

    private String text;

    private Boolean dead;

    private Long parent;

    private Long poll;

    private List<Long> kids;

    private String url;

    private Integer score;

    private String title;

    private List<Long> parts;

    private Integer descendants;

    public Instant timeAsInstant() {
        return time == null ? null : Instant.ofEpochSecond(time);
    }
}
