package com.example.knowledge.governance;

import java.util.*;

public interface AuditEventRepository {
    AuditEvent save(AuditEvent event);
    Optional<AuditEvent> findById(String auditEventId);

    static AuditEventRepository inMemory() { return new InMemoryAuditEventRepository(); }
}

final class InMemoryAuditEventRepository implements AuditEventRepository {
    private final Map<String, AuditEvent> events = new LinkedHashMap<>();

    public AuditEvent save(AuditEvent event) {
        events.put(event.auditEventId(), event);
        return event;
    }

    public Optional<AuditEvent> findById(String auditEventId) { return Optional.ofNullable(events.get(auditEventId)); }
}
