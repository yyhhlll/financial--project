package com.example.knowledge.catalog;

import com.example.knowledge.common.RuleTypeCode;
import java.time.LocalDate;

public record KnowledgeTypeCatalogEntry(
        RuleTypeCode typeCode,
        String displayNameZh,
        String description,
        String catalogVersion,
        LocalDate activeFrom,
        LocalDate activeTo,
        boolean canonical
) {
    public KnowledgeTypeCatalogEntry {
        if (typeCode == null) throw new NullPointerException("typeCode is required");
        if (displayNameZh == null || displayNameZh.isBlank()) throw new IllegalArgumentException("displayNameZh is required");
        if (catalogVersion == null || catalogVersion.isBlank()) throw new IllegalArgumentException("catalogVersion is required");
        if (activeFrom == null) throw new NullPointerException("activeFrom is required");
    }
}
