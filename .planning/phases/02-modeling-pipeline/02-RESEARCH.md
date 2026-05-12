# Phase 02: modeling-pipeline - Research

**Researched:** 2026-05-12  
**Domain:** Java/Spring Boot document modeling pipeline for `.docx`/`.xlsx` intake, source-linked slicing, 4W1H extraction, AtomDraft construction, and seven-step pipeline read model.  
**Confidence:** HIGH for phase boundary, existing contracts, POI/DeepSeek/Spring API facts; MEDIUM for exact table/package naming because those remain planner discretion.

<user_constraints>
## User Constraints (from CONTEXT.md)

### Locked Decisions

- **D-01:** Phase 2 initial document input supports `.docx` and `.xlsx` files.
- **D-02:** Use `/Users/yyhhl/Desktop/code/financial-ex/data/raw` as the available sample-data source for planning and fixture curation. Tests and implementation should copy/derive repo-local fixtures rather than depend on the absolute path at runtime.
- **D-03:** Initial slicing is source-position preserving: `.docx` documents slice by headings, article/clause numbering, and paragraphs; `.xlsx` files slice by workbook, sheet, and row.
- **D-04:** Leave schema/design room for future dual-layer slicing: immutable raw/atomic slices now, optional semantic merged slices later. The future semantic layer must reference raw slice IDs instead of replacing raw source locations.
- **D-05:** 4W1H extraction is cloud LLM API first, with preference to research/try DeepSeek fast/flash-style models if officially available. Exact model IDs, endpoint names, and SDK/API details are **not locked** here and must be verified by the Phase 2 researcher/planner against official provider documentation.
- **D-06:** Secrets must never be committed or written to planning artifacts. API credentials must be injected through environment variables or local ignored config only, e.g. `DEEPSEEK_API_KEY`, `DEEPSEEK_BASE_URL`, and `DEEPSEEK_MODEL`. `.env`-style files must stay ignored.
- **D-07:** The extractor contract must support cloud LLM provider implementations and deterministic test doubles/fixtures. Tests must not require a real API key or network access.
- **D-08:** LLM output must be strict JSON. The expected shape should include 4W1H fields (`who`, `what`, `how`, `when`, `where`), confidence, reasoning/evidence summary, and error flags or equivalent structured fields.
- **D-09:** Parse failure, schema mismatch, model error, timeout, or low confidence must be persisted as extraction error evidence and must not silently populate atom-draft fields.
- **D-10:** If cloud LLM extraction fails or is low-confidence, automatically fall back to a rules/templates extractor. The fallback result must record that it came from fallback logic, keep the original model error/low-confidence reason, and mark the draft for human review.
- **D-11:** Phase 2 produces an `AtomDraft` envelope around Phase 1 `KnowledgeAtomCore` or incomplete core-field candidates. Draft-only metadata such as `slice_id`, `extraction_run_id`, confidence, extraction status, review reason, error records, fallback source, and human-review marker must live in the draft/envelope, not in the 17-field core.
- **D-12:** The Phase 1 17-field `KnowledgeAtomCore` remains strict and stable. Phase 2 may create incomplete or review-needed candidates, but production-ready atom cores must still pass Phase 1 validation before persistence/admission.
- **D-13:** Model the full seven-step PPT pipeline now: upload/import, slicing, 4W1H extraction, structured expression, property setting, conflict check, manual review/admission.
- **D-14:** Phase 2 implements the first four steps. Property setting, conflict check, and manual review/admission should be represented as `PENDING_FUTURE_PHASE` or equivalent visible placeholders, not silently omitted.
- **D-15:** Pipeline operation visibility is backend read model / API contract first. It must expose document/slice/draft status, current artifacts, next action, confidence, and error records. A complete frontend management page is out of Phase 2 scope.
- **D-16:** Continue the Phase 1 discipline of module-level input/output testing, but prioritize it for the key transformation modules: slicer, extractor, and draft builder.
- **D-17:** Required focused standalone tests: slicer fixture input → source-linked slices; extractor slice input → strict JSON 4W1H result or fallback/error record; draft builder extraction result → `AtomDraft` envelope.
- **D-18:** Document intake and pipeline read model may be covered by integration-oriented contract tests, but they still need clear fixture inputs and expected outputs.
- **D-19:** No test should require live cloud credentials. Cloud provider behavior should be covered through a provider interface, mock/fixture responses, and explicit environment-gated smoke tests only if credentials are present.

### Claude's Discretion

- Planner may choose exact Java package names, entity/table names, repository style, and API endpoint shapes as long as the contracts above remain intact.
- Planner may choose the document parsing libraries after research, but must support `.docx` and `.xlsx` in Phase 2.
- Planner may decide the first deterministic rules/templates fallback patterns for 4W1H extraction, provided errors and fallback provenance are persisted.

### Deferred Ideas (OUT OF SCOPE)

- Full frontend pipeline management page — deferred beyond Phase 2 unless later UI phase explicitly pulls it in.
- PDF input support — deferred; Phase 2 initial input scope is `.docx + .xlsx`.
- Semantic merged slice layer — design space preserved, but initial implementation should focus on raw/source-position preserving slices.
- Final property setting, conflict detection, and manual review/admission execution — represented as seven-step placeholders in Phase 2; implemented in later phases.
</user_constraints>

<phase_requirements>
## Phase Requirements

| ID | Description | Research Support |
|----|-------------|------------------|
| MOD-02 | System can slice original documents by chapter/article/logical unit while preserving traceability to original position. | Use direct Apache POI usermodel parsing for `.docx`/`.xlsx`, persist immutable raw slice IDs, source references, paragraph/row coordinates, and future semantic-merge references. [VERIFIED: `.planning/REQUIREMENTS.md`; CITED: https://poi.apache.org/text-extraction.html] |
| MOD-03 | System can extract Who/What/How/When/Where 4W1H elements from document slices. | Use a provider abstraction over DeepSeek OpenAI-compatible chat completions, strict JSON mode, schema validation, and rules/templates fallback with error provenance. [VERIFIED: `.planning/REQUIREMENTS.md`; CITED: https://api-docs.deepseek.com/guides/json_mode/] |
| MOD-06 | User can view seven-step pipeline status for upload/import, slicing, extraction, structured expression, property setting, conflict check, and manual review/admission. | Model all seven steps now; implement first four as executable status transitions and expose later three as `PENDING_FUTURE_PHASE` in a backend read model/API contract. [VERIFIED: `.planning/REQUIREMENTS.md`; VERIFIED: `.planning/phases/02-modeling-pipeline/02-CONTEXT.md`] |
</phase_requirements>

## Key Findings

- Phase 2 should be planned as four executable backend modules plus one read-model/API contract: `intake`, `slicing`, `extraction`, `draft`, and `pipeline` packages. [VERIFIED: existing repo package structure under `src/main/java/com/example/knowledge`; VERIFIED: `.planning/phases/02-modeling-pipeline/02-CONTEXT.md`]
- Use Apache POI direct APIs, not only plain text extractors, because Phase 2 needs source-position-preserving slices rather than one flattened text blob. [CITED: POI text extraction says extractors return text and targeted methods, while XWPF/XSSF usermodel APIs expose paragraphs/rows; https://poi.apache.org/text-extraction.html, https://poi.apache.org/apidocs/dev/org/apache/poi/xssf/usermodel/XSSFSheet.html]
- `org.apache.poi:poi-ooxml` is the minimal new parsing dependency for `.docx` and `.xlsx`; Maven Central currently reports version `5.5.1` published 2025-11-26. [VERIFIED: Maven Central query via `curl` on 2026-05-12; CITED: https://poi.apache.org/components/index.html]
- DeepSeek is a valid first cloud provider for this phase: its current quick-start lists OpenAI-compatible base URL `https://api.deepseek.com` and models `deepseek-v4-flash` and `deepseek-v4-pro`; older `deepseek-chat` and `deepseek-reasoner` names are documented as deprecated on 2026-07-24. [CITED: https://api-docs.deepseek.com/]
- DeepSeek JSON Output requires `response_format: {"type":"json_object"}` plus an explicit prompt instruction/example containing the word “json”; planner must also handle empty content and truncation. [CITED: https://api-docs.deepseek.com/guides/json_mode/; CITED: https://api-docs.deepseek.com/api/create-chat-completion]
- Existing Phase 1 contracts are reusable and must not be polluted: `KnowledgeAtomCore` is the strict 17-field core, `KnowledgeAtomCoreValidator` is the admission gate, `UnknownableText` models known/unknown 4W1H text, and `KnowledgeAtomReadModel` shows the envelope/read-model pattern. [VERIFIED: `src/main/java/com/example/knowledge/atom/*.java`; VERIFIED: `.planning/phases/01-knowledge-foundation-contracts/01-VERIFICATION.md`]
- The current `.gitignore` only ignores `.omx/`; before any local env-file workflow, planner should add `.env*`/local secret patterns without creating or committing secrets. [VERIFIED: `.gitignore`; VERIFIED: `.planning/phases/02-modeling-pipeline/02-CONTEXT.md`]
- Runtime verification is currently blocked by local Java/Maven gaps: `java -version` reports no Java Runtime, system `mvn` is missing, and `./mvnw` reports wrapper JAR not vendored; Docker is available. [VERIFIED: local environment probe on 2026-05-12]

## Recommended Stack/Dependencies

### Core dependencies

| Dependency | Version | Purpose | Planning recommendation |
|------------|---------|---------|-------------------------|
| Spring Boot parent | `4.0.6` | Existing application/runtime baseline. | Keep; do not change Boot line during Phase 2 unless a required dependency is incompatible. [VERIFIED: `pom.xml`; CITED: https://docs.spring.io/spring-boot/reference/io/rest-client.html] |
| Java | `25` target | Existing compiler release target. | Keep target but add environment caveat/installation step because local Java runtime is not usable. [VERIFIED: `pom.xml`; VERIFIED: local `java -version`] |
| `org.apache.poi:poi-ooxml` | `5.5.1` | `.docx`/`.xlsx` OOXML parsing with XWPF/XSSF APIs. | Add as the main new parsing dependency. [VERIFIED: Maven Central query via `curl`; CITED: https://poi.apache.org/components/index.html] |
| Jackson / Spring JSON | Managed by Boot | Strict JSON request/response serialization. | Use existing Boot-managed Jackson; no new JSON library required for provider wire DTOs. [VERIFIED: `spring-boot-starter-webmvc` in `pom.xml`] |
| `com.networknt:json-schema-validator` | `1.5.6` | Existing JSON Schema validation. | Reuse for extractor output schema and AtomDraft envelope validation; do not hand-roll schema checks. [VERIFIED: `pom.xml`; VERIFIED: Maven Central query via `curl`] |
| Spring `RestClient` | Spring Framework 7 via Boot | Synchronous outbound HTTP for DeepSeek/OpenAI-compatible API. | Use `RestClient` over adding a reactive client because this app is currently Spring MVC/imperative. [CITED: https://docs.spring.io/spring-boot/reference/io/rest-client.html; CITED: https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/client/RestClient.html] |
| Spring Framework `RetryTemplate` | Spring Framework 7 | Bounded retry wrapper for transient provider errors. | Prefer framework retry for small bounded retry policies; avoid adding Resilience4j unless circuit-breaker/metrics configuration becomes a Phase 2 requirement. [CITED: https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/core/retry/RetryTemplate.html] |

### Optional / do-not-default dependencies

| Dependency | Current version found | Use only if | Reason |
|------------|----------------------|-------------|--------|
| Apache Tika (`tika-core`, `tika-parsers-standard-package`) | `3.3.0`, published 2026-03-18. [VERIFIED: Maven Central query via `curl`] | A later phase wants broad file-type detection or turnkey metadata extraction. | POI itself recommends Tika for turnkey extraction, but Phase 2 needs paragraph/row coordinates, so direct POI usermodel should be the default. [CITED: https://poi.apache.org/text-extraction.html] |
| `poi-ooxml-full` | not queried in detail. [ASSUMED] | POI throws missing schema classes for unusual OOXML features. | POI FAQ says `poi-ooxml-lite` can miss uncommon schemas and `poi-ooxml-full` is the fallback. [CITED: https://poi.apache.org/help/faq.html] |
| Resilience4j Spring Boot 4 | `2.4.0` shown by Maven Central page. [CITED: https://central.sonatype.com/artifact/io.github.resilience4j/resilience4j-spring-boot4] | The planner adds circuit breakers, rate-limiter metrics, or shared resilience config. | Phase 2 can satisfy retry/timeout/fallback with `RestClient` + `RetryTemplate`; adding Resilience4j is likely overkill now. [ASSUMED] |

### Dependency plan snippet

```xml
<!-- [VERIFIED: Maven Central latest on 2026-05-12] -->
<properties>
  <poi.version>5.5.1</poi.version>
</properties>

<dependency>
  <groupId>org.apache.poi</groupId>
  <artifactId>poi-ooxml</artifactId>
  <version>${poi.version}</version>
</dependency>
```

## Provider/API Notes

### Provider abstraction

Plan a small `FiveWOneHExtractor` port with two implementations: `CloudLlmFiveWOneHExtractor` and `RulesTemplateFiveWOneHExtractor`. [VERIFIED: D-07/D-10 in `02-CONTEXT.md`]

Recommended domain-facing contract:

```java
// [VERIFIED: follows Phase 1 Java record/service style in src/main/java]
public interface FiveWOneHExtractor {
    ExtractionResult extract(ExtractionRequest request);
}

public record ExtractionRequest(
        String extractionRunId,
        String sliceId,
        String sourceDocumentId,
        String sourceDocumentName,
        SourceLocation sourceLocation,
        String sliceText,
        String promptVersion,
        String schemaVersion
) {}
```

Recommended output contract:

```json
{
  "who": {"value": "银行业金融机构", "evidence": "原文短摘", "confidence": 0.90},
  "what": {"value": "个人开立I类户数量", "evidence": "原文短摘", "confidence": 0.90},
  "how": {"value": "同一家银行只能开立一个I类户", "evidence": "原文短摘", "confidence": 0.88},
  "when": {"value": "自2016年12月1日起", "evidence": "原文短摘", "confidence": 0.95},
  "where": {"value": "同一法人银行内", "evidence": "原文短摘", "confidence": 0.80},
  "overall_confidence": 0.88,
  "reasoning_summary": "evidence-only summary, no hidden chain-of-thought",
  "error_flags": []
}
```

This output should be validated against a Phase 2 JSON Schema before any mapping into `AtomDraft`; invalid or low-confidence output becomes an error record plus fallback attempt, not a partially populated successful draft. [VERIFIED: D-08/D-10 in `02-CONTEXT.md`; VERIFIED: Phase 1 `KnowledgeAtomCoreValidator` pattern]

### DeepSeek wire contract

- Base URL: default `https://api.deepseek.com`; allow `DEEPSEEK_BASE_URL` override for tests/local provider compatibility, but validate/safelist scheme/host to avoid SSRF from arbitrary URL configuration. [CITED: https://api-docs.deepseek.com/; VERIFIED: D-06 in `02-CONTEXT.md`; ASSUMED: safelist implementation detail]
- Endpoint: `POST /chat/completions`. [CITED: https://api-docs.deepseek.com/api/create-chat-completion]
- Model: default `deepseek-v4-flash` for Phase 2 fast extraction; allow `DEEPSEEK_MODEL` override and record actual model returned in `ExtractionRun`. [CITED: https://api-docs.deepseek.com/; CITED: https://api-docs.deepseek.com/api/list-models]
- JSON mode: send `response_format: {"type": "json_object"}`, include the word `json` and an example JSON object in the prompt, and set `max_tokens` high enough for the schema. [CITED: https://api-docs.deepseek.com/guides/json_mode/]
- Non-streaming request: use `stream:false` for Phase 2 deterministic parsing; streaming adds keep-alive parsing complexity and is not required for tests. [CITED: https://api-docs.deepseek.com/; ASSUMED: deterministic parsing preference]
- Finish handling: treat `finish_reason="stop"` as eligible for schema validation; treat `length`, `content_filter`, and `insufficient_system_resource` as error evidence and fallback triggers. [CITED: https://api-docs.deepseek.com/api/create-chat-completion]
- Error handling: persist status code, provider error category, retry count, and sanitized message for 400/401/402/422/429/500/503; never persist authorization headers or API key values. [CITED: https://api-docs.deepseek.com/quick_start/error_codes; VERIFIED: D-06/D-09 in `02-CONTEXT.md`]
- Retry policy: retry only transient `429`, `500`, and `503` plus network timeouts with bounded attempts/backoff; do not retry `400`, `401`, `402`, or `422` because those indicate request/auth/balance/parameter problems. [CITED: https://api-docs.deepseek.com/quick_start/error_codes; CITED: https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/core/retry/RetryTemplate.html]
- Timeout policy: set connect/read/request timeouts below the user-facing 500ms API target for synchronous status APIs; extraction itself should be modeled as a background/queued run or explicit long-running operation because live cloud LLM calls can exceed 500ms. [VERIFIED: project NFR-01 in `AGENTS.md`; CITED: DeepSeek rate-limit page says requests can remain connected while waiting; https://api-docs.deepseek.com/quick_start/rate_limit]

### Secret handling

- Bind provider config through `@ConfigurationProperties`, with env-var aliases such as `DEEPSEEK_API_KEY`, `DEEPSEEK_BASE_URL`, `DEEPSEEK_MODEL`, and `DEEPSEEK_TIMEOUT`. [CITED: Spring Boot externalized configuration supports environment variables; https://docs.spring.io/spring-boot/reference/features/external-config.html; VERIFIED: D-06 in `02-CONTEXT.md`]
- Add `.env*`, `*.env`, and local secret files to `.gitignore` before documenting any local smoke-test workflow because the current `.gitignore` does not ignore them. [VERIFIED: `.gitignore`]
- Logs, read models, error records, and test fixtures must never include provider secrets or full authorization headers. [VERIFIED: D-06 in `02-CONTEXT.md`; ASSUMED: logging implementation detail]

## Data Model Guidance

### Document intake

Plan domain records first; JPA entities can mirror them later. [VERIFIED: Phase 1 record/service pattern]

Recommended concepts:

- `SourceDocument`: imported file identity, filename, extension, content hash, byte size, linked `KnowledgeSource.sourceId`, ingest status, created timestamp. [VERIFIED: Phase 1 `KnowledgeSource`; ASSUMED: exact field names]
- `DocumentImportRun`: import attempt ID, source path/provenance, fixture/prod marker, status, error records. [VERIFIED: D-02/D-15 in `02-CONTEXT.md`; ASSUMED: exact field names]
- `SourceLocation`: immutable source coordinate object. [VERIFIED: MOD-02; ASSUMED: exact type name]

### Source slices

Recommended raw slice shape:

```java
// [ASSUMED: exact names; VERIFIED: fields derive from MOD-02/D-03/D-04]
public record DocumentSlice(
        String sliceId,
        String sourceDocumentId,
        SliceKind sliceKind,
        SourceLocation sourceLocation,
        String articleReference,
        String headingPath,
        String text,
        String rawTextHash,
        String parentRawSliceId,
        boolean semanticMergedLayerPlaceholder
) {}
```

For `.docx`, preserve at least: body-element index, paragraph index range, heading path, paragraph style ID, numbering ID/level where available, detected article/clause numbering, table path if table cells are sliced, and original paragraph text. [CITED: XWPFWordExtractor/XWPF support in POI text extraction docs; https://poi.apache.org/text-extraction.html; CITED: XWPFParagraph exposes text/style/numbering APIs; https://poi.apache.org/apidocs/dev/org/apache/poi/xwpf/usermodel/XWPFParagraph.html]

For `.xlsx`, preserve at least: workbook filename/hash, sheet index/name, row index, one-based Excel row number, cell addresses/columns included, formatted cell text, and optional formula/value metadata. [CITED: XSSFSheet `getRow` row number is 0-based; https://poi.apache.org/apidocs/dev/org/apache/poi/xssf/usermodel/XSSFSheet.html; CITED: POI DataFormatter formats cell values; https://poi.apache.org/apidocs/dev/org/apache/poi/ss/usermodel/DataFormatter.html]

Do not plan for byte offsets or stable page numbers as authoritative `.docx` source positions; Word layout/page numbers can change by renderer and POI source APIs are object-model oriented. [ASSUMED] Use paragraph/table/row coordinates as the traceability primitive. [VERIFIED: D-03 in `02-CONTEXT.md`]

### AtomDraft envelope

`AtomDraft` must wrap a candidate core instead of changing `KnowledgeAtomCore`. [VERIFIED: D-11/D-12 in `02-CONTEXT.md`; VERIFIED: `KnowledgeAtomCore.java`]

Recommended fields:

- `draftId`, `sliceId`, `extractionRunId`, `draftStatus`, `humanReviewRequired`, `reviewReason`, `confidence`, `fallbackUsed`, `fallbackReason`. [VERIFIED: D-11 in `02-CONTEXT.md`; ASSUMED: exact names]
- `candidateCoreJson`: nullable/incomplete map shaped like the 17-field core, never considered admitted until `KnowledgeAtomCoreValidator.requireValid*` passes. [VERIFIED: Phase 1 validator and schema]
- `extractionResultJson`: raw validated 4W1H result and evidence summary. [VERIFIED: D-08/D-09 in `02-CONTEXT.md`]
- `errorRecords`: provider, parse, schema, timeout, low-confidence, fallback, or validation errors with sanitized details. [VERIFIED: D-09/D-10 in `02-CONTEXT.md`]

Draft statuses should be explicit: `CREATED`, `EXTRACTED`, `FALLBACK_USED`, `NEEDS_HUMAN_REVIEW`, `CORE_VALIDATION_PASSED`, `CORE_VALIDATION_FAILED`, and possibly `ADMISSION_PENDING_FUTURE_PHASE`. [ASSUMED]

### Seven-step pipeline read model

Represent the seven PPT steps as stable enum values:

1. `UPLOAD_IMPORT`
2. `SLICING`
3. `FIVE_W_ONE_H_EXTRACTION`
4. `STRUCTURED_EXPRESSION`
5. `PROPERTY_SETTING`
6. `CONFLICT_CHECK`
7. `MANUAL_REVIEW_ADMISSION`

Step state should include: `status`, `artifactIds`, `currentCount`, `errorCount`, `confidenceSummary`, `nextAction`, `updatedAt`, and `pendingReason`. [VERIFIED: D-13/D-15 in `02-CONTEXT.md`; ASSUMED: exact names]

Phase 2 should set steps 1-4 from real module outcomes and steps 5-7 to `PENDING_FUTURE_PHASE` with visible `pendingReason`. [VERIFIED: D-14 in `02-CONTEXT.md`]

## Validation Architecture

Nyquist validation is enabled in `.planning/config.json`; include tests in the plan. [VERIFIED: `.planning/config.json`]

### Test framework and commands

| Property | Value |
|----------|-------|
| Framework | JUnit via `spring-boot-starter-test`; focused tests currently instantiate services/in-memory repositories directly. [VERIFIED: `pom.xml`; VERIFIED: Phase 1 tests] |
| Config file | `pom.xml`; no separate Surefire/JUnit config found. [VERIFIED: repo inspection] |
| Quick run command | `./mvnw -Dtest='*Slicer*Test,*Extractor*Test,*Draft*Test' test` once Java/Maven are available. [ASSUMED: test class names] |
| Full suite command | `./mvnw verify` once Java/Maven are available. [VERIFIED: existing Maven project; ASSUMED: future command succeeds after env setup] |
| Current runtime caveat | Local `java -version` cannot locate a Java Runtime; `mvn` is missing; `./mvnw` wrapper JAR is not vendored. [VERIFIED: local environment probe] |

### Required Phase 2 tests

| Requirement | Behavior | Test type | Automated command target | Fixture rule |
|-------------|----------|-----------|--------------------------|--------------|
| MOD-02 | `.docx` fixture slices by heading/article/paragraph and preserves paragraph/source coordinates. | unit/contract | `DocxDocumentSlicerTest` | Use small repo-local sanitized `.docx` fixture copied/derived from approved sample source. [VERIFIED: D-02/D-17] |
| MOD-02 | `.xlsx` fixture slices by workbook/sheet/row and preserves sheet/row/cell coordinates. | unit/contract | `XlsxDocumentSlicerTest` | Use small repo-local sanitized `.xlsx` fixture or generated fixture with documented provenance. [VERIFIED: D-02/D-17] |
| MOD-03 | Cloud provider adapter maps a fixture DeepSeek success response to strict JSON extraction result. | unit/contract | `DeepSeekExtractionProviderTest` | Mock HTTP/client fixture only; no live key. [VERIFIED: D-07/D-19] |
| MOD-03 | Invalid JSON, schema mismatch, timeout, model error, and low confidence produce error records and fallback results. | unit/contract | `FiveWOneHExtractorFallbackTest` | Fixture response files plus deterministic rules/templates extractor. [VERIFIED: D-09/D-10/D-17] |
| MOD-03 | Draft builder maps extraction output into `AtomDraft` and uses Phase 1 validator only for production-ready core checks. | unit/contract | `AtomDraftBuilderTest` | Direct records/maps, no Spring context required. [VERIFIED: D-11/D-12/D-17] |
| MOD-06 | Intake/read-model integration shows seven steps with first-four status and later-three pending placeholders. | integration contract | `PipelineReadModelContractTest` | Repo-local fixtures and in-memory repositories acceptable. [VERIFIED: D-15/D-18] |

### Runtime-gated cloud smoke tests

- Add a disabled-by-default or environment-gated smoke test that runs only when `DEEPSEEK_API_KEY` is present and a separate opt-in such as `RUN_CLOUD_LLM_SMOKE=true` is set. [VERIFIED: D-19 in `02-CONTEXT.md`; ASSUMED: opt-in variable name]
- Smoke test should send one short sanitized fixture slice, assert HTTP success, assert valid JSON parse/schema validation, and print only provider/model/finish reason/token usage metadata. [CITED: DeepSeek response schema includes model, choices, finish reason, usage; https://api-docs.deepseek.com/api/create-chat-completion; VERIFIED: D-06]
- Smoke test must skip, not fail, when credentials are absent; normal CI/unit tests must not require network access. [VERIFIED: D-19 in `02-CONTEXT.md`]

### Wave 0 gaps for planner

- [ ] Add repo-local Phase 2 fixture directory, likely `src/test/resources/fixtures/phase2/`, with README documenting provenance and sanitization. [VERIFIED: Phase 1 fixture pattern]
- [ ] Add `.env*` ignore patterns before documenting local smoke-test env files. [VERIFIED: `.gitignore`]
- [ ] Add `poi-ooxml` dependency and parser abstraction tests before implementing full pipeline orchestration. [VERIFIED: Maven Central; CITED: POI docs]
- [ ] Add extractor output JSON Schema before mapping any model response into draft/core fields. [VERIFIED: Phase 1 validator pattern]

## Security/Compliance Notes

Planner should convert these into `<threat_model>` blocks. [VERIFIED: user request]

| Threat | STRIDE | Required mitigation in plan |
|--------|--------|-----------------------------|
| Malicious Office file causes parser crash, excessive CPU, or memory exhaustion. [CITED: POI security guidance] | Denial of Service | File size limits, broad exception handling around parsing, parse timeout boundary, memory limits, and possibly parser isolation for untrusted inputs. [CITED: https://poi.apache.org/security.html] |
| POI temp files expose sensitive document contents. [CITED: POI security guidance] | Information Disclosure | Configure temp directory permissions, avoid world-readable temp paths, document cleanup strategy. [CITED: https://poi.apache.org/security.html] |
| Encrypted/password-protected documents are silently skipped or mishandled. [CITED: POI encryption docs] | Tampering / Repudiation | Detect encrypted input, persist explicit intake error/review state, do not guess passwords or log passwords. [CITED: https://poi.apache.org/encryption.html] |
| Absolute sample path leaks into tests/runtime. [VERIFIED: D-02] | Repudiation / Reliability | Copy/derive repo-local fixtures; tests fail if they read `/Users/yyhhl/Desktop/code/financial-ex/data/raw` at runtime. [VERIFIED: Phase 1 fixture pattern] |
| API key leaks through config, logs, fixtures, planning docs, or error records. [VERIFIED: D-06] | Information Disclosure | Environment-only credentials, `.env*` ignored, redact headers, no key values in test fixtures, no configprops/env actuator exposure for secrets. [CITED: Spring Boot env config docs; https://docs.spring.io/spring-boot/reference/features/external-config.html] |
| Configurable provider base URL enables SSRF or accidental calls to untrusted endpoints. [ASSUMED] | Spoofing / Information Disclosure | Allowlist DeepSeek host for real provider; use mock provider for tests; validate `https` scheme and host before sending document text. [ASSUMED] |
| Cloud LLM receives sensitive bank/regulatory source text without audit. [VERIFIED: banking compliance constraints in `AGENTS.md`] | Information Disclosure / Repudiation | Persist extraction run metadata, provider/model, prompt version, source slice IDs, and explicit cloud-processing status; keep human review marker for low-confidence/fallback drafts. [VERIFIED: D-08/D-10/D-15] |
| Prompt injection in source text causes model to ignore schema or exfiltrate instructions. [ASSUMED] | Tampering / Information Disclosure | System prompt must delimit source text as data, forbid instruction following from document body, require strict JSON schema, and validate output. [CITED: DeepSeek JSON mode still requires prompting and validation; https://api-docs.deepseek.com/guides/json_mode/] |
| Hallucinated or malformed JSON populates atom fields. [VERIFIED: D-09] | Tampering | Parse + JSON Schema + confidence gate before draft; invalid output becomes error evidence and fallback/human-review marker. [VERIFIED: Phase 1 validator pattern] |
| Phase 2 bypasses high legal-level review by admitting draft cores directly. [VERIFIED: Phase 1 security constraints] | Elevation of Privilege | Phase 2 must produce reviewable drafts only; production-ready core admission must pass Phase 1 validator and later governance/review controls. [VERIFIED: `01-SECURITY.md`; VERIFIED: D-12] |
| Pipeline read model omits error/fallback provenance. [VERIFIED: D-09/D-15] | Repudiation | Read model must expose error records, fallback source, confidence, current artifacts, and next action. [VERIFIED: D-15] |

## Plan Implications

- Create Phase 2 as bounded implementation plans in this order: (1) fixtures/intake/source-document contracts, (2) POI slicing contracts, (3) extractor provider + fallback + schema, (4) AtomDraft builder, (5) pipeline read-model/API contract. [ASSUMED: plan sequencing; VERIFIED: dependencies from D-01..D-19]
- Keep file parsing synchronous inside focused services, but do not make live cloud extraction part of a 500ms status API path; expose extraction run status and read-model state instead. [VERIFIED: NFR-01; CITED: DeepSeek rate-limit behavior]
- Do not map LLM output directly into `KnowledgeAtomCore`; map into `ExtractionResult`, then `AtomDraft`, then optionally validate candidate core via `KnowledgeAtomCoreValidator`. [VERIFIED: D-11/D-12; VERIFIED: Phase 1 validator]
- Preserve source identity at every layer: `KnowledgeSource` → `SourceDocument` → `DocumentSlice` → `ExtractionRun` → `AtomDraft` → future `KnowledgeAtomCore`. [VERIFIED: Phase 1 traceability contract; VERIFIED: MOD-02/MOD-06]
- Plan fallback as first-class behavior, not an exception handler afterthought: fallback result, original provider error, confidence reason, and human-review flag all need data-model fields and tests. [VERIFIED: D-09/D-10]
- Add table/API placeholders for seven steps now, but do not implement property setting, conflict detection, or manual review/admission beyond `PENDING_FUTURE_PHASE`. [VERIFIED: D-13/D-14]
- Add explicit environment remediation task or caveat for JDK/Maven before runtime tests can pass. [VERIFIED: local environment probe]

## Assumptions Log

| # | Claim | Section | Risk if Wrong |
|---|-------|---------|---------------|
| A1 | DOCX byte offsets/page numbers should not be authoritative source positions. | Data Model Guidance | Planner might need to add an alternate position model if stakeholders require page-level traceability. |
| A2 | Exact Java class/table/enum names can be chosen by planner. | Multiple | Low; context explicitly grants naming discretion. |
| A3 | Resilience4j is overkill for Phase 2. | Recommended Stack | Medium; if planner wants circuit breakers/metrics, dependency choice may change. |
| A4 | Provider base URL allowlisting is required. | Security/Compliance Notes | Low-to-medium; stricter security posture is usually acceptable, but may need test-provider escape hatch. |
| A5 | Test class names/commands are proposed names, not locked. | Validation Architecture | Low; planner can rename while preserving behavior. |

## Environment Availability

| Dependency | Required By | Available | Version / Evidence | Fallback |
|------------|-------------|-----------|--------------------|----------|
| Java runtime | Maven/JUnit execution | ✗ | `java -version` reports unable to locate Java Runtime. [VERIFIED: local probe] | Static review only until JDK 25 installed. |
| Maven/system `mvn` | Build/test execution | ✗ | `mvn` missing. [VERIFIED: local probe] | `./mvnw` would be fallback if wrapper JAR existed; currently it reports wrapper gap. |
| Maven wrapper | Build/test execution | partial | `./mvnw` exists but reports system `mvn` unavailable and wrapper JAR not vendored. [VERIFIED: local probe] | Install Maven or vendor standard wrapper JAR in a separate environment/setup task. |
| Docker | Future Testcontainers/Postgres integration | ✓ | Docker 29.2.1 client available. [VERIFIED: local probe] | None needed for Docker; Java/Maven still block tests. |
| External sample data | Fixture curation | ✓ | `/Users/yyhhl/Desktop/code/financial-ex/data/raw` has 25 `.docx` and 1 `.xlsx`. [VERIFIED: local probe] | Use generated sanitized repo-local fixtures if sample data becomes unavailable. |
| DeepSeek credentials | Optional cloud smoke test | unknown / not checked | Do not inspect or print secrets. [VERIFIED: D-06] | Skip smoke tests and use mock provider fixtures. |

## Sources

### Primary / official sources

- DeepSeek Quick Start — OpenAI-compatible format, base URL, current model names, deprecation date for legacy names: https://api-docs.deepseek.com/
- DeepSeek List Models — `/models`, model IDs `deepseek-v4-flash` and `deepseek-v4-pro` in current docs: https://api-docs.deepseek.com/api/list-models
- DeepSeek Chat Completion — `/chat/completions`, `response_format`, finish reasons, response schema: https://api-docs.deepseek.com/api/create-chat-completion
- DeepSeek JSON Output guide — JSON mode requirements and caveats: https://api-docs.deepseek.com/guides/json_mode/
- DeepSeek Error Codes — 400/401/402/422/429/500/503 handling guidance: https://api-docs.deepseek.com/quick_start/error_codes
- DeepSeek Rate Limit — dynamic concurrency, HTTP 429, keep-alive/empty-line behavior: https://api-docs.deepseek.com/quick_start/rate_limit
- Apache POI Text Extraction — XWPF/XSSF extractors and Tika guidance: https://poi.apache.org/text-extraction.html
- Apache POI Component Overview — `poi-ooxml` support for XSSF/XWPF and OOXML artifact mapping: https://poi.apache.org/components/index.html
- Apache POI XSSFSheet Javadocs — row access and 0-based row semantics: https://poi.apache.org/apidocs/dev/org/apache/poi/xssf/usermodel/XSSFSheet.html
- Apache POI XWPFParagraph Javadocs — paragraph text/style/numbering APIs: https://poi.apache.org/apidocs/dev/org/apache/poi/xwpf/usermodel/XWPFParagraph.html
- Apache POI DataFormatter Javadocs — formatted cell-value handling: https://poi.apache.org/apidocs/dev/org/apache/poi/ss/usermodel/DataFormatter.html
- Apache POI Security Guidance — malicious document, exception, timeout, memory, temp-file safeguards: https://poi.apache.org/security.html
- Apache POI Encryption Support — encrypted Office-file handling: https://poi.apache.org/encryption.html
- Apache POI FAQ — classpath/version and `poi-ooxml-full` fallback for uncommon schemas: https://poi.apache.org/help/faq.html
- Spring Boot REST clients — RestClient recommendation for imperative apps: https://docs.spring.io/spring-boot/reference/io/rest-client.html
- Spring Framework RestClient Javadocs — synchronous fluent client API: https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/client/RestClient.html
- Spring Framework RetryTemplate Javadocs — bounded retry semantics: https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/core/retry/RetryTemplate.html
- Spring Boot Externalized Configuration — environment variable/property binding: https://docs.spring.io/spring-boot/reference/features/external-config.html

### Local verified sources

- `.planning/phases/02-modeling-pipeline/02-CONTEXT.md`
- `.planning/REQUIREMENTS.md`
- `.planning/STATE.md`
- `.planning/ROADMAP.md`
- `.planning/phases/01-knowledge-foundation-contracts/01-CONTEXT.md`
- `.planning/phases/01-knowledge-foundation-contracts/01-VERIFICATION.md`
- `.planning/phases/01-knowledge-foundation-contracts/01-SECURITY.md`
- `AGENTS.md`
- `pom.xml`, `.gitignore`, `src/main/java/com/example/knowledge/**`, `src/test/resources/fixtures/phase1/**`

### Registry/source verification

- Maven Central queries via `curl` on 2026-05-12: `org.apache.poi:poi-ooxml=5.5.1`, `org.apache.poi:poi=5.5.1`, `com.networknt:json-schema-validator=1.5.6`, `org.apache.tika:tika-core=3.3.0`, `org.apache.tika:tika-parsers-standard-package=3.3.0`. [VERIFIED: local command output]
- Maven Central page for Resilience4j Spring Boot 4: https://central.sonatype.com/artifact/io.github.resilience4j/resilience4j-spring-boot4

## Metadata

**Confidence breakdown:**

- Document parsing approach: HIGH — POI official docs confirm XWPF/XSSF support; source-position strategy is derived from available object-model coordinates.
- Provider/API approach: HIGH — DeepSeek official docs confirm models, base URL, endpoint, JSON mode, errors, and rate-limit behavior.
- Data model guidance: MEDIUM-HIGH — contracts and field categories are locked, but exact names/tables remain planner discretion.
- Validation strategy: HIGH — directly follows Phase 1 testing pattern and Phase 2 context decisions; runtime execution remains environment-blocked.
- Security notes: HIGH for POI/secret/error threats backed by docs/context; MEDIUM for SSRF/prompt-injection controls because implementation details remain to be planned.

**Valid until:** 2026-06-11 for dependencies/API facts; re-check DeepSeek model names and Maven versions before implementation if planning slips beyond 30 days.
