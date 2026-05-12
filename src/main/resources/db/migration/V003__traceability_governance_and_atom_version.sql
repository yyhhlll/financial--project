CREATE TABLE knowledge_atom_version (
    atom_id text NOT NULL REFERENCES atom_core_contract(atom_id),
    version_number int NOT NULL CHECK (version_number >= 1),
    status text NOT NULL CHECK (status IN ('DRAFT','ACTIVE','SUPERSEDED','RETIRED')),
    source_id text NOT NULL REFERENCES knowledge_source(source_id),
    created_by text NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now(),
    change_reason text NOT NULL,
    superseded_by_version int,
    PRIMARY KEY(atom_id, version_number),
    UNIQUE(atom_id, version_number)
);

CREATE TABLE knowledge_atom_related_scenario (
    atom_id text NOT NULL REFERENCES atom_core_contract(atom_id),
    scenario_tag_id text NOT NULL REFERENCES scenario_tag(tag_id),
    PRIMARY KEY(atom_id, scenario_tag_id)
);

CREATE TABLE audit_event (
    audit_event_id text PRIMARY KEY,
    actor_role text NOT NULL CHECK (actor_role IN ('SYSTEM_SERVICE','KNOWLEDGE_ADMIN','DOMAIN_EXPERT','COMPLIANCE_REVIEWER','OPERATIONS_REVIEWER','AUDITOR_READ_ONLY')),
    actor_id text NOT NULL,
    action text NOT NULL CHECK (action IN ('CREATE','UPDATE','RETIRE','AUTHORIZE_DENIED','AUTHORIZE_REQUIRES_APPROVAL')),
    target_type text NOT NULL,
    target_id text NOT NULL,
    occurred_at timestamptz NOT NULL DEFAULT now(),
    reason text NOT NULL CHECK (btrim(reason) <> '')
);
