package com.practice.hnreaderlc.model;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum ItemType {

    JOB,
    STORY,
    COMMENT,
    POLL,
    POLLOPT,
    UNKNOWN;

    @JsonCreator
    public static ItemType fromValue(String value) {
        if (value == null || value.isBlank()) {
            return UNKNOWN;
        }
        return switch (value.trim().toUpperCase()) {
            case "JOB" -> JOB;
            case "STORY" -> STORY;
            case "COMMENT" -> COMMENT;
            case "POLL" -> POLL;
            case "POLLOPT" -> POLLOPT;
            default -> UNKNOWN;
        };
    }
}
