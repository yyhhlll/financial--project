package com.example.knowledge.atom;

import java.util.*;

public interface KnowledgeAtomVersionRepository {
    KnowledgeAtomVersion save(KnowledgeAtomVersion version);
    Optional<KnowledgeAtomVersion> latest(String atomId);

    static KnowledgeAtomVersionRepository inMemory() { return new InMemoryKnowledgeAtomVersionRepository(); }
}

final class InMemoryKnowledgeAtomVersionRepository implements KnowledgeAtomVersionRepository {
    private final Map<String, List<KnowledgeAtomVersion>> versions = new LinkedHashMap<>();

    public KnowledgeAtomVersion save(KnowledgeAtomVersion version) {
        versions.computeIfAbsent(version.atomId(), ignored -> new ArrayList<>()).add(version);
        return version;
    }

    public Optional<KnowledgeAtomVersion> latest(String atomId) {
        return versions.getOrDefault(atomId, List.of()).stream().max(Comparator.comparingInt(KnowledgeAtomVersion::versionNumber));
    }
}
