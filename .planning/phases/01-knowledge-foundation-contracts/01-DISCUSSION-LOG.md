# Phase 1: Knowledge Foundation & Contracts - Discussion Log

> **Audit trail only.** Do not use as input to planning, research, or execution agents.
> Decisions are captured in CONTEXT.md — this log preserves the alternatives considered.

**Date:** 2026-05-11
**Phase:** 01-Knowledge Foundation & Contracts
**Areas discussed:** Data contract, Knowledge type catalog, Process and scenario model, Traceability and governance

---

## Area Selection

Structured question UI was unavailable in this Codex surface, so the workflow used the recommended default: discuss all Phase 1 gray areas and choose conservative defaults grounded in the requirements deck.

| Option | Description | Selected |
|--------|-------------|----------|
| 全部讨论 | 覆盖数据模型、知识类型、流程场景、权限追溯，避免后续返工。 | ✓ |
| 只讨论歧义 | 只处理 7 类/11 类知识类型、十七字段边界等明显冲突。 | |
| 你决定 | 按 PPT 和银行知识工程常规做推荐默认值，直接生成 CONTEXT.md。 | |

**User's choice:** Not captured interactively due unavailable structured UI; selected recommended default.
**Notes:** User had already stated the PPT is the requirements document.

---

## Data contract

| Option | Description | Selected |
|--------|-------------|----------|
| Strict core + extensions | Keep PPT's 17 fields stable; store operational metadata/versioning alongside it. | ✓ |
| Freely extensible object | Allow arbitrary fields in the atom object. | |
| Minimal MVP schema | Implement only a few fields first. | |

**User's choice:** Recommended default selected.
**Notes:** Strict core protects later extraction, graph, Q&A, and rules phases from schema drift.

---

## Knowledge type catalog

| Option | Description | Selected |
|--------|-------------|----------|
| 7 canonical + extensible subtypes | Seed the seven PPT types and allow future subtypes/aliases. | ✓ |
| Force 11 now | Invent/define all eleven types during Phase 1. | |
| Leave type system open | Avoid strict canonical types for now. | |

**User's choice:** Recommended default selected.
**Notes:** The PPT explicitly defines seven core types but later mentions eleven recognition types. CONTEXT records this as a known modeling concern.

---

## Process and scenario model

| Option | Description | Selected |
|--------|-------------|----------|
| Level-3 only | Anchor scenario tags to 第三级“场景流程”. | ✓ |
| Any process level | Allow scenes at value chain/domain/stage/step. | |
| Step-level only | Anchor tags to individual process steps. | |

**User's choice:** Recommended default selected.
**Notes:** The PPT repeatedly states scene tags should anchor at level 3 because that level has complete business goal and independent process boundaries.

---

## Traceability and governance

| Option | Description | Selected |
|--------|-------------|----------|
| Define constraints now | Phase 1 defines roles, authority tiers, legal_level approval constraints, and traceability fields. | ✓ |
| Defer governance | Leave RBAC/approval decisions to Phase 4. | |
| Implement full review now | Build complete review workflow in Phase 1. | |

**User's choice:** Recommended default selected.
**Notes:** This keeps Phase 1 focused on contracts while preventing later phases from bypassing auditability.

---

## the agent's Discretion

- Exact naming, storage backend, framework, UI layout, validation library, migrations, and implementation mechanics are left to research/planning.

## Deferred Ideas

- All later-phase capabilities remain deferred according to ROADMAP.md: ingestion/NLP, graph assembly, review workflow, Q&A, rules, orchestration, and evaluation loop.
