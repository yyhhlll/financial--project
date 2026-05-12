package com.example.knowledge.catalog;

import com.example.knowledge.common.RuleTypeCode;

public record KnowledgeTypeAlias(String aliasCode, String aliasNameZh, RuleTypeCode canonicalTypeCode, String subtypeCode) {
    public KnowledgeTypeAlias {
        if (aliasCode == null || aliasCode.isBlank()) throw new IllegalArgumentException("aliasCode is required");
        if (aliasNameZh == null || aliasNameZh.isBlank()) throw new IllegalArgumentException("aliasNameZh is required");
        if (canonicalTypeCode == null) throw new NullPointerException("canonicalTypeCode is required");
    }
}
