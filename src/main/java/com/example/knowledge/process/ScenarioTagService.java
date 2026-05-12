package com.example.knowledge.process;

import java.util.Objects;

public class ScenarioTagService {
    private final ProcessHierarchyService processHierarchyService;
    private final ScenarioTagRepository scenarioTagRepository;

    public ScenarioTagService(ProcessHierarchyService processHierarchyService, ScenarioTagRepository scenarioTagRepository) {
        this.processHierarchyService = Objects.requireNonNull(processHierarchyService);
        this.scenarioTagRepository = Objects.requireNonNull(scenarioTagRepository);
    }

    public ScenarioTag create(ScenarioTag tag) {
        ProcessNode target = processHierarchyService.requireNode(tag.scenarioProcessId());
        if (target.level() != ProcessLevel.SCENARIO_PROCESS) {
            throw new IllegalArgumentException("Scenario tags must anchor to level-3 SCENARIO_PROCESS nodes, not " + target.level());
        }
        return scenarioTagRepository.save(tag);
    }

    public ScenarioTag rename(String stableCode, String newNameZh) {
        ScenarioTag existing = scenarioTagRepository.findByStableCode(stableCode)
                .orElseThrow(() -> new IllegalArgumentException("scenario tag not found: " + stableCode));
        return scenarioTagRepository.save(existing.rename(newNameZh, java.time.Instant.now()));
    }
}
