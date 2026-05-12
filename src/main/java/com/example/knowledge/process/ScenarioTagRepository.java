package com.example.knowledge.process;

import java.util.*;

public interface ScenarioTagRepository {
    ScenarioTag save(ScenarioTag tag);
    Optional<ScenarioTag> findByStableCode(String stableCode);

    static ScenarioTagRepository inMemory() { return new InMemoryScenarioTagRepository(); }
}

final class InMemoryScenarioTagRepository implements ScenarioTagRepository {
    private final Map<String, ScenarioTag> byStableCode = new LinkedHashMap<>();

    public ScenarioTag save(ScenarioTag tag) {
        ScenarioTag existing = byStableCode.get(tag.stableCode());
        if (existing != null && !existing.tagId().equals(tag.tagId())) {
            throw new IllegalArgumentException("stableCode already exists: " + tag.stableCode());
        }
        byStableCode.put(tag.stableCode(), tag);
        return tag;
    }

    public Optional<ScenarioTag> findByStableCode(String stableCode) { return Optional.ofNullable(byStableCode.get(stableCode)); }
}
