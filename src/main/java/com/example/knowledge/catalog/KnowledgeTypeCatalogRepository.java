package com.example.knowledge.catalog;

import com.example.knowledge.common.RuleTypeCode;
import java.util.*;

public interface KnowledgeTypeCatalogRepository {
    void saveEntry(KnowledgeTypeCatalogEntry entry);
    void saveAlias(KnowledgeTypeAlias alias);
    List<KnowledgeTypeCatalogEntry> activeCanonicalEntries();
    Optional<KnowledgeTypeAlias> findAlias(String aliasCode);

    static KnowledgeTypeCatalogRepository inMemory() { return new InMemoryKnowledgeTypeCatalogRepository(); }
}

final class InMemoryKnowledgeTypeCatalogRepository implements KnowledgeTypeCatalogRepository {
    private final Map<RuleTypeCode, KnowledgeTypeCatalogEntry> entries = new EnumMap<>(RuleTypeCode.class);
    private final Map<String, KnowledgeTypeAlias> aliases = new LinkedHashMap<>();

    public void saveEntry(KnowledgeTypeCatalogEntry entry) { entries.put(entry.typeCode(), entry); }
    public void saveAlias(KnowledgeTypeAlias alias) { aliases.put(alias.aliasCode(), alias); }
    public List<KnowledgeTypeCatalogEntry> activeCanonicalEntries() { return entries.values().stream().filter(KnowledgeTypeCatalogEntry::canonical).toList(); }
    public Optional<KnowledgeTypeAlias> findAlias(String aliasCode) { return Optional.ofNullable(aliases.get(aliasCode)); }
}
