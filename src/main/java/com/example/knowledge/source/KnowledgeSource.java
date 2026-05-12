package com.example.knowledge.source;

import com.example.knowledge.common.LegalLevel;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

public record KnowledgeSource(
        String sourceId,
        SourceType sourceType,
        String sourceReference,
        String versionLabel,
        LocalDate effectiveDate,
        LegalLevel legalLevel,
        String ownerDepartment,
        boolean staticAuthoritative,
        boolean approvedFormalSource,
        Instant createdAt
) {
    public KnowledgeSource {
        sourceId = requireText(sourceId, "sourceId");
        sourceReference = requireText(sourceReference, "sourceReference");
        Objects.requireNonNull(sourceType, "sourceType is required");
        Objects.requireNonNull(legalLevel, "legalLevel is required");
        createdAt = createdAt == null ? Instant.now() : createdAt;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value;
    }
}
