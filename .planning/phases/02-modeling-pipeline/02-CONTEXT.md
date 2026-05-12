# Phase 2: Modeling Pipeline - Context

**Gathered:** 2026-05-12
**Status:** Ready for planning

<domain>
## Phase Boundary

Phase 2 turns raw bank knowledge documents into reviewable, traceable structured atom drafts. It covers document intake, parsing, source-linked slicing, 4W1H initial extraction, strict structured extraction output, atom-draft envelope creation, and a seven-step pipeline read model/API contract.

This phase does **not** implement graph relationship assembly, scenario knowledge packages, conflict detection, final manual review/admission workflow, full approval execution, or a complete frontend management UI. Those remain later roadmap phases.

</domain>

<decisions>
## Implementation Decisions

### Document input and slicing
- **D-01:** Phase 2 initial document input supports `.docx` and `.xlsx` files.
- **D-02:** Use `/Users/yyhhl/Desktop/code/financial-ex/data/raw` as the available sample-data source for planning and fixture curation. Tests and implementation should copy/derive repo-local fixtures rather than depend on the absolute path at runtime.
- **D-03:** Initial slicing is source-position preserving: `.docx` documents slice by headings, article/clause numbering, and paragraphs; `.xlsx` files slice by workbook, sheet, and row.
- **D-04:** Leave schema/design room for future dual-layer slicing: immutable raw/atomic slices now, optional semantic merged slices later. The future semantic layer must reference raw slice IDs instead of replacing raw source locations.

### 4W1H extraction strategy
- **D-05:** 4W1H extraction is cloud LLM API first, with preference to research/try DeepSeek fast/flash-style models if officially available. Exact model IDs, endpoint names, and SDK/API details are **not locked** here and must be verified by the Phase 2 researcher/planner against official provider documentation.
- **D-06:** Secrets must never be committed or written to planning artifacts. API credentials must be injected through environment variables or local ignored config only, e.g. `DEEPSEEK_API_KEY`, `DEEPSEEK_BASE_URL`, and `DEEPSEEK_MODEL`. `.env`-style files must stay ignored.
- **D-07:** The extractor contract must support cloud LLM provider implementations and deterministic test doubles/fixtures. Tests must not require a real API key or network access.
- **D-08:** LLM output must be strict JSON. The expected shape should include 4W1H fields (`who`, `what`, `how`, `when`, `where`), confidence, reasoning/evidence summary, and error flags or equivalent structured fields.
- **D-09:** Parse failure, schema mismatch, model error, timeout, or low confidence must be persisted as extraction error evidence and must not silently populate atom-draft fields.
- **D-10:** If cloud LLM extraction fails or is low-confidence, automatically fall back to a rules/templates extractor. The fallback result must record that it came from fallback logic, keep the original model error/low-confidence reason, and mark the draft for human review.

### Atom draft and pipeline state
- **D-11:** Phase 2 produces an `AtomDraft` envelope around Phase 1 `KnowledgeAtomCore` or incomplete core-field candidates. Draft-only metadata such as `slice_id`, `extraction_run_id`, confidence, extraction status, review reason, error records, fallback source, and human-review marker must live in the draft/envelope, not in the 17-field core.
- **D-12:** The Phase 1 17-field `KnowledgeAtomCore` remains strict and stable. Phase 2 may create incomplete or review-needed candidates, but production-ready atom cores must still pass Phase 1 validation before persistence/admission.
- **D-13:** Model the full seven-step PPT pipeline now: upload/import, slicing, 4W1H extraction, structured expression, property setting, conflict check, manual review/admission.
- **D-14:** Phase 2 implements the first four steps. Property setting, conflict check, and manual review/admission should be represented as `PENDING_FUTURE_PHASE` or equivalent visible placeholders, not silently omitted.
- **D-15:** Pipeline operation visibility is backend read model / API contract first. It must expose document/slice/draft status, current artifacts, next action, confidence, and error records. A complete frontend management page is out of Phase 2 scope.

### Testing standard
- **D-16:** Continue the Phase 1 discipline of module-level input/output testing, but prioritize it for the key transformation modules: slicer, extractor, and draft builder.
- **D-17:** Required focused standalone tests: slicer fixture input → source-linked slices; extractor slice input → strict JSON 4W1H result or fallback/error record; draft builder extraction result → `AtomDraft` envelope.
- **D-18:** Document intake and pipeline read model may be covered by integration-oriented contract tests, but they still need clear fixture inputs and expected outputs.
- **D-19:** No test should require live cloud credentials. Cloud provider behavior should be covered through a provider interface, mock/fixture responses, and explicit environment-gated smoke tests only if credentials are present.

### the agent's Discretion
- Planner may choose exact Java package names, entity/table names, repository style, and API endpoint shapes as long as the contracts above remain intact.
- Planner may choose the document parsing libraries after research, but must support `.docx` and `.xlsx` in Phase 2.
- Planner may decide the first deterministic rules/templates fallback patterns for 4W1H extraction, provided errors and fallback provenance are persisted.

</decisions>

<canonical_refs>
## Canonical References

**Downstream agents MUST read these before planning or implementing.**

### Project and roadmap
- `.planning/PROJECT.md` — project vision, constraints, active requirements, and validated Phase 1 outcomes.
- `.planning/REQUIREMENTS.md` — Phase 2 requirements MOD-02, MOD-03, MOD-06 plus downstream traceability constraints.
- `.planning/ROADMAP.md` — Phase 2 goal, success criteria, dependency on Phase 1, and plan slots.
- `.planning/STATE.md` — current project progress and next phase focus.

### Prior phase contracts
- `.planning/phases/01-knowledge-foundation-contracts/01-CONTEXT.md` — locked Phase 1 contracts: 17-field atom core, source/legal-level separation, scenario anchor, traceability, module testing standard.
- `.planning/phases/01-knowledge-foundation-contracts/01-VERIFICATION.md` — Phase 1 verified must-haves and runtime caveat.
- `.planning/phases/01-knowledge-foundation-contracts/01-SECURITY.md` — Phase 1 security controls, including strict atom validation and credential/runtime caveats.

### Sample data
- `/Users/yyhhl/Desktop/code/financial-ex/data/raw` — user-approved sample source for `.docx` and `.xlsx` planning/fixture curation. Treat as external sample source only; do not make runtime tests depend on this absolute path.
- `src/test/resources/fixtures/phase1/` — existing repo-local Phase 1 fixture pattern and provenance documentation to emulate for Phase 2 fixtures.

### Provider documentation to research
- Official DeepSeek API/model documentation — required during research/planning before naming exact model IDs, endpoint URLs, request parameters, or SDK choices. Do not rely on memory for current model names.

</canonical_refs>

<code_context>
## Existing Code Insights

### Reusable Assets
- `src/main/java/com/example/knowledge/source/KnowledgeSource*` — source registry contract that Phase 2 document intake should link to or reuse.
- `src/main/java/com/example/knowledge/atom/KnowledgeAtomCore.java` — strict 17-field core target for validated atom drafts.
- `src/main/java/com/example/knowledge/atom/KnowledgeAtomCoreValidator.java` — JSON Schema + Bean Validation gate that Phase 2 draft admission should call before treating a draft as production-ready.
- `src/main/java/com/example/knowledge/atom/KnowledgeAtomVersion*` and `KnowledgeAtomReadModel` — version/read-model pattern for later admission and traceability.
- `src/test/resources/fixtures/phase1/` — proven fixture style: copy small sanitized samples into repo-local test resources and document provenance.

### Established Patterns
- Contract-first Java records/services with in-memory repositories for focused tests.
- Flyway migrations own schema; `ddl-auto: validate` remains the runtime posture.
- Runtime-gated verification: no false pass when Java/API/Docker credentials are unavailable.
- Security posture: credentials and external runtimes are caveats or environment variables, never committed artifacts.

### Integration Points
- Document intake should create or reference `KnowledgeSource` records.
- Slices must preserve source document, source location, and source reference so Phase 1 traceability remains valid.
- Draft builder should map extraction outputs into `AtomDraft` and eventually into `KnowledgeAtomCore` only through the existing validator.
- Pipeline read model/API should expose status and next action for later UI/workbench phases without implementing full frontend in Phase 2.

</code_context>

<specifics>
## Specific Ideas

- User explicitly chose `.docx + .xlsx` inputs and `/Users/yyhhl/Desktop/code/financial-ex/data/raw` as the sample source.
- User explicitly wants cloud LLM API extraction first and suggested trying DeepSeek fast/flash-style models, but credentials must remain environment-only and exact current model IDs require official-doc research.
- User wants rule/template fallback when model extraction fails, while preserving model error records for human audit.
- User selected key-module standalone tests rather than every module being equally standalone: slicer, extractor, and draft builder are mandatory focused input/output tests.

</specifics>

<deferred>
## Deferred Ideas

- Full frontend pipeline management page — deferred beyond Phase 2 unless later UI phase explicitly pulls it in.
- PDF input support — deferred; Phase 2 initial input scope is `.docx + .xlsx`.
- Semantic merged slice layer — design space preserved, but initial implementation should focus on raw/source-position preserving slices.
- Final property setting, conflict detection, and manual review/admission execution — represented as seven-step placeholders in Phase 2; implemented in later phases.

</deferred>

---

*Phase: 02-modeling-pipeline*
*Context gathered: 2026-05-12*
