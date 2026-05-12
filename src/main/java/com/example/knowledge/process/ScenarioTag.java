package com.example.knowledge.process;

import java.time.Instant;

public record ScenarioTag(
        String tagId,
        String scenarioProcessId,
        String stableCode,
        String nameZh,
        String description,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {
    public ScenarioTag {
        if (tagId == null || tagId.isBlank()) throw new IllegalArgumentException("tagId is required");
        if (scenarioProcessId == null || scenarioProcessId.isBlank()) throw new IllegalArgumentException("scenarioProcessId is required");
        if (stableCode == null || stableCode.isBlank()) throw new IllegalArgumentException("stableCode is required");
        if (nameZh == null || nameZh.isBlank()) throw new IllegalArgumentException("nameZh is required");
        Instant now = Instant.now();
        createdAt = createdAt == null ? now : createdAt;
        updatedAt = updatedAt == null ? createdAt : updatedAt;
    }

    public ScenarioTag rename(String newNameZh, Instant updatedAt) {
        return new ScenarioTag(tagId, scenarioProcessId, stableCode, newNameZh, description, active, createdAt, updatedAt);
    }
}
