package com.example.knowledge.governance;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class AuditAttributionContractTest {
    @Test
    void auditEventRequiresActorActionTargetTimestampAndReason() {
        AuditEvent event = new AuditEvent("AUD-1", RoleCode.KNOWLEDGE_ADMIN, "u-100", AuditAction.AUTHORIZE_REQUIRES_APPROVAL, "knowledge_atom_version", "A-1:2", Instant.parse("2026-05-12T00:00:00Z"), "level-1 write requires approval");
        AuditEvent saved = AuditEventRepository.inMemory().save(event);

        assertEquals("AUD-1", saved.auditEventId());
        assertEquals(RoleCode.KNOWLEDGE_ADMIN, saved.actorRole());
        assertEquals("u-100", saved.actorId());
        assertEquals(AuditAction.AUTHORIZE_REQUIRES_APPROVAL, saved.action());
        assertEquals("knowledge_atom_version", saved.targetType());
        assertEquals("A-1:2", saved.targetId());
        assertNotNull(saved.occurredAt());
        assertEquals("level-1 write requires approval", saved.reason());
    }

    @Test
    void missingReasonOrActorIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new AuditEvent("AUD-2", RoleCode.KNOWLEDGE_ADMIN, "u-100", AuditAction.CREATE, "source", "SRC-1", Instant.now(), " "));
        assertThrows(NullPointerException.class, () -> new AuditEvent("AUD-3", null, "u-100", AuditAction.CREATE, "source", "SRC-1", Instant.now(), "create source"));
    }
}
