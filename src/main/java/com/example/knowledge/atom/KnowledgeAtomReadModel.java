package com.example.knowledge.atom;

import com.example.knowledge.common.LegalLevel;
import java.util.List;
import java.util.Map;

public record KnowledgeAtomReadModel(
        String atomId,
        int versionNumber,
        String sourceDocument,
        String sourceReference,
        String articleReference,
        String specificClause,
        LegalLevel legalLevel,
        String contentOriginal,
        Map<String, Object> atomCoreJson,
        List<String> relatedScenarioIds
) {
}
