package com.example.knowledge.catalog;

import com.example.knowledge.common.RuleTypeCode;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KnowledgeTypeCatalogTest {
    @Test
    void seedsExactlySevenCanonicalRuleTypes() {
        KnowledgeTypeCatalogService service = seededService();

        assertEquals(7, service.activeCanonicalEntries().size());
        for (RuleTypeCode code : RuleTypeCode.values()) {
            assertTrue(service.activeCanonicalEntries().stream().anyMatch(entry -> entry.typeCode() == code && entry.canonical()));
        }
    }

    @Test
    void aliasesMapToOneCanonicalCodeWithoutInventingExtraTypes() {
        KnowledgeTypeCatalogService service = seededService();
        service.registerAlias("OBL_MANDATORY", "强制义务", RuleTypeCode.OBLIGATION, "mandatory");

        assertEquals(RuleTypeCode.OBLIGATION, service.resolve("OBL_MANDATORY"));
        assertEquals(RuleTypeCode.OBLIGATION, service.requireSingleCanonicalType(List.of("OBL_MANDATORY", "OBLIGATION")));
        assertThrows(IllegalArgumentException.class, () -> service.resolve("EIGHTH_UNNAMED_TYPE"));
    }

    @Test
    void conflictingCanonicalCandidatesRequireReview() {
        KnowledgeTypeCatalogService service = seededService();
        assertThrows(IllegalArgumentException.class, () -> service.requireSingleCanonicalType(List.of("OBLIGATION", "PENALTY")));
    }

    private static KnowledgeTypeCatalogService seededService() {
        KnowledgeTypeCatalogService service = new KnowledgeTypeCatalogService(KnowledgeTypeCatalogRepository.inMemory());
        service.seedCanonicalPhase1Types(LocalDate.of(2026, 5, 12));
        return service;
    }
}
