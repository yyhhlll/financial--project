CREATE TABLE knowledge_source (
    source_id text PRIMARY KEY,
    source_type text NOT NULL CHECK (source_type IN ('REGULATION','INTERNAL_POLICY','OPERATING_PROCEDURE','EXPERT_EXPERIENCE','HISTORICAL_CASE','DYNAMIC_INSIGHT')),
    source_reference text NOT NULL,
    version_label text,
    effective_date date,
    legal_level int NOT NULL CHECK (legal_level IN (1,2,3)),
    owner_department text,
    is_static_authoritative boolean NOT NULL,
    approved_formal_source boolean NOT NULL DEFAULT false,
    created_at timestamptz NOT NULL DEFAULT now(),
    CHECK (approved_formal_source OR legal_level <> 1 OR source_type IN ('REGULATION','INTERNAL_POLICY','OPERATING_PROCEDURE'))
);
