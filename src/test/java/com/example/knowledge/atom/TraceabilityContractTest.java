package com.example.knowledge.atom;

import com.example.knowledge.common.LegalLevel;
import com.example.knowledge.common.RuleTypeCode;
import com.example.knowledge.source.KnowledgeSource;
import com.example.knowledge.source.SourceType;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TraceabilityContractTest {
    @Test
    void readModelExposesTraceFieldsRequiredByLaterQaAndRules() {
        KnowledgeAtomCore atom = atom();
        KnowledgeSource source = new KnowledgeSource("SRC-1", SourceType.REGULATION, "银发〔2016〕261号", "2016", LocalDate.of(2016, 12, 1), LegalLevel.LEVEL_1_REGULATORY, "运营管理部", true, true, Instant.now());
        KnowledgeAtomVersion version = new KnowledgeAtomVersion(atom.atomId(), 1, KnowledgeAtomVersion.Status.ACTIVE, source.sourceId(), "tester", Instant.now(), "initial import", null);
        KnowledgeAtomTraceabilityService service = new KnowledgeAtomTraceabilityService(KnowledgeAtomVersionRepository.inMemory(), Set.of("SCN-OPEN").::contains);

        KnowledgeAtomReadModel readModel = service.project(atom, source, version, Map.of("atom_id", atom.atomId()), List.of("SCN-OPEN"));

        assertEquals("A-1", readModel.atomId());
        assertEquals(1, readModel.versionNumber());
        assertEquals(atom.sourceDocument(), readModel.sourceDocument());
        assertEquals(source.sourceReference(), readModel.sourceReference());
        assertEquals(atom.articleReference(), readModel.articleReference());
        assertEquals(atom.specificClause(), readModel.specificClause());
        assertEquals(atom.legalLevel(), readModel.legalLevel());
        assertEquals(atom.contentOriginal(), readModel.contentOriginal());
        assertEquals("A-1", readModel.atomCoreJson().get("atom_id"));
    }

    @Test
    void materialUpdateCreatesNextVersionWithoutOverwritingAtomIdentity() {
        KnowledgeAtomVersionRepository repository = KnowledgeAtomVersionRepository.inMemory();
        KnowledgeAtomTraceabilityService service = new KnowledgeAtomTraceabilityService(repository, Set.of("SCN-OPEN").::contains);

        KnowledgeAtomVersion v1 = service.createNextVersion("A-1", "SRC-1", "tester", "initial import");
        KnowledgeAtomVersion v2 = service.createNextVersion("A-1", "SRC-1", "tester", "material correction");

        assertEquals("A-1", v1.atomId());
        assertEquals("A-1", v2.atomId());
        assertEquals(1, v1.versionNumber());
        assertEquals(2, v2.versionNumber());
    }

    @Test
    void relatedScenarioIdsMustResolveToExistingScenarioTags() {
        KnowledgeAtomTraceabilityService service = new KnowledgeAtomTraceabilityService(KnowledgeAtomVersionRepository.inMemory(), Set.of("SCN-OPEN").::contains);
        assertThrows(IllegalArgumentException.class, () -> service.project(atom(), source(), new KnowledgeAtomVersion("A-1", 1, KnowledgeAtomVersion.Status.ACTIVE, "SRC-1", "tester", Instant.now(), "initial", null), Map.of("atom_id", "A-1"), List.of("MISSING")));
    }

    private static KnowledgeAtomCore atom() {
        return new KnowledgeAtomCore("A-1", RuleTypeCode.OBLIGATION, LegalLevel.LEVEL_1_REGULATORY, "第一条", UnknownableText.known("银行"), UnknownableText.known("应当审核"), UnknownableText.known("开户时"), UnknownableText.known("开户资料"), "银行应当审核开户资料。", false, "", "账户管理办法", "第一条", List.of("账户管理"), List.of("SCN-OPEN"), Map.of(), UnknownableText.known("柜面"));
    }

    private static KnowledgeSource source() {
        return new KnowledgeSource("SRC-1", SourceType.REGULATION, "账户管理办法", "v1", LocalDate.of(2026, 5, 12), LegalLevel.LEVEL_1_REGULATORY, "运营管理部", true, true, Instant.now());
    }
}
