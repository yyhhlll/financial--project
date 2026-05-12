package com.example.knowledge.catalog;

import com.example.knowledge.common.RuleTypeCode;
import java.time.LocalDate;
import java.util.*;

public class KnowledgeTypeCatalogService {
    public static final String PHASE1_VERSION = "PPT_V3_PHASE1";
    private final KnowledgeTypeCatalogRepository repository;

    public KnowledgeTypeCatalogService(KnowledgeTypeCatalogRepository repository) { this.repository = Objects.requireNonNull(repository); }

    public void seedCanonicalPhase1Types(LocalDate activeFrom) {
        for (RuleTypeCode code : RuleTypeCode.values()) {
            repository.saveEntry(new KnowledgeTypeCatalogEntry(code, code.displayNameZh(), "PPT V3 canonical phase-1 rule type", PHASE1_VERSION, activeFrom, null, true));
        }
    }

    public List<KnowledgeTypeCatalogEntry> activeCanonicalEntries() { return repository.activeCanonicalEntries(); }

    public void registerAlias(String aliasCode, String aliasNameZh, RuleTypeCode canonicalTypeCode, String subtypeCode) {
        ensureCanonicalExists(canonicalTypeCode);
        repository.saveAlias(new KnowledgeTypeAlias(aliasCode, aliasNameZh, canonicalTypeCode, subtypeCode));
    }

    public RuleTypeCode resolve(String candidate) {
        if (candidate == null || candidate.isBlank()) throw new IllegalArgumentException("rule type candidate is required");
        try { return RuleTypeCode.valueOf(candidate); } catch (IllegalArgumentException ignored) { }
        return repository.findAlias(candidate).map(KnowledgeTypeAlias::canonicalTypeCode)
                .orElseThrow(() -> new IllegalArgumentException("unknown rule type candidate: " + candidate));
    }

    public RuleTypeCode requireSingleCanonicalType(Collection<String> candidates) {
        if (candidates == null || candidates.isEmpty()) throw new IllegalArgumentException("one rule type candidate is required");
        Set<RuleTypeCode> resolved = new LinkedHashSet<>();
        for (String candidate : candidates) resolved.add(resolve(candidate));
        if (resolved.size() != 1) throw new IllegalArgumentException("conflicting canonical rule_type values require review: " + resolved);
        return resolved.iterator().next();
    }

    private void ensureCanonicalExists(RuleTypeCode canonicalTypeCode) {
        boolean exists = repository.activeCanonicalEntries().stream().anyMatch(entry -> entry.typeCode() == canonicalTypeCode);
        if (!exists) throw new IllegalArgumentException("canonical type is not seeded: " + canonicalTypeCode);
    }
}
