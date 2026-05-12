---
phase: 02
slug: modeling-pipeline
status: approved
nyquist_compliant: true
wave_0_complete: false
created: 2026-05-12
---

# Phase 02 — Validation Strategy

> Per-phase validation contract for feedback sampling during execution.

---

## Test Infrastructure

| Property | Value |
|----------|-------|
| **Framework** | JUnit 5 via `spring-boot-starter-test`; module tests should instantiate domain services/in-memory adapters directly where possible. |
| **Config file** | `pom.xml`; no separate Surefire/JUnit config currently present. |
| **Quick run command** | `./mvnw -Dtest='*Slicer*Test,*Extractor*Test,*Draft*Test,*Pipeline*Test' test` |
| **Full suite command** | `./mvnw verify` |
| **Estimated runtime** | Unknown until local JDK/Maven gap is resolved; target module quick suite < 60s. |
| **Current runtime caveat** | Local `java -version` cannot locate a Java Runtime; system `mvn` is missing; `./mvnw` wrapper JAR is not vendored. Executors must record exact gaps and use static checks if runtime remains unavailable. |

---

## Sampling Rate

- **After every task commit:** Run `./mvnw -Dtest='*Slicer*Test,*Extractor*Test,*Draft*Test,*Pipeline*Test' test` when Java/Maven are available; otherwise run the plan's static grep/file checks and append the Java/Maven gap to `docs/phase2-environment.md`.
- **After every plan wave:** Run `./mvnw verify` when Java/Maven are available; otherwise run all static migration/schema/fixture checks listed by completed plans.
- **Before `/gsd-verify-work`:** Full suite must be green in a Java/Maven-capable environment, or verification must explicitly state the local runtime blocker and list all static checks that passed.
- **Max feedback latency:** 60 seconds for focused module tests after runtime is available.

---

## Per-Task Verification Map

| Task ID | Plan | Wave | Requirement | Threat Ref | Secure Behavior | Test Type | Automated Command | File Exists | Status |
|---------|------|------|-------------|------------|-----------------|-----------|-------------------|-------------|--------|
| 02-00-01 | 00 | 0 | MOD-02/MOD-03/MOD-06 | T-02-00-01 / T-02-00-02 | Repo-local fixtures only; no absolute `/Users/yyhhl/Desktop/code/financial-ex/data/raw` runtime dependency; `.env*` ignored. | static/fixture | `test -f src/test/resources/fixtures/phase2/README.md && grep -q "repo-local" src/test/resources/fixtures/phase2/README.md && grep -q ".env" .gitignore` | ❌ W0 | ⬜ pending |
| 02-01-01 | 01 | 1 | MOD-02 | T-02-01-01 / T-02-01-02 | DOCX/XLSX parser rejects unsupported/unsafe input and persists explicit intake errors. | unit/contract | `./mvnw -Dtest='DocumentIntake*Test,*DocumentParser*Test' test` | ❌ W0 | ⬜ pending |
| 02-02-01 | 02 | 1 | MOD-02 | T-02-02-01 | DOCX slicing preserves heading/article/paragraph source coordinates. | standalone unit | `./mvnw -Dtest=DocxDocumentSlicerTest test` | ❌ W0 | ⬜ pending |
| 02-02-02 | 02 | 1 | MOD-02 | T-02-02-02 | XLSX slicing preserves workbook/sheet/row/cell coordinates. | standalone unit | `./mvnw -Dtest=XlsxDocumentSlicerTest test` | ❌ W0 | ⬜ pending |
| 02-03-01 | 03 | 2 | MOD-03 | T-02-03-01 / T-02-03-02 | Provider uses env-only credentials, strict JSON mode, schema validation, and sanitized error records. | standalone unit | `./mvnw -Dtest='DeepSeekExtractionProviderTest,FiveWOneHExtractorFallbackTest' test` | ❌ W0 | ⬜ pending |
| 02-03-02 | 03 | 2 | MOD-03 | T-02-03-03 | Low confidence/invalid model output triggers rules fallback and human-review marker. | standalone unit | `./mvnw -Dtest=FiveWOneHExtractorFallbackTest test` | ❌ W0 | ⬜ pending |
| 02-04-01 | 04 | 3 | MOD-03/MOD-06 | T-02-04-01 / T-02-04-02 | AtomDraft keeps draft metadata outside the Phase 1 17-field core and never admits invalid cores. | standalone unit | `./mvnw -Dtest=AtomDraftBuilderTest test` | ❌ W0 | ⬜ pending |
| 02-05-01 | 05 | 3 | MOD-06 | T-02-05-01 | Seven-step read model exposes first-four artifacts and later-three `PENDING_FUTURE_PHASE` placeholders plus errors/confidence/next action. | integration contract | `./mvnw -Dtest=PipelineReadModelContractTest test` | ❌ W0 | ⬜ pending |

*Status: ⬜ pending · ✅ green · ❌ red · ⚠️ flaky*

---

## Wave 0 Requirements

- [ ] `src/test/resources/fixtures/phase2/README.md` — fixture provenance, sanitization notes, and repo-local-only rule.
- [ ] `src/test/resources/fixtures/phase2/docx/` — minimal sanitized `.docx` fixture or generated fixture source plus expected slice JSON.
- [ ] `src/test/resources/fixtures/phase2/xlsx/` — minimal sanitized `.xlsx` fixture or generated fixture source plus expected slice JSON.
- [ ] `src/test/resources/fixtures/phase2/extraction/` — DeepSeek success/error fixture responses and expected strict 4W1H JSON/fallback outputs; no live credentials.
- [ ] `.gitignore` — ignores `.env*`, `*.env`, and local secret overrides before smoke-test instructions mention environment files.
- [ ] `docs/phase2-environment.md` — records Java/Maven/Docker and external fixture-source availability with exact command outputs.
- [ ] `pom.xml` — adds `org.apache.poi:poi-ooxml` before slicer implementation tests are expected to compile.
- [ ] `src/main/resources/schemas/five-w-one-h-extraction.schema.json` or equivalent — schema exists before model responses are mapped into drafts.

---

## Manual-Only Verifications

| Behavior | Requirement | Why Manual | Test Instructions |
|----------|-------------|------------|-------------------|
| Cloud DeepSeek smoke extraction | MOD-03 | Live provider calls require credentials and network and must not run in normal CI. | Run only with `DEEPSEEK_API_KEY` and `RUN_CLOUD_LLM_SMOKE=true`; assert sanitized one-slice response validates JSON schema and logs only provider/model/finish reason/token metadata. |
| Review of copied/derived raw-data fixtures | MOD-02 | Sanitization/provenance cannot be fully proven by unit tests. | Inspect `src/test/resources/fixtures/phase2/README.md` and fixture files; confirm no plaintext API keys and no excessive raw customer/private content. |

---

## Validation Sign-Off

- [x] All tasks have `<automated>` verify or Wave 0 dependencies.
- [x] Sampling continuity: no 3 consecutive tasks without automated verify.
- [x] Wave 0 covers all MISSING references.
- [x] No watch-mode flags.
- [x] Feedback latency target < 60s after Java/Maven runtime is available.
- [x] `nyquist_compliant: true` set in frontmatter.

**Approval:** approved 2026-05-12
