package com.example.knowledge.source;

public enum SourceType {
    REGULATION(true),
    INTERNAL_POLICY(true),
    OPERATING_PROCEDURE(true),
    EXPERT_EXPERIENCE(false),
    HISTORICAL_CASE(false),
    DYNAMIC_INSIGHT(false);

    private final boolean formalByDefault;

    SourceType(boolean formalByDefault) {
        this.formalByDefault = formalByDefault;
    }

    public boolean formalByDefault() {
        return formalByDefault;
    }
}
