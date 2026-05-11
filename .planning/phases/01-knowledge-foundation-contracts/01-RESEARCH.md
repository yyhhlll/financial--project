# Phase 01: Knowledge Foundation & Contracts - Research

**Researched:** 2026-05-11  
**Domain:** Bank knowledge-engineering domain contracts, validation, traceability, and RBAC foundations  
**Confidence:** MEDIUM — domain constraints are HIGH confidence from project artifacts/PPT extraction; implementation stack recommendation is MEDIUM because no user-selected app stack exists yet.

<user_constraints>
## User Constraints (from CONTEXT.md)

**Source tag for this entire section:** [VERIFIED: `.planning/phases/01-knowledge-foundation-contracts/01-CONTEXT.md`]

### Locked Decisions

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

### Claude's Discretion

### the agent's Discretion
- Exact table/collection names, ORM/entity names, storage backend, ID prefix details, UI layout, validation library, and migration mechanics are left to research/planning as long as they preserve the contracts above.
- Planner may choose whether Phase 1 delivers only backend/domain contracts or also a minimal admin surface, depending on the target stack and implementation cost.
- Planner may define additional metadata fields required by the chosen framework/security model if they do not weaken the 17-field core contract.

### Deferred Ideas (OUT OF SCOPE)

## Deferred Ideas

- NLP extraction, BERT model selection, confidence scoring, and document slicing implementation — Phase 2.
- Graph edges, scenario knowledge package assembly, relationship navigation, and weight-driven sorting — Phase 3.
- Conflict detection algorithms, review workbench, approval workflow execution, and audit dashboard — Phase 4.
- API/GraphQL surfaces for Q&A, hybrid retrieval, and LLM/RAG answer generation — Phase 5.
- Drools rule generation and L1-L4 execution service — Phase 6.
- Coworks/Skills orchestration runtime and realtime event processing — Phase 7.
- Evaluation dashboards,回检工单, trigger thresholds, and closed-loop optimization — Phase 8.
</user_constraints>

<phase_requirements>
## Phase Requirements

| ID | Description | Research Support |
|----|-------------|------------------|
| MOD-01 | 用户可以导入监管制度、内部制度、操作手册、专家经验、历史案例等知识源，并记录来源类型、来源引用、版本、生效日期和权威层级。 | Implement `knowledge_source` registry with `source_type`, `source_reference`, `version`, `effective_date`, `owner_department`, `legal_level`, and static/dynamic classification. [VERIFIED: `.planning/REQUIREMENTS.md`; VERIFIED: PPT slides 4, 27, 29 extraction] |
| MOD-04 | 系统可以将原子知识保存为十七字段 JSON，并校验必填字段、字段类型和来源追溯信息。 | Publish `KnowledgeAtomCore` as a Java record plus JSON Schema Draft 2020-12; enforce Bean Validation and database constraints before persistence. [VERIFIED: `.planning/REQUIREMENTS.md`; CITED: https://json-schema.org/specification; CITED: https://docs.spring.io/spring-boot/reference/io/validation.html] |
| MOD-05 | 系统可以将原子知识归类为禁止类、义务类、授权类、限制类、程序类、披露类、处罚类等核心知识类型之一。 | Seed a versioned `knowledge_type_catalog` with the seven PPT core rule types; enforce one active canonical `rule_type` per atom. [VERIFIED: PPT slides 7-8 extraction; VERIFIED: `01-CONTEXT.md`] |
| ORG-01 | 用户可以维护银行五级流程模型：价值链、业务领域、场景流程、流程环节、流程步骤。 | Use one normalized `process_node` table with `level` enum, parent FK, ordering, stable code, and level transition constraints. [VERIFIED: PPT slides 15, 20-22 extraction] |
| ORG-02 | 系统可以将场景标签固定锚定到第三级“场景流程”，并确保场景标签具备唯一标识。 | Use `scenario_tag` as a stable identifier record that has a mandatory FK to a level-3 `scenario_process`; never point `related_scenarios` at levels 4/5. [VERIFIED: PPT slides 15, 20-22 extraction; VERIFIED: `01-CONTEXT.md`] |
| NFR-03 | 问答、审核、编排结论必须可解释、可追溯到原子知识、来源文档、条款引用和版本记录。 | Phase 1 must store atom/source/version trace fields and expose a read model that later Q&A/rule phases can cite. [VERIFIED: `.planning/REQUIREMENTS.md`; VERIFIED: PPT slides 6, 14, 31, 34 extraction] |
| NFR-04 | 高 legal_level 知识的修改权限必须通过 RBAC 与多级审批控制。 | Phase 1 should define roles, legal-level write policy, and fail-closed authorization hooks; full approval workflow execution is Phase 4. [VERIFIED: `.planning/REQUIREMENTS.md`; VERIFIED: PPT slides 33-34 extraction; CITED: https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html] |
</phase_requirements>

## Summary

Phase 1 should be planned as a **contract-first foundation**, not as a knowledge-extraction or graph application phase. [VERIFIED: `01-CONTEXT.md`; VERIFIED: `.planning/ROADMAP.md`] The durable deliverables are: source registry, canonical 17-field atom core, metadata/version envelope, seven-type extensible catalog, five-level process hierarchy, scenario tags anchored only to level-3 scenario processes, traceability fields, and RBAC/legal-level constraints. [VERIFIED: PPT slides 4-8, 15, 20-22, 27, 31-34 extraction]

**Primary recommendation:** scaffold a minimal Java/Spring Boot contract service using Spring Boot 4.0.6, Java 25 LTS, PostgreSQL 18, Flyway migrations, Bean Validation, JSON Schema 2020-12, Spring Security, and JUnit/Testcontainers; keep all NLP, graph assembly, Q&A, Drools execution, orchestration, and evaluation out of scope. [CITED: https://docs.spring.io/spring-boot/system-requirements.html; CITED: https://www.postgresql.org/docs/release/; CITED: https://json-schema.org/specification; ASSUMED: Java/Spring is the best greenfield stack fit because later roadmap components include Drools, Kafka, Flink, REST/GraphQL, and enterprise RBAC]

The highest planning risk is treating the 17-field core JSON as “just a JSON blob.” [VERIFIED: PPT slides 6 and 14 extraction] The planner should require typed domain objects, a published JSON Schema, database constraints for identity/foreign-key invariants, explicit unknown/null semantics for 4W1H, and a separate metadata/version/governance envelope so later phases can evolve without breaking the core contract. [CITED: https://www.postgresql.org/docs/current/datatype-json.html; CITED: https://www.postgresql.org/docs/current/ddl-constraints.html; VERIFIED: `01-CONTEXT.md`]

## Project Constraints (from AGENTS.md / project docs)

- No `CLAUDE.md` exists in the repository, so there are no additional CLAUDE.md directives to enforce. [VERIFIED: shell check 2026-05-11]
- No project-local skills exist under `.claude/skills/` or `.agents/skills/`. [VERIFIED: shell check 2026-05-11]
- GSD workflow enforcement says file-changing work should start through a GSD entry point and planning artifacts should stay in sync. [VERIFIED: `AGENTS.md`]
- Existing stack/conventions/architecture docs are placeholders, so Phase 1 may establish first concrete implementation conventions. [VERIFIED: `AGENTS.md`; VERIFIED: `.planning/PROJECT.md`]
- Project constraints include traceability to `atom_id`, `source_document`, `article_reference`, `legal_level`, original text, and version history; high-legal-level changes require human review/multi-level approval and audit records. [VERIFIED: `AGENTS.md`; VERIFIED: `.planning/PROJECT.md`]

## Available Seed / Sample Data

The path `/Users/yyhhl/Desktop/code/financial-ex/data` is available as an external input data source for Phase 1 planning. [VERIFIED: user message 2026-05-11; VERIFIED: shell listing 2026-05-11] It contains `raw/` source documents and `processed/` generated artifacts, including 25 `.docx` raw source documents, 14 `.json` files, 12 `.xlsx` files, 2 `.cypher` files, and 1 `.csv` file. [VERIFIED: shell file count 2026-05-11]

Key reusable artifacts for Phase 1 planning:

| Path | Observed Contents | Phase 1 Use |
|------|-------------------|-------------|
| `/Users/yyhhl/Desktop/code/financial-ex/data/raw/` | Bank/payment/account-management source documents such as PBOC notices, account-management rules, payment-settlement rules, and prompt docs. [VERIFIED: shell listing 2026-05-11] | Use as seed `knowledge_source` examples and source-registry fixture names; do not implement document slicing/NLP in Phase 1. [VERIFIED: deferred Phase 2 scope] |
| `processed/legal_atoms_evaluated_final.csv` | CSV columns include the 17 atom fields plus `reconstructed_text`, `bert_score`, and `final_status`; sample rows use values such as `atom_id`, `rule_type`, `legal_level`, `article_reference`, `who`, `how`, `when`, `what`, `source_document`, `business_categories`, and `related_scenarios`. [VERIFIED: CSV header/sample read 2026-05-11] | Use as contract-test fixtures and migration seed candidates after mapping legacy values like `OBL_MANDATORY` and `L3_DEPT_RULE` into Phase 1 canonical catalog/legal levels. [ASSUMED; VERIFIED: D-07/D-09] |
| `processed/business_taxonomy_catalog.json` | JSON contains `metadata`, 85 `entries`, and 336 `scenes`; sample `scene_key` format is `BIZ-01-01-SCENE-01`. [VERIFIED: JSON inspection 2026-05-11] | Use as candidate business-category and scenario-tag seed data, but validate that scenes map to level-3 `SCENARIO_PROCESS` before accepting. [VERIFIED: ORG-02; ASSUMED] |
| `processed/business_taxonomy_graph.json` | JSON contains 3,288 nodes and 6,428 edges. [VERIFIED: JSON inspection 2026-05-11] | Treat as future Phase 3 graph reference only; Phase 1 may use node IDs/names to derive process/scenario seed fixtures but must not implement graph edges. [VERIFIED: deferred Phase 3 scope] |
| `processed/reference_rule_compliance_report.json` and `processed/sample_two_doc_compliance_report.json` | Compliance report JSONs expose `overall_status`, `summary`, and `results`; one inspected report is `PASS` and another is `FAIL`. [VERIFIED: JSON inspection 2026-05-11] | Use as examples for validation-output shape only if the planner wants contract-test fixtures; full compliance checking is later-scope. [VERIFIED: deferred Phase 4 scope; ASSUMED] |
| `processed/phase1_entities_checkpoint.xlsx` | XLSX exists but detailed parsing was not available because `openpyxl` is not installed in this environment. [VERIFIED: shell/Python audit 2026-05-11] | Planner should inspect with spreadsheet tooling before execution; likely a useful Phase 1 seed/entity checkpoint. [ASSUMED] |

Planning implication: add a Wave 0 task to copy or reference a **small, sanitized fixture subset** from `/Users/yyhhl/Desktop/code/financial-ex/data` into this project’s test resources, rather than coupling tests directly to an absolute external path. [ASSUMED] The fixture subset should include at least one source document name, one valid atom row, one ambiguous/invalid atom row if available, one taxonomy scene, and one compliance-report example. [ASSUMED]

## Standard Stack

### Core

| Library / Platform | Version | Purpose | Why Standard |
|---------|---------|---------|--------------|
| Java | 25 LTS recommended; Spring Boot supports Java 17 through 26 | Enterprise backend language/runtime | Java 25 is an LTS release in Oracle's roadmap, and Spring Boot 4.0.6 supports Java 17-26. [CITED: https://www.oracle.com/java/technologies/java-se-support-roadmap.html; CITED: https://docs.spring.io/spring-boot/system-requirements.html] |
| Spring Boot | 4.0.6 | Application scaffold, dependency management, validation/security/data starters | Current Spring Boot stable docs list 4.0.6 and define Maven/Gradle support and starter modules. [CITED: https://docs.spring.io/spring-boot/system-requirements.html] |
| Spring Web MVC | Boot-managed | Minimal REST/admin endpoints for foundational records | Spring Boot includes Web MVC auto-configuration modules and REST support in its managed module set. [CITED: https://docs.spring.io/spring-boot/system-requirements.html] |
| Spring Data JPA / Hibernate | Boot-managed | Normalized source, atom metadata, type catalog, process hierarchy, scenario tag persistence | Phase 1 needs relational integrity and audit-friendly entities rather than an unstructured document store. [VERIFIED: phase requirements; CITED: https://www.postgresql.org/docs/current/ddl-constraints.html] |
| PostgreSQL | 18.3 current patch line; 18.x recommended for new local/dev DB | System of record for Phase 1 contracts | PostgreSQL release notes list 18.3 as the latest 18-series patch and PostgreSQL supports `jsonb`, constraints, indexes, and relational FKs needed here. [CITED: https://www.postgresql.org/docs/release/; CITED: https://www.postgresql.org/docs/current/datatype-json.html; CITED: https://www.postgresql.org/docs/current/ddl-constraints.html] |
| Flyway | Boot starter / latest compatible module | Versioned schema migrations and seed data | Spring Boot explicitly supports Flyway, recommends using a single schema-generation mechanism, and documents versioned migration scripts. [CITED: https://docs.spring.io/spring-boot/how-to/data-initialization.html] |
| Jakarta Bean Validation / Hibernate Validator | Boot-managed | DTO/service validation for required fields, enum constraints, and conditional ambiguity rules | Spring Boot method validation is enabled when a Bean Validation implementation is on the classpath. [CITED: https://docs.spring.io/spring-boot/reference/io/validation.html] |
| JSON Schema | Draft 2020-12 | Published wire-level schema for the 17-field `KnowledgeAtomCore` | JSON Schema's latest meta-schema is 2020-12. [CITED: https://json-schema.org/specification] |
| networknt JSON Schema Validator | 3.0.x for Java 17+/Jackson 3 | Runtime/schema-test validation for the published atom JSON schema | The library supports JSON Schema Draft 2020-12 and 3.x targets Java 17+/Jackson 3. [CITED: https://github.com/networknt/json-schema-validator] |
| Spring Security | 7.x via Boot 4 stack | Request/method authorization hooks for RBAC/legal-level constraints | Spring Security documents request-based and method-based authorization support. [CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html] |

### Supporting

| Library / Tool | Version | Purpose | When to Use |
|---------|---------|---------|-------------|
| springdoc-openapi | 3.0.x if Boot 4 compatible in implementation spike | Generate OpenAPI docs for minimal admin/contract APIs | Use only if Phase 1 exposes REST endpoints; verify Boot 4 compatibility during Wave 0 because springdoc is not Spring-managed. [VERIFIED: web search 2026-05-11; ASSUMED: compatibility must be checked in build] |
| JUnit | 6.0.x or Boot-managed test stack | Unit tests for validators, fixtures, and policy rules | Use from Wave 0 to lock contract behavior before implementation. [VERIFIED: web search 2026-05-11; CITED: https://docs.spring.io/spring-boot/reference/testing/spring-boot-applications.html] |
| Testcontainers | 2.0.x or Boot-managed test stack | PostgreSQL-backed integration tests | Use for Flyway/schema/constraint validation if Docker daemon is available. [CITED: https://docs.spring.io/spring-boot/reference/testing/testcontainers.html] |
| Docker Compose | Docker CLI installed locally, daemon unavailable at research time | Local PostgreSQL/Testcontainers runtime | Planner must add setup/fallback because Docker CLI exists but daemon check failed. [VERIFIED: shell environment audit 2026-05-11] |

### Alternatives Considered

| Instead of | Could Use | Tradeoff |
|------------|-----------|----------|
| Java/Spring Boot | TypeScript/NestJS + Zod + Prisma | Faster contract iteration, but weaker alignment with later Drools/Flink/Kafka enterprise Java stack. [ASSUMED] |
| PostgreSQL system of record | MongoDB/document DB | Flexible JSON storage, but weaker built-in FK/unique/check constraints for process hierarchy, source registry, and RBAC traceability. [CITED: https://www.postgresql.org/docs/current/ddl-constraints.html] |
| Flyway | Liquibase | Liquibase is viable, but Flyway is simpler for SQL-first greenfield schemas and Spring Boot documents direct Flyway startup migration support. [CITED: https://docs.spring.io/spring-boot/how-to/data-initialization.html; ASSUMED] |
| Full admin UI | Backend API + seed fixtures only | UI may help demos but is not required to prove durable contracts; choose only if stakeholder UAT needs CRUD screens in Phase 1. [VERIFIED: `01-CONTEXT.md`; ASSUMED] |

**Installation / scaffold command shape:**
```bash
# After installing JDK 25 and Maven, generate a Spring Boot 4 app with:
# webmvc, data-jpa, validation, security, flyway, postgresql, actuator, testcontainers
```
[CITED: https://docs.spring.io/spring-boot/system-requirements.html]

**Version verification:** Spring Boot 4.0.6, PostgreSQL 18.3, JSON Schema 2020-12, and networknt 3.x support were verified against official docs/web sources on 2026-05-11. [CITED: https://docs.spring.io/spring-boot/system-requirements.html; CITED: https://www.postgresql.org/docs/release/; CITED: https://json-schema.org/specification; CITED: https://github.com/networknt/json-schema-validator]

## Architecture Patterns

### Recommended Project Structure

```text
src/main/java/com/example/knowledge/
├── KnowledgeFoundationApplication.java
├── atom/                 # 17-field core record, metadata envelope, validators
├── source/               # source registry and authority tier model
├── catalog/              # rule type catalog, aliases, versioning
├── process/              # five-level process hierarchy and scenario tags
├── governance/           # roles, legal-level policies, traceability/audit primitives
├── common/               # IDs, errors, validation groups, time/audit helpers
└── api/                  # minimal REST controllers if Phase 1 includes management endpoints

src/main/resources/
├── db/migration/         # Flyway V001__foundation_schema.sql, V002__seed_catalogs.sql
└── schemas/
    └── knowledge-atom-core.schema.json

src/test/java/com/example/knowledge/
├── atom/                 # schema/Bean Validation tests
├── source/               # source registry tests
├── process/              # hierarchy/scenario anchor tests
└── governance/           # RBAC/legal_level policy tests
```
[ASSUMED: package names; VERIFIED: phase scope and requirements]

### Pattern 1: Keep the 17-field core immutable and separate from metadata

**What:** Represent `KnowledgeAtomCore` as an immutable value object/record and store platform lifecycle fields in `KnowledgeAtomVersion` or an envelope table. [VERIFIED: `01-CONTEXT.md`]  
**When to use:** Use for every atom creation/update path in Phase 1. [VERIFIED: MOD-04, NFR-03]  
**Example:**
```java
public record KnowledgeAtomCore(
    String atomId,
    RuleTypeCode ruleType,
    int legalLevel,
    String articleReference,
    UnknownableText who,
    UnknownableText how,
    UnknownableText when,
    UnknownableText what,
    String contentOriginal,
    boolean ambiguous,
    String reviewReason,
    String sourceDocument,
    String specificClause,
    List<String> businessCategories,
    List<String> relatedScenarios,
    Map<String, Object> parameters,
    UnknownableText where
) {}
```
[ASSUMED: Java naming; VERIFIED: 17 fields from PPT slide 6 and `01-CONTEXT.md`; CITED: https://docs.spring.io/spring-boot/reference/io/validation.html]

### Pattern 2: Publish JSON Schema beside Java validation

**What:** Keep `schemas/knowledge-atom-core.schema.json` as the machine-readable wire contract and test Java serialization against it. [CITED: https://json-schema.org/specification; CITED: https://github.com/networknt/json-schema-validator]  
**When to use:** Use in contract tests, API docs, seed fixtures, and future Phase 2 extraction output validation. [VERIFIED: MOD-04; ASSUMED]  
**Example:**
```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "https://bank.example/schemas/knowledge-atom-core.schema.json",
  "type": "object",
  "required": ["atom_id", "rule_type", "legal_level", "article_reference", "who", "how", "when", "what", "content_original", "is_ambiguous", "source_document", "specific_clause", "business_categories", "related_scenarios", "parameters", "where"],
  "properties": {
    "atom_id": { "type": "string", "minLength": 1 },
    "rule_type": { "enum": ["PROHIBITION", "OBLIGATION", "AUTHORIZATION", "LIMITATION", "PROCEDURE", "DISCLOSURE", "PENALTY"] },
    "legal_level": { "enum": [1, 2, 3] },
    "parameters": { "type": "object" }
  },
  "additionalProperties": false
}
```
[CITED: https://json-schema.org/specification; VERIFIED: seven canonical types from PPT slides 7-8]

### Pattern 3: Model the five-level process as a constrained hierarchy

**What:** Use a normalized `process_node` table with `level` values `VALUE_CHAIN`, `BUSINESS_DOMAIN`, `SCENARIO_PROCESS`, `PROCESS_STAGE`, `PROCESS_STEP`, a parent FK, stable code, display name, and sibling order. [VERIFIED: PPT slides 15 and 20 extraction]  
**When to use:** Use for ORG-01 CRUD and for anchoring scenario tags. [VERIFIED: ORG-01, ORG-02]  
**Example constraint shape:**
```sql
-- Pseudocode: implement as CHECK/FK/trigger where needed.
CHECK (level in ('VALUE_CHAIN','BUSINESS_DOMAIN','SCENARIO_PROCESS','PROCESS_STAGE','PROCESS_STEP'));
UNIQUE (parent_id, code);
```
[CITED: https://www.postgresql.org/docs/current/ddl-constraints.html]

### Pattern 4: Scenario tags are identity records, not free-text labels

**What:** `related_scenarios` should contain stable scenario tag codes/IDs that resolve to `scenario_tag` records anchored to level-3 `SCENARIO_PROCESS` nodes. [VERIFIED: `01-CONTEXT.md`; VERIFIED: PPT slides 21-22 extraction]  
**When to use:** Use for atom validation and future retrieval index design. [VERIFIED: ORG-02; VERIFIED: PPT slide 19 extraction]  
**Implementation note:** Store atom-to-scenario associations in a join table for constraints and queries; serialize back to the 17-field JSON as an array. [ASSUMED; CITED: https://www.postgresql.org/docs/current/ddl-constraints.html]

### Pattern 5: RBAC plus legal-level policy is a domain policy, not controller-only logic

**What:** Define `Role`, `Authority`, and `LegalLevelWritePolicy` in the domain/service layer and enforce it with method-level authorization or service guards. [VERIFIED: NFR-04; CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html]  
**When to use:** Use on create/update/archive operations for source records, atom versions, rule type catalog entries, process nodes, and scenario tags. [VERIFIED: phase requirements; ASSUMED]  
**Security rule:** Authorization should be deny-by-default, validate permissions on every request, and use explicit configuration rather than relying on defaults. [CITED: https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html]

### Anti-Patterns to Avoid

- **JSON blob as the only atom model:** PostgreSQL `jsonb` is useful, but the 17 fields need typed validation and relational traceability. [CITED: https://www.postgresql.org/docs/current/datatype-json.html; VERIFIED: MOD-04]
- **Mutating the core schema for metadata:** Put lifecycle/version/audit fields in a metadata envelope or adjacent tables. [VERIFIED: D-02]
- **Free-text scenario strings:** They cannot enforce the level-3 anchor invariant. [VERIFIED: D-13; VERIFIED: ORG-02]
- **Hardcoding seven types forever:** Seed seven canonical types but version/alias the catalog for the known 7-vs-11 concern. [VERIFIED: `.planning/STATE.md`; VERIFIED: D-09/D-10]
- **Controller-only RBAC:** It misses service-level and future non-HTTP write paths. [CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html; CITED: https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html]

## Don't Hand-Roll

| Problem | Don't Build | Use Instead | Why |
|---------|-------------|-------------|-----|
| JSON contract validation | Ad hoc `Map<String,Object>` checks | JSON Schema 2020-12 + networknt validator + contract tests | JSON Schema defines a standard meta-schema and the validator supports Draft 2020-12. [CITED: https://json-schema.org/specification; CITED: https://github.com/networknt/json-schema-validator] |
| DTO/service validation | Manual null/type checks scattered through services | Jakarta Bean Validation annotations and validation groups | Spring Boot supports Bean Validation method validation when the implementation is on the classpath. [CITED: https://docs.spring.io/spring-boot/reference/io/validation.html] |
| Database evolution | Hibernate `ddl-auto=update` in real environments | Flyway SQL migrations | Spring Boot recommends one schema-generation mechanism and documents Flyway migrations. [CITED: https://docs.spring.io/spring-boot/how-to/data-initialization.html] |
| Authorization framework | Custom filters/role parsing | Spring Security request + method authorization | Spring Security provides request and method authorization support. [CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html] |
| Relational integrity | Application-only uniqueness/parent checks | PostgreSQL primary keys, foreign keys, unique/check constraints | PostgreSQL constraints reject invalid data at write time. [CITED: https://www.postgresql.org/docs/current/ddl-constraints.html] |
| Test database lifecycle | Shared manual DB | Testcontainers or Docker Compose DB | Spring Boot documents Testcontainers support for testing. [CITED: https://docs.spring.io/spring-boot/reference/testing/testcontainers.html] |

**Key insight:** Phase 1 is about making invalid foundational records impossible or loudly rejected; custom “best effort” validators will leak inconsistent atoms, scenario tags, and authority metadata into every later phase. [VERIFIED: phase requirements; ASSUMED]

## Common Pitfalls

### Pitfall 1: Treating `legal_level` and `source_type` as the same field
**What goes wrong:** Expert experience or dynamic insights get stored as if they were regulatory authority. [VERIFIED: D-06/D-07]  
**Why it happens:** PPT discusses static authority levels and source categories in nearby sections. [VERIFIED: PPT slides 4, 27, 29 extraction]  
**How to avoid:** Use separate enums/tables and require both on source records. [VERIFIED: D-06/D-08]  
**Warning signs:** `legal_level=1` appears on records whose source is expert experience, historical case, or dynamic-data insight. [VERIFIED: D-07]

### Pitfall 2: Allowing silent blanks in 4W1H
**What goes wrong:** Later Q&A/rule phases cannot explain or execute incomplete atoms. [VERIFIED: NFR-03; VERIFIED: PPT slide 6 extraction]  
**Why it happens:** Empty strings are easier to ingest than explicit unknown state. [ASSUMED]  
**How to avoid:** Use nullable/unknown wrappers and enforce `is_ambiguous=true` plus `review_reason` when any 4W1H field is unknown. [VERIFIED: D-05]  
**Warning signs:** Empty strings in `who`, `what`, `how`, `when`, or `where` with `is_ambiguous=false`. [VERIFIED: D-05]

### Pitfall 3: Anchoring scenario tags at the wrong process level
**What goes wrong:** `related_scenarios` points at stages/steps, so later scenario knowledge packages fragment by UI/action granularity. [VERIFIED: D-13; VERIFIED: PPT slide 21 extraction]  
**Why it happens:** Levels 4/5 are operationally concrete and tempting for tags. [ASSUMED]  
**How to avoid:** Add scenario tag FK constraints/service validation requiring `process_node.level = SCENARIO_PROCESS`. [VERIFIED: ORG-02; ASSUMED]  
**Warning signs:** Scenario tag names look like single teller actions rather than complete business outcomes. [VERIFIED: PPT slides 20-21 extraction]

### Pitfall 4: Solving Phase 4 workflow in Phase 1
**What goes wrong:** Approval engines, review dashboards, and conflict workbenches consume Phase 1 scope and delay foundational contracts. [VERIFIED: D-16; VERIFIED: deferred ideas]  
**Why it happens:** RBAC/legal-level constraints mention approval, but Phase 1 only needs constraints and hooks. [VERIFIED: NFR-04; VERIFIED: D-16/D-18]  
**How to avoid:** Implement policy definitions, audit primitives, and blocked/approval-required statuses only; leave executable workflow to Phase 4. [VERIFIED: D-16; ASSUMED]

### Pitfall 5: Using `jsonb` without typed indexed columns
**What goes wrong:** Queries and constraints become slow or impossible as later phases filter by `rule_type`, `legal_level`, `source_document`, and `related_scenarios`. [CITED: https://www.postgresql.org/docs/current/datatype-json.html; VERIFIED: QA/RULE future requirements]  
**Why it happens:** The PPT calls the atom a 17-field JSON object. [VERIFIED: PPT slide 6 extraction]  
**How to avoid:** Store canonical JSON for contract fidelity, but also keep relational columns/joins for identity, FK, and indexing invariants. [ASSUMED; CITED: https://www.postgresql.org/docs/current/ddl-constraints.html]

## Code Examples

### Bean Validation group for production-ready atoms
```java
public interface DraftValidation {}
public interface ProductionValidation {}

@AssertTrue(groups = ProductionValidation.class)
boolean hasReviewReasonWhenAmbiguous() {
    return !isAmbiguous() || (reviewReason() != null && !reviewReason().isBlank());
}
```
[CITED: https://docs.spring.io/spring-boot/reference/io/validation.html; VERIFIED: D-05]

### Flyway migration skeleton for source and catalog seeds
```sql
CREATE TABLE knowledge_source (
  source_id text PRIMARY KEY,
  source_type text NOT NULL,
  source_reference text NOT NULL,
  version_label text,
  effective_date date,
  legal_level int NOT NULL CHECK (legal_level IN (1,2,3)),
  owner_department text,
  is_static_authoritative boolean NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE knowledge_type_catalog (
  type_code text PRIMARY KEY,
  display_name_zh text NOT NULL,
  active_from date NOT NULL,
  active_to date,
  is_canonical boolean NOT NULL DEFAULT true
);
```
[CITED: https://docs.spring.io/spring-boot/how-to/data-initialization.html; CITED: https://www.postgresql.org/docs/current/ddl-constraints.html; VERIFIED: MOD-01/MOD-05]

### Scenario tag anchor constraint pattern
```sql
CREATE TABLE process_node (
  node_id text PRIMARY KEY,
  parent_id text REFERENCES process_node(node_id),
  level text NOT NULL CHECK (level IN (
    'VALUE_CHAIN','BUSINESS_DOMAIN','SCENARIO_PROCESS','PROCESS_STAGE','PROCESS_STEP'
  )),
  code text NOT NULL,
  name_zh text NOT NULL,
  sort_order int NOT NULL DEFAULT 0,
  UNIQUE (parent_id, code)
);

CREATE TABLE scenario_tag (
  tag_id text PRIMARY KEY,
  scenario_process_id text NOT NULL REFERENCES process_node(node_id),
  stable_code text NOT NULL UNIQUE,
  name_zh text NOT NULL
);
```
[CITED: https://www.postgresql.org/docs/current/ddl-constraints.html; VERIFIED: ORG-01/ORG-02; ASSUMED: cross-row level validation may need trigger/service validation]

## State of the Art

| Old Approach | Current Approach | When Changed | Impact |
|--------------|------------------|--------------|--------|
| Spring Boot 3.x baseline | Spring Boot 4.0.6 stable docs; Java 17 minimum and Java 26 compatibility | Verified 2026-05-11 | Greenfield can use Boot 4, but planners must install a JDK and verify library compatibility. [CITED: https://docs.spring.io/spring-boot/system-requirements.html] |
| Older JSON Schema drafts | JSON Schema 2020-12 latest meta-schema | Verified 2026-05-11 | Publish atom schema using 2020-12 and test validators against that dialect. [CITED: https://json-schema.org/specification] |
| PostgreSQL 17 as newest major | PostgreSQL 18 line available with 18.3 patch listed | Verified 2026-05-11 | New local/dev DB can target PostgreSQL 18, unless deployment policy mandates older LTS images. [CITED: https://www.postgresql.org/docs/release/] |
| Hibernate auto-DDL for schema creation | Flyway/Liquibase single migration mechanism | Current Spring Boot guidance | Use Flyway migrations; avoid mixing `schema.sql`/`data.sql` with Flyway. [CITED: https://docs.spring.io/spring-boot/how-to/data-initialization.html] |

**Deprecated/outdated:**
- Relying on `ddl-auto=update` as the migration plan is not acceptable for this phase because Spring Boot documents higher-level migration tools and warns to use a single schema-generation mechanism. [CITED: https://docs.spring.io/spring-boot/how-to/data-initialization.html]
- Treating Spring Boot 4 dependency compatibility as identical to Spring Boot 3 is unsafe; non-Spring-managed libraries such as springdoc/openapi must be build-verified. [CITED: https://docs.spring.io/spring-boot/system-requirements.html; ASSUMED]

## Assumptions Log

| # | Claim | Section | Risk if Wrong |
|---|-------|---------|---------------|
| A1 | Java/Spring Boot is the best greenfield implementation stack because later roadmap components include Drools/Flink/Kafka and enterprise RBAC. | Summary / Standard Stack | If user prefers TypeScript/Python or a mandated bank stack, scaffolding tasks must change. |
| A2 | Phase 1 should include minimal REST/admin APIs only if needed for validation/UAT. | Standard Stack / Architecture | Planner may overbuild UI or underdeliver stakeholder-visible CRUD if not clarified. |
| A3 | `related_scenarios` should be persisted as a constrained join table and serialized back into the 17-field JSON array. | Architecture Patterns | If stakeholders require JSON-only persistence, FK enforcement and query plans change. |
| A4 | Cross-row hierarchy rules may need service validation or triggers in addition to CHECK constraints. | Code Examples | If implemented only with CHECK constraints, invalid parent-child levels may slip through. |
| A5 | springdoc-openapi 3.0.x will be compatible enough for Boot 4 after build verification. | Standard Stack | If incompatible, OpenAPI generation tasks must be deferred or replaced. |

## Open Questions (RESOLVED)

1. **Is Java/Spring Boot accepted as the first concrete project stack?**  
   - What we know: No stack exists yet; future roadmap names Drools, Kafka, Flink, Redis, REST, GraphQL, Elasticsearch, and vector stores. [VERIFIED: `.planning/PROJECT.md`]  
   - What's unclear: User has not locked Java/Spring as the app stack. [VERIFIED: no stack docs]  
   - Resolution: Proceed with Java/Spring Boot as the Phase 1 planning stack. Execution may still document environment gaps, but plans are not blocked on further stack confirmation. [RESOLVED: plan-phase 2026-05-11]

2. **Does Phase 1 require a user-facing admin UI or just APIs/fixtures?**  
   - What we know: Phase 1 needs basic CRUD/validation for foundational records; full workbench/dashboard is deferred. [VERIFIED: D-15/D-16]  
   - What's unclear: Stakeholder demo expectations are not specified. [VERIFIED: `01-CONTEXT.md`]  
   - Resolution: Phase 1 is backend/domain contracts, fixtures, and optional API contracts only. No admin UI is required in Phase 1. [RESOLVED: plan-phase 2026-05-11]

3. **What exact ID formats should be used?**  
   - What we know: `atom_id` is immutable and scenario tags need stable IDs. [VERIFIED: D-03/D-14]  
   - What's unclear: Prefix scheme such as `BK-YYYY-NNNNNN`, source IDs, and scenario tag code naming are discretionary. [VERIFIED: `01-CONTEXT.md`]  
   - Resolution: Plans should define readable prefixes for fixtures/examples, but the hard requirement is stable uniqueness/immutability; exact enterprise ID governance can evolve later. [RESOLVED: plan-phase 2026-05-11]

## Environment Availability

| Dependency | Required By | Available | Version | Fallback |
|------------|-------------|-----------|---------|----------|
| JDK | Java/Spring scaffold, tests | ✗ | `/usr/bin/java` exists but reports no Java Runtime | Install JDK 25 or use SDKMAN/Homebrew before implementation. [VERIFIED: shell audit 2026-05-11] |
| Maven | Spring Boot build | ✗ | — | Use Maven Wrapper generated by Spring Initializr once JDK is installed; Gradle is also missing. [VERIFIED: shell audit 2026-05-11] |
| Gradle | Alternative build | ✗ | — | Prefer Maven Wrapper. [VERIFIED: shell audit 2026-05-11] |
| Docker CLI/daemon | PostgreSQL dev service, Testcontainers | Partial | Docker CLI 29.2.1 installed; daemon check failed | Use a managed/local PostgreSQL service or start Docker Desktop before integration tests. [VERIFIED: shell audit 2026-05-11] |
| PostgreSQL client/server | Local DB and schema tests | ✗ | `psql` missing | Use Docker/PostgreSQL image once Docker works; otherwise install PostgreSQL locally. [VERIFIED: shell audit 2026-05-11] |
| Node/npm | GSD tooling only | ✓ | Node v20.20.2, npm 10.8.2 | Not required for recommended Java implementation. [VERIFIED: shell audit 2026-05-11] |

**Missing dependencies with no fallback:**
- JDK is blocking for any Java implementation work. [VERIFIED: shell audit 2026-05-11]
- A working database runtime is blocking for integration tests unless the planner scopes Phase 1 to pure schema/code generation first. [VERIFIED: shell audit 2026-05-11; ASSUMED]

**Missing dependencies with fallback:**
- Maven/Gradle can be supplied through a generated wrapper after JDK installation. [ASSUMED]
- Docker daemon can be replaced by a locally installed PostgreSQL service for DB tests. [ASSUMED]

## Validation Architecture

### Test Framework

| Property | Value |
|----------|-------|
| Framework | JUnit 6 or Spring Boot managed JUnit Platform + Spring Boot Test + JSON Schema Validator + Testcontainers where Docker is available. [CITED: https://docs.spring.io/spring-boot/reference/testing/spring-boot-applications.html; CITED: https://docs.spring.io/spring-boot/reference/testing/testcontainers.html] |
| Config file | None exists — Wave 0 must create `pom.xml`/wrapper and test layout. [VERIFIED: repo file listing 2026-05-11] |
| Quick run command | `./mvnw test -Dtest='*ContractTest,*ValidationTest,*PolicyTest'` after scaffold exists. [ASSUMED] |
| Full suite command | `./mvnw verify` after scaffold exists. [ASSUMED] |

### Phase Requirements → Test Map

| Req ID | Behavior | Test Type | Automated Command | File Exists? |
|--------|----------|-----------|-------------------|-------------|
| MOD-01 | Source registry rejects missing `source_type`, `source_reference`, `legal_level`, and preserves version/effective date. | unit + repository integration | `./mvnw test -Dtest=KnowledgeSourceContractTest` | ❌ Wave 0 |
| MOD-04 | Valid 17-field atom JSON passes; missing fields, bad types, and silent blank 4W1H fail. | JSON schema + Bean Validation unit | `./mvnw test -Dtest=KnowledgeAtomCoreValidationTest` | ❌ Wave 0 |
| MOD-05 | Seven canonical rule types are seeded and exactly one canonical `rule_type` is accepted per atom. | migration seed + service unit | `./mvnw test -Dtest=KnowledgeTypeCatalogTest` | ❌ Wave 0 |
| ORG-01 | Five-level process nodes enforce allowed levels and parent-child transitions. | repository integration | `./mvnw test -Dtest=ProcessHierarchyContractTest` | ❌ Wave 0 |
| ORG-02 | Scenario tags must anchor to level-3 `SCENARIO_PROCESS` and have unique stable IDs. | repository/service integration | `./mvnw test -Dtest=ScenarioTagAnchorTest` | ❌ Wave 0 |
| NFR-03 | Atom read model includes atom ID, source document, article reference, legal level, original content, and version reference. | unit + API contract | `./mvnw test -Dtest=TraceabilityContractTest` | ❌ Wave 0 |
| NFR-04 | Legal-level write policy maps roles to allowed/approval-required/denied decisions. | unit/security method test | `./mvnw test -Dtest=LegalLevelAuthorizationPolicyTest` | ❌ Wave 0 |

### Sampling Rate

- **Per task commit:** run focused contract/validation tests for the modified bounded context. [ASSUMED]
- **Per wave merge:** run `./mvnw verify` and DB integration tests if JDK + DB runtime are available. [ASSUMED; VERIFIED: environment audit shows currently unavailable]
- **Phase gate:** all requirement-mapped tests green; if DB runtime remains unavailable, at least schema static checks and unit contract tests must pass with a documented gap. [ASSUMED]

### Wave 0 Gaps

- [ ] `pom.xml` and Maven Wrapper — Spring Boot 4.0.6 app scaffold. [VERIFIED: repo has no app code]
- [ ] `src/main/resources/schemas/knowledge-atom-core.schema.json` — machine-readable 17-field schema. [VERIFIED: MOD-04]
- [ ] `src/main/resources/db/migration/V001__knowledge_foundation_schema.sql` — source/catalog/process/scenario/atom metadata tables. [VERIFIED: MOD-01/MOD-04/MOD-05/ORG-01/ORG-02]
- [ ] `src/test/resources/fixtures/phase1/` — curated fixture subset from `/Users/yyhhl/Desktop/code/financial-ex/data`, especially `legal_atoms_evaluated_final.csv` and `business_taxonomy_catalog.json`. [VERIFIED: user-provided path; VERIFIED: seed data inspection 2026-05-11]
- [ ] `src/test/java/.../KnowledgeAtomCoreValidationTest.java` — JSON Schema + Bean Validation behavior. [ASSUMED]
- [ ] `src/test/java/.../ScenarioTagAnchorTest.java` — level-3 anchor invariant. [ASSUMED]
- [ ] `src/test/java/.../LegalLevelAuthorizationPolicyTest.java` — RBAC/legal-level matrix. [ASSUMED]
- [ ] Environment setup: install JDK 25 and start a PostgreSQL-compatible DB runtime. [VERIFIED: environment audit]

## Security Domain

### Applicable ASVS Categories

| ASVS Category | Applies | Standard Control |
|---------------|---------|-----------------|
| V2 Authentication | Yes, if any admin/API surface is exposed | Delegate to Spring Security and external IdP integration later; Phase 1 can use test users only. [CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html; ASSUMED] |
| V3 Session Management | Minimal/No for API-only contract scaffold | Avoid custom session logic; if UI is added, use Spring Security defaults and later enterprise SSO. [CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html; ASSUMED] |
| V4 Access Control | Yes | Enforce request + method authorization; legal-level policy must be tested. [CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html; CITED: https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html] |
| V5 Input Validation | Yes | JSON Schema 2020-12 + Bean Validation + PostgreSQL constraints. [CITED: https://json-schema.org/specification; CITED: https://docs.spring.io/spring-boot/reference/io/validation.html; CITED: https://www.postgresql.org/docs/current/ddl-constraints.html] |
| V6 Cryptography | Not core in Phase 1 unless secrets/credentials are introduced | Do not hand-roll crypto; use platform TLS/secret management in later deployment work. [ASSUMED] |
| V7 Error Handling & Logging | Yes for audit primitives | Log authorization denials and foundational record changes with actor/time/reason references. [VERIFIED: NFR-03/NFR-04; CITED: https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html] |

### Known Threat Patterns for Java/Spring/PostgreSQL Contract Service

| Pattern | STRIDE | Standard Mitigation |
|---------|--------|---------------------|
| Broken access control on high-`legal_level` records | Elevation of Privilege / Tampering | Deny-by-default policy, method-level authorization, legal-level matrix tests. [CITED: https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html; CITED: https://docs.spring.io/spring-security/reference/features/authorization/index.html] |
| Mass assignment / metadata mutation of immutable fields | Tampering | Separate create/update DTOs; reject updates to `atom_id` and core fields requiring versioning. [VERIFIED: D-02/D-03; ASSUMED] |
| Invalid JSON accepted as atom core | Tampering | JSON Schema + Bean Validation + DB constraints; fail closed. [CITED: https://json-schema.org/specification; CITED: https://www.postgresql.org/docs/current/datatype-json.html] |
| Scenario tag spoofing via free text | Tampering / Repudiation | Use stable scenario IDs and FK validation to level-3 process nodes. [VERIFIED: ORG-02; VERIFIED: D-13] |
| Missing audit attribution for contract changes | Repudiation | Store actor, timestamp, reason, and source/version references in metadata/audit tables. [VERIFIED: NFR-03/NFR-04; VERIFIED: D-19] |

## Sources

### Primary (HIGH confidence)
- `.planning/phases/01-knowledge-foundation-contracts/01-CONTEXT.md` — locked phase decisions, discretion, deferred scope. [VERIFIED]
- `.planning/REQUIREMENTS.md` — MOD-01, MOD-04, MOD-05, ORG-01, ORG-02, NFR-03, NFR-04. [VERIFIED]
- `.planning/ROADMAP.md` — Phase 1 goal, success criteria, plan slots. [VERIFIED]
- `.planning/STATE.md` — current project state and 7-vs-11 type concern. [VERIFIED]
- `.planning/PROJECT.md` and `AGENTS.md` — project context, constraints, source PPT, and GSD workflow directives. [VERIFIED]
- `银行知识工程实施方案V3.0.pptx` extracted via local PPTX XML read — slides 4-9, 14-22, 27-34. [VERIFIED]
- `/Users/yyhhl/Desktop/code/financial-ex/data` — external seed/sample data path supplied by user; inspected raw/processed file inventory and representative CSV/JSON artifacts. [VERIFIED]

### Official Documentation (HIGH confidence)
- Spring Boot 4.0.6 System Requirements — Java/build support and stable version list: https://docs.spring.io/spring-boot/system-requirements.html [CITED]
- Spring Boot Database Initialization — Flyway/Liquibase and schema-generation guidance: https://docs.spring.io/spring-boot/how-to/data-initialization.html [CITED]
- Spring Boot Validation — Bean Validation method validation: https://docs.spring.io/spring-boot/reference/io/validation.html [CITED]
- Spring Security Authorization — request/method authorization: https://docs.spring.io/spring-security/reference/features/authorization/index.html [CITED]
- JSON Schema Specification — latest 2020-12 meta-schema: https://json-schema.org/specification [CITED]
- networknt JSON Schema Validator — Draft 2020-12 support and Java 17+/Jackson 3 line: https://github.com/networknt/json-schema-validator [CITED]
- PostgreSQL Release Notes — PostgreSQL 18.3 listed: https://www.postgresql.org/docs/release/ [CITED]
- PostgreSQL Constraints — CHECK/UNIQUE/FK constraint behavior: https://www.postgresql.org/docs/current/ddl-constraints.html [CITED]
- PostgreSQL JSON Types — `jsonb` behavior, indexing, and preference guidance: https://www.postgresql.org/docs/current/datatype-json.html [CITED]
- OWASP Authorization Cheat Sheet — least privilege, deny-by-default, permission checks: https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html [CITED]
- Oracle Java SE Support Roadmap — Java 25 LTS: https://www.oracle.com/java/technologies/java-se-support-roadmap.html [CITED]

### Secondary (MEDIUM confidence)
- Web search results on springdoc-openapi 3.0.x, JUnit 6.0.x, Testcontainers 2.0.x, and Flyway 12.5.x current versions. [VERIFIED: web search 2026-05-11; needs build verification]

### Tertiary (LOW confidence)
- Stack-fit recommendation that Java/Spring is the best greenfield implementation choice. [ASSUMED]

## Metadata

**Confidence breakdown:**
- Domain contracts: HIGH — locked in CONTEXT.md, REQUIREMENTS.md, ROADMAP.md, PROJECT.md, and verified PPT extraction.
- Standard stack: MEDIUM — official docs verify component capabilities/current versions, but no user stack decision exists.
- Architecture patterns: HIGH for domain invariants; MEDIUM for Java/Spring-specific package/table names because those are recommended implementation choices.
- Pitfalls/security: HIGH for RBAC/traceability/validation risks from requirements and OWASP/Spring docs; MEDIUM for implementation-specific mitigations pending scaffold.

**Research date:** 2026-05-11  
**Valid until:** 2026-06-10 for library versions; domain constraints remain valid until user changes the PPT-derived contract.
