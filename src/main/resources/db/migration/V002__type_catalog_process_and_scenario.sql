CREATE TABLE knowledge_type_catalog (
    type_code text PRIMARY KEY CHECK (type_code IN ('PROHIBITION','OBLIGATION','AUTHORIZATION','LIMITATION','PROCEDURE','DISCLOSURE','PENALTY')),
    display_name_zh text NOT NULL,
    description text,
    catalog_version text NOT NULL,
    active_from date NOT NULL,
    active_to date,
    canonical boolean NOT NULL DEFAULT true
);

CREATE TABLE knowledge_type_alias (
    alias_code text PRIMARY KEY,
    alias_name_zh text NOT NULL,
    canonical_type_code text NOT NULL REFERENCES knowledge_type_catalog(type_code),
    subtype_code text
);

INSERT INTO knowledge_type_catalog (type_code, display_name_zh, description, catalog_version, active_from, canonical) VALUES
('PROHIBITION', '禁止类', 'PPT V3 canonical phase-1 rule type', 'PPT_V3_PHASE1', DATE '2026-05-12', true),
('OBLIGATION', '义务类', 'PPT V3 canonical phase-1 rule type', 'PPT_V3_PHASE1', DATE '2026-05-12', true),
('AUTHORIZATION', '授权类', 'PPT V3 canonical phase-1 rule type', 'PPT_V3_PHASE1', DATE '2026-05-12', true),
('LIMITATION', '限制类', 'PPT V3 canonical phase-1 rule type', 'PPT_V3_PHASE1', DATE '2026-05-12', true),
('PROCEDURE', '程序类', 'PPT V3 canonical phase-1 rule type', 'PPT_V3_PHASE1', DATE '2026-05-12', true),
('DISCLOSURE', '披露类', 'PPT V3 canonical phase-1 rule type', 'PPT_V3_PHASE1', DATE '2026-05-12', true),
('PENALTY', '处罚类', 'PPT V3 canonical phase-1 rule type', 'PPT_V3_PHASE1', DATE '2026-05-12', true);

CREATE TABLE process_node (
    node_id text PRIMARY KEY,
    parent_id text REFERENCES process_node(node_id),
    level text NOT NULL CHECK (level IN ('VALUE_CHAIN','BUSINESS_DOMAIN','SCENARIO_PROCESS','PROCESS_STAGE','PROCESS_STEP')),
    stable_code text NOT NULL,
    name_zh text NOT NULL,
    sort_order int NOT NULL DEFAULT 0,
    active boolean NOT NULL DEFAULT true,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now(),
    UNIQUE(parent_id, stable_code),
    CHECK ((parent_id IS NOT NULL) OR level = 'VALUE_CHAIN')
);

CREATE TABLE scenario_tag (
    tag_id text PRIMARY KEY,
    scenario_process_id text NOT NULL REFERENCES process_node(node_id),
    stable_code text NOT NULL UNIQUE,
    name_zh text NOT NULL,
    description text,
    active boolean NOT NULL DEFAULT true,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now()
);
