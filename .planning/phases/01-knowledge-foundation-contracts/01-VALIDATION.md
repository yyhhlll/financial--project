---
phase: 01
slug: knowledge-foundation-contracts
status: draft
nyquist_compliant: true
wave_0_complete: false
created: 2026-05-11
---

# Phase 01 — Validation Strategy

> Per-phase validation contract for feedback sampling during execution.

---

## Test Infrastructure

| Property | Value |
|----------|-------|
| **Framework** | JUnit / Spring Boot Test + JSON Schema Validator + optional Testcontainers |
| **Config file** | `pom.xml` and Maven Wrapper created in Wave 0 |
| **Quick run command** | `./mvnw test -Dtest='*ContractTest,*ValidationTest,*PolicyTest'` |
| **Full suite command** | `./mvnw verify` |
| **Estimated runtime** | ~60-180 seconds after scaffold exists |

---

## Sampling Rate

- **After every task commit:** Run focused tests for the modified bounded context.
- **After every plan wave:** Run `./mvnw verify`.
- **Before `/gsd-verify-work`:** Full suite must be green, or missing environment gaps documented.
- **Max feedback latency:** 3 minutes for quick suite; 10 minutes for full suite.

---

## Per-Task Verification Map

| Task ID | Plan | Wave | Requirement | Threat Ref | Secure Behavior | Test Type | Automated Command | File Exists | Status |
|---------|------|------|-------------|------------|-----------------|-----------|-------------------|-------------|--------|
| 01-00-01 | 00 | 0 | ALL | T-01-00 | Build/test scaffold exists before contract work | scaffold smoke | `./mvnw test` | ❌ W0 | ⬜ pending |
| 01-01-01 | 01 | 1 | MOD-01 | T-01-01 | Source registry rejects missing authority/source fields | unit + repository | `./mvnw test -Dtest=KnowledgeSourceContractTest` | ❌ W0 | ⬜ pending |
| 01-01-02 | 01 | 1 | MOD-04 | T-01-02 | Invalid atom JSON fails closed | JSON schema + Bean Validation | `./mvnw test -Dtest=KnowledgeAtomCoreValidationTest` | ❌ W0 | ⬜ pending |
| 01-02-01 | 02 | 1 | MOD-05 | T-01-03 | Exactly one canonical rule type accepted per atom | migration + service unit | `./mvnw test -Dtest=KnowledgeTypeCatalogTest` | ❌ W0 | ⬜ pending |
| 01-02-02 | 02 | 1 | ORG-01 | T-01-04 | Process hierarchy enforces allowed levels/transitions | repository integration | `./mvnw test -Dtest=ProcessHierarchyContractTest` | ❌ W0 | ⬜ pending |
| 01-02-03 | 02 | 1 | ORG-02 | T-01-05 | Scenario tags anchor only to level-3 scenario process | repository/service integration | `./mvnw test -Dtest=ScenarioTagAnchorTest` | ❌ W0 | ⬜ pending |
| 01-03-01 | 03 | 2 | NFR-03 | T-01-06 | Read models include traceability fields | unit + API contract | `./mvnw test -Dtest=TraceabilityContractTest` | ❌ W0 | ⬜ pending |
| 01-03-02 | 03 | 2 | NFR-04 | T-01-07 | Legal-level writes are denied/approval-required by role | unit/security | `./mvnw test -Dtest=LegalLevelAuthorizationPolicyTest` | ❌ W0 | ⬜ pending |

*Status: ⬜ pending · ✅ green · ❌ red · ⚠️ flaky*

---

## Wave 0 Requirements

- [ ] `pom.xml` and `mvnw` — Spring Boot application/test scaffold.
- [ ] `src/main/resources/schemas/knowledge-atom-core.schema.json` — published 17-field schema.
- [ ] `src/test/resources/fixtures/phase1/` — curated fixture subset from `/Users/yyhhl/Desktop/code/financial-ex/data`.
- [ ] `src/test/java/.../KnowledgeAtomCoreValidationTest.java` — schema/Bean Validation stubs.
- [ ] `src/test/java/.../KnowledgeSourceContractTest.java` — source registry validation stubs.
- [ ] `src/test/java/.../ScenarioTagAnchorTest.java` — level-3 anchor invariant stubs.
- [ ] `src/test/java/.../LegalLevelAuthorizationPolicyTest.java` — RBAC/legal-level matrix stubs.

---

## Manual-Only Verifications

| Behavior | Requirement | Why Manual | Test Instructions |
|----------|-------------|------------|-------------------|
| Curated fixture selection from external data path | MOD-01/MOD-04/ORG-02 | Requires judgment about which records are safe/minimal to copy | Inspect selected fixture files and confirm they are small, non-sensitive, and representative before committing. |
| Stack/environment installation | ALL | Local JDK/Maven/Postgres/Docker availability may vary | Document installed versions or gap before execution verification. |

---

## Validation Sign-Off

- [x] All tasks have planned automated verification or Wave 0 dependencies
- [x] Sampling continuity: no 3 consecutive tasks without automated verify
- [x] Wave 0 covers all missing test references
- [x] No watch-mode flags
- [x] Feedback latency target set
- [x] `nyquist_compliant: true` set in frontmatter

**Approval:** approved 2026-05-11
