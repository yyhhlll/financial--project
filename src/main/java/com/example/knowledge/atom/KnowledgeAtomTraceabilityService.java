package com.example.knowledge.atom;

import com.example.knowledge.source.KnowledgeSource;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

public class KnowledgeAtomTraceabilityService {
    private final KnowledgeAtomVersionRepository versionRepository;
    private final Predicate<String> scenarioExists;

    public KnowledgeAtomTraceabilityService(KnowledgeAtomVersionRepository versionRepository, Predicate<String> scenarioExists) {
        this.versionRepository = Objects.requireNonNull(versionRepository);
        this.scenarioExists = Objects.requireNonNull(scenarioExists);
    }

    public KnowledgeAtomVersion createNextVersion(String atomId, String sourceId, String actorId, String reason) {
        int next = versionRepository.latest(atomId).map(v -> v.versionNumber() + 1).orElse(1);
        return versionRepository.save(new KnowledgeAtomVersion(atomId, next, KnowledgeAtomVersion.Status.DRAFT, sourceId, actorId, java.time.Instant.now(), reason, null));
    }

    public KnowledgeAtomReadModel project(KnowledgeAtomCore atom, KnowledgeSource source, KnowledgeAtomVersion version, Map<String, Object> atomCoreJson, List<String> relatedScenarioIds) {
        Objects.requireNonNull(atom);
        Objects.requireNonNull(source);
        Objects.requireNonNull(version);
        for (String scenarioId : relatedScenarioIds) {
            if (!scenarioExists.test(scenarioId)) throw new IllegalArgumentException("related scenario does not exist: " + scenarioId);
        }
        return new KnowledgeAtomReadModel(
                atom.atomId(),
                version.versionNumber(),
                atom.sourceDocument(),
                source.sourceReference(),
                atom.articleReference(),
                atom.specificClause(),
                atom.legalLevel(),
                atom.contentOriginal(),
                Map.copyOf(atomCoreJson),
                List.copyOf(relatedScenarioIds)
        );
    }
}
