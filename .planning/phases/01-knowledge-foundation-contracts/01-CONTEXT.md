# Phase 1: Knowledge Foundation & Contracts - Context

**Gathered:** 2026-05-11
**Status:** Ready for planning

<domain>
## Phase Boundary

Phase 1 delivers the shared contract layer for the whole bank knowledge-engineering platform. It defines the knowledge source registry, canonical atom schema, knowledge type catalog, five-level process/scenario model, scene-tag anchor rule, traceability fields, and authority/RBAC constraints that later phases must build on.

This phase does **not** implement the full ingestion pipeline, NLP extraction, graph assembly, Q&A retrieval, Drools rule execution, orchestration runtime, or evaluation dashboards. Those belong to later roadmap phases. Phase 1 should produce durable domain/data contracts and minimal management surfaces needed to create and validate foundational records.

</domain>

<decisions>
## Implementation Decisions

### Data contract
- **D-01:** Treat the PPT's 17-field atom JSON as the canonical core contract for `KnowledgeAtomCore`: `atom_id`, `rule_type`, `legal_level`, `article_reference`, `who`, `how`, `when`, `what`, `content_original`, `is_ambiguous`, `review_reason`, `source_document`, `specific_clause`, `business_categories`, `related_scenarios`, `parameters`, `where`.
- **D-02:** Keep the 17-field core stable and validated; platform metadata such as version number, status, created/updated actors, timestamps, approval state, audit event IDs, effective date, superseded-by links, and tenant/deployment metadata should live in adjacent version/source/governance records or an explicit metadata envelope, not by silently mutating the core 17-field contract.
- **D-03:** `atom_id` should be immutable after creation. If an atom changes materially, create a new version for the same logical atom or an explicit replacement relationship rather than overwriting history.
- **D-04:** `parameters` is the only flexible field inside the 17-field core for domain-specific variables such as numeric thresholds, document types, months, amounts, ratios, and channel conditions. It must remain typed/validated enough for later rule extraction.
- **D-05:** Empty/unknown 4W1H fields are allowed only as explicit nullable/unknown states with `is_ambiguous=true` and a `review_reason`; silent blanks should fail validation for production-ready atoms.

### Knowledge source and authority model
- **D-06:** Separate `source_type` from `legal_level`. `legal_level` expresses authority tier from the PPT's static hierarchy; `source_type` expresses provenance category such as regulation, internal policy, operating procedure, expert experience, historical case, or dynamic-data-derived insight.
- **D-07:** Seed legal authority tiers as: `1 = regulatory/external mandatory source`, `2 = internal business-domain policy/procedure`, `3 = operating execution manual/detail`. Expert experience, historical cases, and dynamic insights must be marked by `source_type` and should not masquerade as high-authority static rules unless approved into a formal source.
- **D-08:** Every source record must preserve source reference, version/effective date where available, owning department or domain, and whether the source is static authoritative knowledge or dynamic/observational knowledge.

### Knowledge type catalog
- **D-09:** Resolve the PPT's apparent type-count inconsistency conservatively: Phase 1 seeds the 7 named core rule types from the knowledge-type slides — 禁止类、义务类、授权类、限制类、程序类、披露类、处罚类 — as canonical required types.
- **D-10:** The catalog must be versioned and extensible with subtypes/aliases so a later “11 knowledge types real-time recognition” requirement can be added without breaking existing atoms. Do not hardcode only seven forever; do not invent the missing four types in Phase 1 without evidence.
- **D-11:** Each atom has exactly one canonical `rule_type` at the core level. Multiple subtypes/tags may be allowed outside `rule_type`, but conflicting canonical types must be rejected or sent to review.

### Five-level process and scenario model
- **D-12:** Model the process hierarchy exactly as the PPT describes: value chain → business domain → scenario process → process stage → process step.
- **D-13:** Anchor `related_scenarios` only to level-3 `scenario_process` records. Levels 4 and 5 should support ordering, navigation, execution touchpoints, and later integration with UI paths/transaction codes, but they should not become competing scene-tag anchors.
- **D-14:** Scenario tags must be unique, stable identifiers with human-readable names. Renames should preserve identity so atoms do not lose scenario associations.
- **D-15:** Phase 1 should define the model and basic CRUD/validation for process hierarchy and scenario tags; graph edges such as `hasNextStep`, `dependsOn`, and `conflictsWith` are Phase 3 scope.

### Traceability, RBAC, and governance constraints
- **D-16:** Phase 1 must define governance constraints but avoid implementing the full review workflow. Full conflict detection, workbench operations, multi-level approval flows, and audit dashboards belong to Phase 4.
- **D-17:** Define initial roles for downstream planning: system service, knowledge admin, domain expert, compliance reviewer, operations reviewer, auditor/read-only reviewer. Exact naming can change, but these responsibility boundaries should remain.
- **D-18:** Modification authority should be bound to `legal_level`: level-1 regulatory/external knowledge requires compliance/head-office level approval; level-2 internal policy requires domain owner approval; level-3 operating execution knowledge can be maintained by authorized operations/domain roles with audit trail.
- **D-19:** All future user-facing or system-facing conclusions must be traceable back to atom ID, source document, article/reference, legal level, original content, and version history. This traceability requirement starts in Phase 1 even though Q&A and rule execution are later phases.

### Module-level execution and testing
- **D-20:** During Phase 1 execution, treat each bounded module as an independently usable mini-project, not only as a piece of the final integrated application.
- **D-21:** Each module must expose clear input/output behavior that can be exercised independently: source registry fixtures in and validated source records out; atom JSON/CSV rows in and validation results out; type-catalog inputs in and canonical/alias decisions out; process/scenario inputs in and hierarchy/anchor decisions out; governance inputs in and authorization/audit/traceability decisions out.
- **D-22:** Every module must have focused tests that can run without relying on the whole phase flow. Integrated verification is still required, but it cannot replace standalone module contract tests.

### the agent's Discretion
- Exact table/collection names, ORM/entity names, storage backend, ID prefix details, UI layout, validation library, and migration mechanics are left to research/planning as long as they preserve the contracts above.
- Planner may choose whether Phase 1 delivers only backend/domain contracts or also a minimal admin surface, depending on the target stack and implementation cost.
- Planner may define additional metadata fields required by the chosen framework/security model if they do not weaken the 17-field core contract.

</decisions>

<canonical_refs>
## Canonical References

**Downstream agents MUST read these before planning or implementing.**

### Source requirements
- `/Users/yyhhl/Desktop/code/financial-ex/data` — User-provided reusable data source from the related `financial-ex` project. Raw docs include banking/regulatory `.docx` files; processed data includes atom CSV/XLSX, business taxonomy JSON/XLSX, graph JSON/Cypher, rule KG, compliance recall reports. Phase 1 planning may use these as sample/seed data and schema references, especially `processed/legal_atoms_evaluated_final.csv`, `processed/business_taxonomy_catalog.json`, `processed/business_taxonomy_graph.json`, and `processed/reference_rule_kg.json`.
- `银行知识工程实施方案V3.0.pptx` — Primary requirements deck supplied by the user; defines knowledge modeling, organization, application, evaluation, metrics, and technology references.
- `.planning/PROJECT.md` — Project vision, core value, constraints, out-of-scope boundaries, and key decisions derived from the PPT.
- `.planning/REQUIREMENTS.md` — Atomic v1 requirements and Phase 1 mappings: MOD-01, MOD-04, MOD-05, ORG-01, ORG-02, NFR-03, NFR-04.
- `.planning/ROADMAP.md` — Phase boundary, success criteria, and plan slots for Phase 1.
- `.planning/STATE.md` — Current state and known concern about the 7-type vs 11-type terminology inconsistency.

### Relevant PPT sections
- Slides 4-8 — Static/dynamic knowledge, seven-step modeling, 4W1H, 17-field JSON, and seven core knowledge types.
- Slides 9, 14-22 — Management organization, five-level process model, scenario tag anchoring, multidimensional tags, and technical implementation steps.
- Slides 27-30 — Source categories, authority/weight metadata, and source/weight graph representation.
- Slides 31-34 — Lifecycle, conflict detection, manual review, versioning, RBAC, and continuous optimization constraints.

</canonical_refs>

<code_context>
## Existing Code Insights

### Reusable Assets
- No application code exists yet. This is a greenfield project initialized from a requirements deck.
- `/Users/yyhhl/Desktop/code/financial-ex/data` is available as a seed/sample data corpus. Notable files observed: `raw/*.docx` regulatory/account-management documents; `processed/legal_atoms_evaluated_final.csv` with columns matching the 17-field atom model plus evaluation fields; `processed/business_taxonomy_catalog.json` with `entries` and `scenes`; `processed/business_taxonomy_graph.json` with `nodes` and `edges`; `processed/reference_rule_kg.json` with rule nodes/edges.
- Existing GSD planning artifacts are reusable as requirements anchors: `.planning/PROJECT.md`, `.planning/REQUIREMENTS.md`, `.planning/ROADMAP.md`, `.planning/STATE.md`.

### Established Patterns
- Planning docs are committed to git and the project uses GSD phase directories under `.planning/phases/`.
- Workflow config is YOLO mode with standard granularity, parallel execution, and research/plan-check/verifier enabled for phase work.

### Integration Points
- Phase 1 outputs will become the integration contract for later phases: ingestion pipeline (Phase 2), graph/scenario assembly (Phase 3), governance/review (Phase 4), Q&A (Phase 5), rules (Phase 6), orchestration (Phase 7), and evaluation loop (Phase 8).

</code_context>

<specifics>
## Specific Ideas

- User explicitly said data can be used from `/Users/yyhhl/Desktop/code/financial-ex/data`; downstream planning should treat it as available sample/seed data, not as a production dependency unless copied/imported deliberately.
- User explicitly emphasized during execution that every module should be tested separately and treated as a standalone small project with independently usable input/output contracts, not only validated through the overall implementation.

- Preserve the PPT language and conceptual model in the first implementation so downstream stakeholders can map system entities back to the source deck.
- Treat `related_scenarios` as a strategic design decision, not a generic tag: it must point to level-3 scenario processes.
- The “7 core types vs 11 real-time types” mismatch is a known Phase 1 modeling concern; solve through extensibility, not by guessing missing categories.
- Traceability and auditability are non-negotiable even before Q&A/rules features exist.

</specifics>

<deferred>
## Deferred Ideas

- NLP extraction, BERT model selection, confidence scoring, and document slicing implementation — Phase 2.
- Graph edges, scenario knowledge package assembly, relationship navigation, and weight-driven sorting — Phase 3.
- Conflict detection algorithms, review workbench, approval workflow execution, and audit dashboard — Phase 4.
- API/GraphQL surfaces for Q&A, hybrid retrieval, and LLM/RAG answer generation — Phase 5.
- Drools rule generation and L1-L4 execution service — Phase 6.
- Coworks/Skills orchestration runtime and realtime event processing — Phase 7.
- Evaluation dashboards,回检工单, trigger thresholds, and closed-loop optimization — Phase 8.

</deferred>

---

*Phase: 01-knowledge-foundation-contracts*
*Context gathered: 2026-05-11*
