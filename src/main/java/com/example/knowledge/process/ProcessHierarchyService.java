package com.example.knowledge.process;

import java.util.Objects;

public class ProcessHierarchyService {
    private final ProcessNodeRepository repository;

    public ProcessHierarchyService(ProcessNodeRepository repository) { this.repository = Objects.requireNonNull(repository); }

    public ProcessNode create(ProcessNode node) {
        validate(node);
        return repository.save(node);
    }

    public ProcessNode requireNode(String nodeId) {
        return repository.findById(nodeId).orElseThrow(() -> new IllegalArgumentException("process node not found: " + nodeId));
    }

    public void validate(ProcessNode node) {
        Objects.requireNonNull(node, "node is required");
        if (node.parentId() == null || node.parentId().isBlank()) {
            if (node.level() != ProcessLevel.VALUE_CHAIN) throw new IllegalArgumentException("root nodes must be VALUE_CHAIN");
            return;
        }
        ProcessNode parent = requireNode(node.parentId());
        ProcessLevel expectedChild = parent.level().expectedChildLevel();
        if (expectedChild != node.level()) {
            throw new IllegalArgumentException("invalid process transition: " + parent.level() + " -> " + node.level());
        }
    }
}
