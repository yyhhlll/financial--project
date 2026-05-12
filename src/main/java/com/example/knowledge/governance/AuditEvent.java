package com.example.knowledge.governance;

import java.time.Instant;

public record AuditEvent(
        String auditEventId,
        RoleCode actorRole,
        String actorId,
        AuditAction action,
        String targetType,
        String targetId,
        Instant occurredAt,
        String reason
) {
    public AuditEvent {
        if (auditEventId == null || auditEventId.isBlank()) throw new IllegalArgumentException("auditEventId is required");
        if (actorRole == null) throw new NullPointerException("actorRole is required");
        if (actorId == null || actorId.isBlank()) throw new IllegalArgumentException("actorId is required");
        if (action == null) throw new NullPointerException("action is required");
        if (targetType == null || targetType.isBlank()) throw new IllegalArgumentException("targetType is required");
        if (targetId == null || targetId.isBlank()) throw new IllegalArgumentException("targetId is required");
        if (reason == null || reason.isBlank()) throw new IllegalArgumentException("reason is required");
        occurredAt = occurredAt == null ? Instant.now() : occurredAt;
    }
}
