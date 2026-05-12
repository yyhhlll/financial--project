package com.example.knowledge.governance;

import com.example.knowledge.common.LegalLevel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LegalLevelAuthorizationPolicyTest {
    private final LegalLevelAuthorizationPolicy policy = new LegalLevelAuthorizationPolicy();

    @Test
    void coversEveryRoleLegalLevelCell() {
        assertEquals(WriteDecision.REQUIRES_APPROVAL, policy.decide(RoleCode.SYSTEM_SERVICE, LegalLevel.LEVEL_1_REGULATORY));
        assertEquals(WriteDecision.REQUIRES_APPROVAL, policy.decide(RoleCode.KNOWLEDGE_ADMIN, LegalLevel.LEVEL_1_REGULATORY));
        assertEquals(WriteDecision.DENY, policy.decide(RoleCode.DOMAIN_EXPERT, LegalLevel.LEVEL_1_REGULATORY));
        assertEquals(WriteDecision.REQUIRES_APPROVAL, policy.decide(RoleCode.COMPLIANCE_REVIEWER, LegalLevel.LEVEL_1_REGULATORY));
        assertEquals(WriteDecision.DENY, policy.decide(RoleCode.OPERATIONS_REVIEWER, LegalLevel.LEVEL_1_REGULATORY));
        assertEquals(WriteDecision.DENY, policy.decide(RoleCode.AUDITOR_READ_ONLY, LegalLevel.LEVEL_1_REGULATORY));

        assertEquals(WriteDecision.REQUIRES_APPROVAL, policy.decide(RoleCode.SYSTEM_SERVICE, LegalLevel.LEVEL_2_INTERNAL_POLICY));
        assertEquals(WriteDecision.REQUIRES_APPROVAL, policy.decide(RoleCode.KNOWLEDGE_ADMIN, LegalLevel.LEVEL_2_INTERNAL_POLICY));
        assertEquals(WriteDecision.REQUIRES_APPROVAL, policy.decide(RoleCode.DOMAIN_EXPERT, LegalLevel.LEVEL_2_INTERNAL_POLICY));
        assertEquals(WriteDecision.REQUIRES_APPROVAL, policy.decide(RoleCode.COMPLIANCE_REVIEWER, LegalLevel.LEVEL_2_INTERNAL_POLICY));
        assertEquals(WriteDecision.DENY, policy.decide(RoleCode.OPERATIONS_REVIEWER, LegalLevel.LEVEL_2_INTERNAL_POLICY));
        assertEquals(WriteDecision.DENY, policy.decide(RoleCode.AUDITOR_READ_ONLY, LegalLevel.LEVEL_2_INTERNAL_POLICY));

        assertEquals(WriteDecision.ALLOW, policy.decide(RoleCode.SYSTEM_SERVICE, LegalLevel.LEVEL_3_OPERATING_MANUAL));
        assertEquals(WriteDecision.ALLOW, policy.decide(RoleCode.KNOWLEDGE_ADMIN, LegalLevel.LEVEL_3_OPERATING_MANUAL));
        assertEquals(WriteDecision.ALLOW, policy.decide(RoleCode.DOMAIN_EXPERT, LegalLevel.LEVEL_3_OPERATING_MANUAL));
        assertEquals(WriteDecision.ALLOW, policy.decide(RoleCode.COMPLIANCE_REVIEWER, LegalLevel.LEVEL_3_OPERATING_MANUAL));
        assertEquals(WriteDecision.ALLOW, policy.decide(RoleCode.OPERATIONS_REVIEWER, LegalLevel.LEVEL_3_OPERATING_MANUAL));
        assertEquals(WriteDecision.DENY, policy.decide(RoleCode.AUDITOR_READ_ONLY, LegalLevel.LEVEL_3_OPERATING_MANUAL));
    }

    @Test
    void nullOrUnknownInputsDenyByDefault() {
        assertEquals(WriteDecision.DENY, policy.decide(null, LegalLevel.LEVEL_1_REGULATORY));
        assertEquals(WriteDecision.DENY, policy.decide(RoleCode.KNOWLEDGE_ADMIN, null));
        assertArrayEquals(new WriteDecision[] { WriteDecision.ALLOW, WriteDecision.REQUIRES_APPROVAL, WriteDecision.DENY }, WriteDecision.values());
    }
}
