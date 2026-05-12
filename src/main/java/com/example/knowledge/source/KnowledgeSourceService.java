package com.example.knowledge.source;

import com.example.knowledge.common.LegalLevel;
import java.util.EnumSet;
import java.util.Objects;

public class KnowledgeSourceService {
    private static final EnumSet<SourceType> OBSERVATIONAL_TYPES = EnumSet.of(
            SourceType.EXPERT_EXPERIENCE,
            SourceType.HISTORICAL_CASE,
            SourceType.DYNAMIC_INSIGHT
    );

    private final KnowledgeSourceRepository repository;

    public KnowledgeSourceService(KnowledgeSourceRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository is required");
    }

    public KnowledgeSource register(KnowledgeSource source) {
        validate(source);
        return repository.save(source);
    }

    public void validate(KnowledgeSource source) {
        Objects.requireNonNull(source, "source is required");
        if (OBSERVATIONAL_TYPES.contains(source.sourceType())
                && source.legalLevel() == LegalLevel.LEVEL_1_REGULATORY
                && !source.approvedFormalSource()) {
            throw new IllegalArgumentException("Observational source types require approvedFormalSource=true before LEVEL_1_REGULATORY authority");
        }
    }
}
