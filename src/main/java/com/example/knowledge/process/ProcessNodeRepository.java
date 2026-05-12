package com.example.knowledge.process;

import java.util.*;

public interface ProcessNodeRepository {
    ProcessNode save(ProcessNode node);
    Optional<ProcessNode> findById(String nodeId);

    static ProcessNodeRepository inMemory() { return new InMemoryProcessNodeRepository(); }
}

final class InMemoryProcessNodeRepository implements ProcessNodeRepository {
    private final Map<String, ProcessNode> nodes = new LinkedHashMap<>();

    public ProcessNode save(ProcessNode node) {
        nodes.put(node.nodeId(), node);
        return node;
    }

    public Optional<ProcessNode> findById(String nodeId) { return Optional.ofNullable(nodes.get(nodeId)); }
}
