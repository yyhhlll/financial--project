package com.example.knowledge.process;

import java.time.Instant;

public record ProcessNode(
        String nodeId,
        String parentId,
        ProcessLevel level,
        String stableCode,
        String nameZh,
        int sortOrder,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {
    public ProcessNode {
        if (nodeId == null || nodeId.isBlank()) throw new IllegalArgumentException("nodeId is required");
        if (level == null) throw new NullPointerException("level is required");
        if (stableCode == null || stableCode.isBlank()) throw new IllegalArgumentException("stableCode is required");
        if (nameZh == null || nameZh.isBlank()) throw new IllegalArgumentException("nameZh is required");
        Instant now = Instant.now();
        createdAt = createdAt == null ? now : createdAt;
        updatedAt = updatedAt == null ? createdAt : updatedAt;
    }
}
