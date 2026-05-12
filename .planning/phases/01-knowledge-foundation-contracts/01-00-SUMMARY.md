---
phase: 01-knowledge-foundation-contracts
plan: "00"
subsystem: testing
tags: [fixtures, provenance, banking-samples, contract-tests]
requires: []
provides:
  - Repo-local Phase 1 fixture corpus derived from financial-ex sample data
  - Provenance and sanitization rules for source, atom, taxonomy, graph, and rule KG fixtures
affects: [phase1-contract-tests, ingestion-fixtures, scenario-anchor-tests]
tech-stack:
  added: []
  patterns:
    - Repo-local-only fixture consumption for deterministic tests
key-files:
  created:
    - src/test/resources/fixtures/phase1/README.md
    - src/test/resources/fixtures/phase1/source-documents.json
    - src/test/resources/fixtures/phase1/legal_atoms_sample.csv
    - src/test/resources/fixtures/phase1/business_taxonomy_catalog_sample.json
    - src/test/resources/fixtures/phase1/business_taxonomy_graph_sample.json
    - src/test/resources/fixtures/phase1/reference_rule_kg_sample.json
  modified: []
key-decisions:
  - "Raw .docx documents are represented by filenames only; full raw document contents are not copied."
  - "Tests must consume repo-local fixture files instead of the absolute external data path."
patterns-established:
  - "Fixture README records provenance, truncation limits, sanitization, and runtime dependency rules."
requirements-completed: [MOD-01, MOD-04, ORG-02, NFR-03]
duration: 5 min
completed: 2026-05-12
---

# Phase 01 Plan 00: Repo-local fixture corpus Summary

**Small inert banking fixture corpus copied from financial-ex data for standalone Phase 1 module tests without absolute-path dependencies**

## Performance

- **Duration:** 5 min
- **Started:** 2026-05-12T02:03:11Z
- **Completed:** 2026-05-12T02:08:00Z
- **Tasks:** 1
- **Files modified:** 6

## Accomplishments

- Created `src/test/resources/fixtures/phase1/` with source-document, atom, taxonomy, graph, and rule-KG samples.
- Preserved only the canonical 17 atom fields in `legal_atoms_sample.csv`.
- Documented fixture provenance, row/count limits, sanitization choices, and the repo-local-only rule.

## Task Commits

1. **Task 1: Curate repo-local Phase 1 fixtures from external sample data** - `828f5f5` (fixtures)

## Files Created/Modified

- `src/test/resources/fixtures/phase1/README.md` - Provenance, sanitization, limits, and repo-local consumption rule.
- `src/test/resources/fixtures/phase1/source-documents.json` - Representative raw `.docx` filenames without copying raw content.
- `src/test/resources/fixtures/phase1/legal_atoms_sample.csv` - Five 17-field atom rows for atom contract tests.
- `src/test/resources/fixtures/phase1/business_taxonomy_catalog_sample.json` - Small taxonomy entries/scenes excerpt.
- `src/test/resources/fixtures/phase1/business_taxonomy_graph_sample.json` - Small taxonomy graph excerpt.
- `src/test/resources/fixtures/phase1/reference_rule_kg_sample.json` - Small reference-rule KG excerpt.

## Decisions Made

- Raw documents are not copied into the repo to keep the fixture corpus small and inert.
- Fixture consumers must read this repo-local directory only; the external financial-ex path is provenance, not a runtime dependency.

## Deviations from Plan

None - plan executed exactly as written.

**Total deviations:** 0 auto-fixed.
**Impact on plan:** No scope change.

## Issues Encountered

None.

## User Setup Required

None - no external service configuration required.

## Next Phase Readiness

Plan 01 can create the build scaffold and all later module tests can reference these fixtures as standalone inputs.

## Self-Check: PASSED

- `README.md` exists and includes `financial-ex/data` and `repo-local`.
- `source-documents.json` exists and contains `.docx` source names.
- `legal_atoms_sample.csv` is non-empty.

---
*Phase: 01-knowledge-foundation-contracts*
*Completed: 2026-05-12*
