package com.example.knowledge.process;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScenarioTagAnchorTest {
    @Test
    void createsScenarioTagOnlyForLevelThreeScenarioProcess() {
        Fixture fixture = fixture();
        ScenarioTag tag = fixture.scenarioService.create(tag("TAG-OPEN", fixture.scenario.nodeId(), "SCN-OPEN", "个人账户开立"));
        assertEquals("SCN-OPEN", tag.stableCode());

        for (ProcessNode node : List.of(fixture.valueChain, fixture.domain, fixture.stage, fixture.step)) {
            assertThrows(IllegalArgumentException.class, () -> fixture.scenarioService.create(tag("TAG-" + node.nodeId(), node.nodeId(), "BAD-" + node.nodeId(), "错误标签")));
        }
    }

    @Test
    void stableCodeIsUniqueAndRenamePreservesIdentity() {
        Fixture fixture = fixture();
        ScenarioTag original = fixture.scenarioService.create(tag("TAG-1", fixture.scenario.nodeId(), "SCN-OPEN", "账户开立"));

        assertThrows(IllegalArgumentException.class, () -> fixture.scenarioService.create(tag("TAG-2", fixture.scenario.nodeId(), "SCN-OPEN", "重复编码")));

        ScenarioTag renamed = fixture.scenarioService.rename("SCN-OPEN", "个人账户开立");
        assertEquals(original.tagId(), renamed.tagId());
        assertEquals(original.stableCode(), renamed.stableCode());
        assertEquals("个人账户开立", renamed.nameZh());
    }

    private static ScenarioTag tag(String tagId, String scenarioProcessId, String stableCode, String name) {
        return new ScenarioTag(tagId, scenarioProcessId, stableCode, name, "standalone test tag", true, Instant.parse("2026-05-12T00:00:00Z"), Instant.parse("2026-05-12T00:00:00Z"));
    }

    private static Fixture fixture() {
        ProcessHierarchyService hierarchy = new ProcessHierarchyService(ProcessNodeRepository.inMemory());
        ProcessNode valueChain = hierarchy.create(ProcessHierarchyContractTest.node("P1", null, ProcessLevel.VALUE_CHAIN, "VC-OPS", "运营价值链"));
        ProcessNode domain = hierarchy.create(ProcessHierarchyContractTest.node("P2", valueChain.nodeId(), ProcessLevel.BUSINESS_DOMAIN, "BD-ACCOUNT", "账户管理"));
        ProcessNode scenario = hierarchy.create(ProcessHierarchyContractTest.node("P3", domain.nodeId(), ProcessLevel.SCENARIO_PROCESS, "SCN-OPEN", "账户开立"));
        ProcessNode stage = hierarchy.create(ProcessHierarchyContractTest.node("P4", scenario.nodeId(), ProcessLevel.PROCESS_STAGE, "STG-VERIFY", "资料审核"));
        ProcessNode step = hierarchy.create(ProcessHierarchyContractTest.node("P5", stage.nodeId(), ProcessLevel.PROCESS_STEP, "STEP-ID", "身份识别"));
        return new Fixture(valueChain, domain, scenario, stage, step, new ScenarioTagService(hierarchy, ScenarioTagRepository.inMemory()));
    }

    private record Fixture(ProcessNode valueChain, ProcessNode domain, ProcessNode scenario, ProcessNode stage, ProcessNode step, ScenarioTagService scenarioService) {}
}
