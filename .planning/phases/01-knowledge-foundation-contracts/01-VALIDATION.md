---
phase: 01
slug: knowledge-foundation-contracts
status: draft
nyquist_compliant: true
wave_0_complete: false
created: 2026-05-11
updated: 2026-05-11-after-plan-split
---

# Phase 01 — Validation Strategy

> Per-phase validation contract for feedback sampling during execution.

---

## Test Infrastructure

| Property | Value |
|----------|-------|
| **Framework** | JUnit / Spring Boot Test + JSON Schema Validator + optional Testcontainers |
| **Config file** | `pom.xml` and Maven Wrapper created in Plan 01-01 |
| **Quick run command** | `./mvnw test -Dtest='*ContractTest,*ValidationTest,*PolicyTest'` when Java is available; otherwise static file/grep checks plus documented runtime gap |
| **Full suite command** | `./mvnw verify` when Java is available |
| **Estimated runtime** | ~60-180 seconds after scaffold exists |

---

## Sampling Rate

- **After every task commit:** Run focused tests for the modified bounded context.
- **After every plan wave:** Run `./mvnw verify` when Java/Maven are available; if unavailable, run static checks and record the current runtime gap.
- **Before `/gsd-verify-work`:** Full suite must be green, or missing environment gaps documented with fresh command output.
- **Max feedback latency:** 3 minutes for quick suite; 10 minutes for full suite.

## Standalone Module Test Standard

User execution constraint: each Phase 1 module is a standalone mini-project standard with its own input/output contract. Integrated phase tests are not sufficient.

Required module-level checks:

| Module | Standalone input | Standalone output/behavior | Required focused tests |
|--------|------------------|----------------------------|------------------------|
| Source registry | Source fixture JSON/record | Validated source identity, provenance, authority, version/effective metadata | `KnowledgeSourceContractTest` |
| Atom core | 17-field JSON/CSV-derived record | Accepted canonical atom or explicit validation errors/review reason | `KnowledgeAtomCoreValidationTest` |
| Type catalog | Canonical type + alias/subtype request | Seven seeded canonical types; aliases resolve without mutating core type | `KnowledgeTypeCatalogTest` |
| Process hierarchy | Value-chain/domain/scenario/stage/step records | Valid level transitions and reusable hierarchy node decisions | `ProcessHierarchyContractTest` |
| Scenario tags | Scenario-tag request with process node reference | Accepted only for level-3 scenario process anchors | `ScenarioTagAnchorTest` |
| Traceability/governance | Atom/source/version/role/action inputs | Read-model trace fields, legal-level write decision, audit attribution | `TraceabilityContractTest`, `LegalLevelAuthorizationPolicyTest`, `AuditAttributionContractTest` |

Executors must not claim a plan complete unless the relevant focused test exists and either passes when Java is available or has a fresh runtime-gated environment gap recorded.

---

## Runtime-Gated Test Rule

Test fallbacks must not pass on stale gap text. Use this pattern for Maven tests:

```bash
(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=SomeTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }
```

If Java is currently available, a failing test is a real failure. Gap fallback is allowed only when the current `java -version` command proves Java is unavailable.

---

## Per-Task Verification Map

| Task ID | Plan | Wave | Requirement | Threat Ref | Secure Behavior | Test Type | Automated Command | File Exists | Status |
|---------|------|------|-------------|------------|-----------------|-----------|-------------------|-------------|--------|
| 01-00-01 | 00 | 0 | MOD-01/MOD-04/ORG-02/NFR-03 | T-01-00-01/02/03 | External sample data becomes repo-local inert fixtures only | fixture/provenance | `test -f src/test/resources/fixtures/phase1/README.md && grep -q "financial-ex/data" src/test/resources/fixtures/phase1/README.md` | ❌ W0 | ⬜ pending |
| 01-01-01 | 01 | 0 | ALL | T-01-01-02 | Build/test scaffold and environment evidence exist before claims | scaffold smoke | `test -f pom.xml && grep -q "4.0.6" pom.xml && test -f docs/phase1-environment.md` | ❌ W0 | ⬜ pending |
| 01-01-02 | 01 | 0 | MOD-05/ORG-01/NFR-04 | T-01-01-03/04 | Shared enum constants constrain legal levels, rule types, process levels, and roles | static compile/grep | `grep -R "PROHIBITION\|SCENARIO_PROCESS\|COMPLIANCE_REVIEWER" -n src/main/java/com/example/knowledge` | ❌ W0 | ⬜ pending |
| 01-02-01 | 02 | 1 | MOD-01/NFR-03 | T-01-02-03 | Source registry rejects missing authority/source fields | unit + repository | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=KnowledgeSourceContractTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |
| 01-02-02 | 02 | 1 | MOD-04/NFR-03 | T-01-02-01/02 | Invalid atom JSON and silent blank 4W1H fail closed | JSON schema + Bean Validation | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=KnowledgeAtomCoreValidationTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |
| 01-03-01 | 03 | 1 | MOD-05 | T-01-03-01 | Seven canonical rule types are seeded and extensible by alias/subtype | migration + service unit | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=KnowledgeTypeCatalogTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |
| 01-03-02 | 03 | 1 | ORG-01 | T-01-03-02 | Process hierarchy enforces allowed levels/transitions | repository integration | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=ProcessHierarchyContractTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |
| 01-03-03 | 03 | 1 | ORG-02 | T-01-03-03 | Scenario tags anchor only to level-3 scenario process | repository/service integration | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=ScenarioTagAnchorTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |
| 01-04-01 | 04 | 2 | NFR-03 | T-01-04-01/03 | Atom read model exposes source, article, legal level, original content, version | unit + API contract | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=TraceabilityContractTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |
| 01-04-02 | 04 | 2 | NFR-04 | T-01-04-02 | Legal-level writes are denied or approval-required by role | unit/security | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=LegalLevelAuthorizationPolicyTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |
| 01-04-03 | 04 | 2 | NFR-03/NFR-04 | T-01-04-01/03 | Audit events capture actor, action, target, timestamp, reason | unit/repository | `(java -version >/dev/null 2>&1 && ./mvnw test -Dtest=AuditAttributionContractTest) || { java -version >/dev/null 2>&1 && exit 1 || grep -q "JDK.*gap\|Java.*gap\|No Java Runtime" docs/phase1-environment.md; }` | ❌ W0 | ⬜ pending |

*Status: ⬜ pending · ✅ green · ❌ red · ⚠️ flaky*

---

## Wave 0 Requirements

- [ ] `src/test/resources/fixtures/phase1/` — curated fixture subset or explicit repo-local gap manifest from `/Users/yyhhl/Desktop/code/financial-ex/data`.
- [ ] `pom.xml` and `mvnw` — Spring Boot application/test scaffold.
- [ ] `docs/phase1-environment.md` — fresh command output for Java, Maven Wrapper, Docker, and PostgreSQL.
- [ ] Shared enum contract files for `LegalLevel`, `RuleTypeCode`, `ProcessLevel`, `RoleCode`.
- [ ] Test stubs referenced by the per-task map are created before dependent implementation tasks claim completion.

---

## Manual-Only Verifications

| Behavior | Requirement | Why Manual | Test Instructions |
|----------|-------------|------------|-------------------|
| Curated fixture selection from external data path | MOD-01/MOD-04/ORG-02 | Requires judgment about which records are safe/minimal to copy | Inspect selected fixture files and confirm they are small, non-sensitive, and representative before committing. |
| Stack/environment installation | ALL | Local JDK/Maven/Postgres/Docker availability may vary | Document installed versions or fresh command-output gap before execution verification. |

---

## Validation Sign-Off

- [x] All actual plan tasks have automated verification or Wave 0 dependencies
- [x] Sampling continuity: no 3 consecutive tasks without automated verify
- [x] Wave 0 covers all missing test references
- [x] Runtime-gated test fallback rule prevents stale environment-gap false positives
- [x] No watch-mode flags
- [x] Feedback latency target set
- [x] `nyquist_compliant: true` set in frontmatter

**Approval:** approved 2026-05-11
