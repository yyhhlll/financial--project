package com.example.knowledge.atom;

import java.time.Instant;

public record KnowledgeAtomVersion(
        String atomId,
        int versionNumber,
        Status status,
        String sourceId,
        String createdBy,
        Instant createdAt,
        String changeReason,
        Integer supersededByVersion
) {
    public enum Status { DRAFT, ACTIVE, SUPERSEDED, RETIRED }

    public KnowledgeAtomVersion {
        if (atomId == null || atomId.isBlank()) throw new IllegalArgumentException("atomId is required");
        if (versionNumber < 1) throw new IllegalArgumentException("versionNumber must be >= 1");
        if (status == null) throw new NullPointerException("status is required");
        if (sourceId == null || sourceId.isBlank()) throw new IllegalArgumentException("sourceId is required");
        if (createdBy == null || createdBy.isBlank()) throw new IllegalArgumentException("createdBy is required");
        if (changeReason == null || changeReason.isBlank()) throw new IllegalArgumentException("changeReason is required");
        createdAt = createdAt == null ? Instant.now() : createdAt;
    }
}
