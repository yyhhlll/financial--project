package com.example.knowledge.source;

import com.example.knowledge.common.LegalLevel;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class KnowledgeSourceContractTest {
    private final KnowledgeSourceService service = new KnowledgeSourceService(KnowledgeSourceRepository.inMemory());

    @Test
    void rejectsMissingRequiredSourceFields() {
        assertThrows(NullPointerException.class, () -> new KnowledgeSource("SRC-1", null, "银发〔2016〕261号", "v1", LocalDate.now(), LegalLevel.LEVEL_1_REGULATORY, "运营管理部", true, true, Instant.now()));
        assertThrows(IllegalArgumentException.class, () -> new KnowledgeSource("SRC-1", SourceType.REGULATION, " ", "v1", LocalDate.now(), LegalLevel.LEVEL_1_REGULATORY, "运营管理部", true, true, Instant.now()));
        assertThrows(NullPointerException.class, () -> new KnowledgeSource("SRC-1", SourceType.REGULATION, "银发〔2016〕261号", "v1", LocalDate.now(), null, "运营管理部", true, true, Instant.now()));
    }

    @Test
    void storesSourceTypeAndLegalLevelAsSeparateConcepts() {
        KnowledgeSource saved = service.register(new KnowledgeSource(
                "SRC-REG-261", SourceType.REGULATION, "银发〔2016〕261号", "2016", LocalDate.of(2016, 12, 1),
                LegalLevel.LEVEL_1_REGULATORY, "运营管理部", true, true, Instant.parse("2026-05-12T00:00:00Z")));

        assertEquals(SourceType.REGULATION, saved.sourceType());
        assertEquals(LegalLevel.LEVEL_1_REGULATORY, saved.legalLevel());
        assertEquals("2016", saved.versionLabel());
        assertEquals(LocalDate.of(2016, 12, 1), saved.effectiveDate());
    }

    @Test
    void observationalSourcesCannotMasqueradeAsRegulatoryWithoutFormalApproval() {
        KnowledgeSource dynamicInsight = new KnowledgeSource(
                "SRC-DYN-1", SourceType.DYNAMIC_INSIGHT, "daily-ops-risk-signal", "2026-05-12", LocalDate.of(2026, 5, 12),
                LegalLevel.LEVEL_1_REGULATORY, "运营管理部", false, false, Instant.now());

        assertThrows(IllegalArgumentException.class, () -> service.register(dynamicInsight));

        KnowledgeSource approvedCase = new KnowledgeSource(
                "SRC-CASE-1", SourceType.HISTORICAL_CASE, "approved-case-library", "2026Q2", LocalDate.of(2026, 4, 1),
                LegalLevel.LEVEL_1_REGULATORY, "合规部", false, true, Instant.now());
        assertDoesNotThrow(() -> service.register(approvedCase));
    }
}
