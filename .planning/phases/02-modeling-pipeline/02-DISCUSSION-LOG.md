# Phase 2: Modeling Pipeline - Discussion Log

> **Audit trail only.** Do not use as input to planning, research, or execution agents.
> Decisions are captured in CONTEXT.md — this log preserves the alternatives considered.

**Date:** 2026-05-12
**Phase:** 02-modeling-pipeline
**Areas discussed:** Document input and slicing boundary, 4W1H extraction strategy, Atom draft and seven-step pipeline state, Standalone module tests and fixtures

---

## Area Selection

| Option | Description | Selected |
|--------|-------------|----------|
| 全部讨论 | 覆盖文档切片、4W1H、草案状态、模块测试，计划阶段最稳。 | ✓ |
| 只定关键 | 只讨论会影响架构的输入格式和抽取策略，其余交给规划。 | |
| 默认决策 | 按 Phase 1 风格写入推荐默认上下文，不再追问。 | |

**User's choice:** 全部讨论
**Notes:** User wanted all four gray areas clarified.

---

## Document input and slicing boundary

| Option | Description | Selected |
|--------|-------------|----------|
| `.docx` only | Reuse `/financial-ex/data/raw/*.docx`; smallest scope. | |
| `.docx + .txt/markdown` | Easier deterministic text tests; less aligned with sample corpus. | |
| `.docx + PDF + txt` | Broader document support; higher Phase 2 complexity. | |
| `.docx + .xlsx` | User-selected freeform scope using raw sample folder. | ✓ |

**User's choice:** `.docx + .xlsx`, using `/Users/yyhhl/Desktop/code/financial-ex/data/raw`.
**Notes:** Treat external path as sample source only; downstream tests should create repo-local fixtures.

| Option | Description | Selected |
|--------|-------------|----------|
| 章节/条款/表格行切片 | docx by heading/article/paragraph, xlsx by sheet+row. | ✓ |
| 语义块切片 | Combine nearby paragraphs/rows; better semantics but harder source positioning. | |
| 双层切片 | Raw slices plus semantic merged slices. | |

**User's choice:** 章节/条款/表格行切片, but leave room for future dual-layer slicing.
**Notes:** Preserve raw slice identity and source location so future semantic merged slices can reference raw slices.

---

## 4W1H extraction strategy

| Option | Description | Selected |
|--------|-------------|----------|
| 规则/模板优先 | Deterministic and local; less flexible. | |
| LLM/BERT 接口优先 | Better extraction potential; needs provider/runtime boundaries. | ✓ |
| 混合架构，初版规则 fallback | Provider interface with deterministic fallback. | |

**User's choice:** 云端 LLM API 优先; suggested trying DeepSeek fast/flash-style models.
**Notes:** User supplied an API key in chat. The key must not be written to code, logs, or planning files; implementation should use environment variables only and model IDs must be researched against official docs.

| Option | Description | Selected |
|--------|-------------|----------|
| 接口优先 + mock/fixture 默认 | Avoids credential/runtime blockers. | |
| 必须接入真实本地模型 | More realistic but heavy local dependency. | |
| 必须接入云 LLM API | User-selected cloud-first extraction. | ✓ |

**User's choice:** Cloud LLM API.
**Notes:** Tests still need deterministic fixture/mock behavior when no key exists.

| Option | Description | Selected |
|--------|-------------|----------|
| 保留草案 + 标记待复核 | Non-blocking, stores error/low-confidence evidence. | |
| 失败就阻断该 slice | Strict but may slow pipeline. | |
| 自动 fallback 到规则抽取 | User-selected, with error record retention. | ✓ |

**User's choice:** Auto fallback to rules/templates, while saving error records for manual review.
**Notes:** Fallback must never silently hide model failure.

| Option | Description | Selected |
|--------|-------------|----------|
| 严格 JSON 输出 | Structured and testable; parse failure becomes error. | ✓ |
| JSON + 原文解释 | More review context, more parsing/sanitization complexity. | |
| 自由文本先落库再二次解析 | Loosest, hardest to test. | |

**User's choice:** Strict JSON output.
**Notes:** Free text must not directly populate atom-draft fields.

---

## Atom draft and seven-step pipeline state

| Option | Description | Selected |
|--------|-------------|----------|
| 草案 envelope 包住 Phase 1 core | Keeps extraction/review metadata out of strict 17-field core. | ✓ |
| 直接生成 `KnowledgeAtomCore` | Simpler but risks polluting core. | |
| 只保存抽取结果 | Too light for structured atom draft goal. | |

**User's choice:** `AtomDraft` envelope around Phase 1 core or incomplete core candidates.
**Notes:** Store confidence, status, review reason, error records, fallback source, and human-review marker in the draft/envelope.

| Option | Description | Selected |
|--------|-------------|----------|
| 全七步状态机，后续阶段 placeholder | Aligns with PPT and MOD-06 while limiting Phase 2 implementation to first four steps. | ✓ |
| 只建前四步 | Simpler but causes later migration. | |
| 通用 task status | Flexible but not PPT-specific. | |

**User's choice:** Full seven-step state machine with future placeholders.
**Notes:** Phase 2 implements upload/import, slicing, 4W1H extraction, structured expression; later steps remain visible as `PENDING_FUTURE_PHASE` or equivalent.

| Option | Description | Selected |
|--------|-------------|----------|
| 后端 read model / API 契约 | Provides status/output/next action without frontend scope. | ✓ |
| 最小管理页面 | Adds frontend scope. | |
| 只做数据库状态 | Not enough user-visible status contract. | |

**User's choice:** Backend read model / API contract.
**Notes:** User repeated `1`; interpreted as confirmation.

---

## Standalone module tests and fixtures

| Option | Description | Selected |
|--------|-------------|----------|
| 每个模块独立 input/output fixture + focused test | Strongest version of Phase 1 pattern. | |
| 关键模块独立测试，其余集成测试 | Slicer/extractor/draft builder standalone; intake/pipeline integration. | ✓ |
| 以端到端测试为主 | Less module-level confidence. | |

**User's choice:** Key modules standalone; intake/pipeline can be integration-oriented.
**Notes:** Slicer, extractor, and draft builder must have independent input/output tests. Document intake and pipeline read model still need clear fixture inputs and expected outputs.

---

## the agent's Discretion

- Exact package/table/API names.
- Exact parsing libraries for `.docx`/`.xlsx` after research.
- Exact DeepSeek model ID and endpoint after official-doc verification.
- First fallback rule/template patterns.

## Deferred Ideas

- Full frontend pipeline management page.
- PDF support.
- Semantic merged slice layer implementation.
- Final property setting, conflict detection, and manual review/admission execution.
