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
