package com.example.knowledge.process;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class ProcessHierarchyContractTest {
    @Test
    void acceptsTheFiveAllowedParentChildTransitions() {
        ProcessHierarchyService service = new ProcessHierarchyService(ProcessNodeRepository.inMemory());
        ProcessNode valueChain = service.create(node("P1", null, ProcessLevel.VALUE_CHAIN, "VC-OPS", "运营价值链"));
        ProcessNode domain = service.create(node("P2", valueChain.nodeId(), ProcessLevel.BUSINESS_DOMAIN, "BD-ACCOUNT", "账户管理"));
        ProcessNode scenario = service.create(node("P3", domain.nodeId(), ProcessLevel.SCENARIO_PROCESS, "SCN-OPEN", "账户开立"));
        ProcessNode stage = service.create(node("P4", scenario.nodeId(), ProcessLevel.PROCESS_STAGE, "STG-VERIFY", "资料审核"));
        ProcessNode step = service.create(node("P5", stage.nodeId(), ProcessLevel.PROCESS_STEP, "STEP-ID", "客户身份识别"));

        assertEquals(ProcessLevel.PROCESS_STEP, step.level());
    }

    @Test
    void rejectsInvalidRootsAndOutOfOrderTransitions() {
        ProcessHierarchyService service = new ProcessHierarchyService(ProcessNodeRepository.inMemory());
        ProcessNode root = service.create(node("P1", null, ProcessLevel.VALUE_CHAIN, "VC-OPS", "运营价值链"));

        assertThrows(IllegalArgumentException.class, () -> service.create(node("BAD-ROOT", null, ProcessLevel.SCENARIO_PROCESS, "SCN-BAD", "错误场景")));
        assertThrows(IllegalArgumentException.class, () -> service.create(node("BAD-CHILD", root.nodeId(), ProcessLevel.PROCESS_STEP, "STEP-BAD", "错误步骤")));

        ProcessNode domain = service.create(node("P2", root.nodeId(), ProcessLevel.BUSINESS_DOMAIN, "BD-ACCOUNT", "账户管理"));
        assertThrows(IllegalArgumentException.class, () -> service.create(node("BAD-STAGE", domain.nodeId(), ProcessLevel.PROCESS_STAGE, "STG-BAD", "错误阶段")));
    }

    static ProcessNode node(String id, String parentId, ProcessLevel level, String code, String name) {
        return new ProcessNode(id, parentId, level, code, name, 0, true, Instant.parse("2026-05-12T00:00:00Z"), Instant.parse("2026-05-12T00:00:00Z"));
    }
}
