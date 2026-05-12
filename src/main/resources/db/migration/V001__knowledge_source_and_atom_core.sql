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

CREATE TABLE atom_core_contract (
    atom_id text PRIMARY KEY,
    rule_type text NOT NULL CHECK (rule_type IN ('PROHIBITION','OBLIGATION','AUTHORIZATION','LIMITATION','PROCEDURE','DISCLOSURE','PENALTY')),
    legal_level int NOT NULL CHECK (legal_level IN (1,2,3)),
    source_document text NOT NULL,
    article_reference text NOT NULL,
    specific_clause text,
    content_original text NOT NULL,
    is_ambiguous boolean NOT NULL,
    review_reason text NOT NULL DEFAULT '',
    atom_core_json jsonb NOT NULL,
    CHECK (is_ambiguous OR (atom_core_json->>'who') IS NOT NULL AND btrim(atom_core_json->>'who') <> ''),
    CHECK (is_ambiguous OR (atom_core_json->>'how') IS NOT NULL AND btrim(atom_core_json->>'how') <> ''),
    CHECK (is_ambiguous OR (atom_core_json->>'when') IS NOT NULL AND btrim(atom_core_json->>'when') <> ''),
    CHECK (is_ambiguous OR (atom_core_json->>'what') IS NOT NULL AND btrim(atom_core_json->>'what') <> ''),
    CHECK (is_ambiguous OR (atom_core_json->>'where') IS NOT NULL AND btrim(atom_core_json->>'where') <> ''),
    CHECK (NOT is_ambiguous OR btrim(review_reason) <> '')
);
