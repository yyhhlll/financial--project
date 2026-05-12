package com.example.knowledge.process;

public enum ProcessLevel {
    VALUE_CHAIN(1),
    BUSINESS_DOMAIN(2),
    SCENARIO_PROCESS(3),
    PROCESS_STAGE(4),
    PROCESS_STEP(5);

    private final int depth;

    ProcessLevel(int depth) { this.depth = depth; }

    public int depth() { return depth; }

    public ProcessLevel expectedChildLevel() {
        return switch (this) {
            case VALUE_CHAIN -> BUSINESS_DOMAIN;
            case BUSINESS_DOMAIN -> SCENARIO_PROCESS;
            case SCENARIO_PROCESS -> PROCESS_STAGE;
            case PROCESS_STAGE -> PROCESS_STEP;
            case PROCESS_STEP -> null;
        };
    }
}
