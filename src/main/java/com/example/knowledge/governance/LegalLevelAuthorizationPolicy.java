package com.example.knowledge.governance;

import com.example.knowledge.common.LegalLevel;
import java.util.EnumMap;
import java.util.Map;

public class LegalLevelAuthorizationPolicy {
    private final Map<LegalLevel, Map<RoleCode, WriteDecision>> matrix = new EnumMap<>(LegalLevel.class);

    public LegalLevelAuthorizationPolicy() {
        matrix.put(LegalLevel.LEVEL_1_REGULATORY, Map.of(
                RoleCode.SYSTEM_SERVICE, WriteDecision.REQUIRES_APPROVAL,
                RoleCode.KNOWLEDGE_ADMIN, WriteDecision.REQUIRES_APPROVAL,
                RoleCode.DOMAIN_EXPERT, WriteDecision.DENY,
                RoleCode.COMPLIANCE_REVIEWER, WriteDecision.REQUIRES_APPROVAL,
                RoleCode.OPERATIONS_REVIEWER, WriteDecision.DENY,
                RoleCode.AUDITOR_READ_ONLY, WriteDecision.DENY));
        matrix.put(LegalLevel.LEVEL_2_INTERNAL_POLICY, Map.of(
                RoleCode.SYSTEM_SERVICE, WriteDecision.REQUIRES_APPROVAL,
                RoleCode.KNOWLEDGE_ADMIN, WriteDecision.REQUIRES_APPROVAL,
                RoleCode.DOMAIN_EXPERT, WriteDecision.REQUIRES_APPROVAL,
                RoleCode.COMPLIANCE_REVIEWER, WriteDecision.REQUIRES_APPROVAL,
                RoleCode.OPERATIONS_REVIEWER, WriteDecision.DENY,
                RoleCode.AUDITOR_READ_ONLY, WriteDecision.DENY));
        matrix.put(LegalLevel.LEVEL_3_OPERATING_MANUAL, Map.of(
                RoleCode.SYSTEM_SERVICE, WriteDecision.ALLOW,
                RoleCode.KNOWLEDGE_ADMIN, WriteDecision.ALLOW,
                RoleCode.DOMAIN_EXPERT, WriteDecision.ALLOW,
                RoleCode.COMPLIANCE_REVIEWER, WriteDecision.ALLOW,
                RoleCode.OPERATIONS_REVIEWER, WriteDecision.ALLOW,
                RoleCode.AUDITOR_READ_ONLY, WriteDecision.DENY));
    }

    public WriteDecision decide(RoleCode role, LegalLevel legalLevel) {
        if (role == null || legalLevel == null) return WriteDecision.DENY;
        return matrix.getOrDefault(legalLevel, Map.of()).getOrDefault(role, WriteDecision.DENY);
    }
}
