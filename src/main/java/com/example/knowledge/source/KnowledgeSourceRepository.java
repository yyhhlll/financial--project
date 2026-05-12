package com.example.knowledge.source;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public interface KnowledgeSourceRepository {
    KnowledgeSource save(KnowledgeSource source);
    Optional<KnowledgeSource> findById(String sourceId);

    static KnowledgeSourceRepository inMemory() {
        return new InMemoryKnowledgeSourceRepository();
    }
}

final class InMemoryKnowledgeSourceRepository implements KnowledgeSourceRepository {
    private final Map<String, KnowledgeSource> sources = new LinkedHashMap<>();

    @Override
    public KnowledgeSource save(KnowledgeSource source) {
        sources.put(source.sourceId(), source);
        return source;
    }

    @Override
    public Optional<KnowledgeSource> findById(String sourceId) {
        return Optional.ofNullable(sources.get(sourceId));
    }
}
