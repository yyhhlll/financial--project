# Phase 1 Fixture Corpus

Source: `/Users/yyhhl/Desktop/code/financial-ex/data`

These fixtures are repo-local copies for Phase 1 contract tests. Tests must consume files in this directory only and must not read the absolute external sample-data path at runtime.

## Copied fixture files

- `legal_atoms_sample.csv` — first 5 rows from `processed/legal_atoms_evaluated_final.csv`, limited to the canonical 17 atom fields.
- `business_taxonomy_catalog_sample.json` — first 3 catalog entries and first 5 scene records from `processed/business_taxonomy_catalog.json`.
- `business_taxonomy_graph_sample.json` — first 8 nodes and first 10 edges from `processed/business_taxonomy_graph.json`.
- `reference_rule_kg_sample.json` — first 5 nodes and first 8 edges from `processed/reference_rule_kg.json`.
- `source-documents.json` — representative raw `.docx` filenames only; raw document contents are not copied.

## Sanitization and limits

- Raw `.docx` files are not copied into this repository.
- CSV rows are restricted to fields required by the Phase 1 17-field atom contract.
- JSON files are truncated to small excerpts to keep tests deterministic and reviewable.
- Fixture data is inert test input, not a production runtime dependency or authority source.

## Representative raw source filenames

- 1.中国人民银行关于加强支付结算管理防范电信网络新型违法犯罪有关事项的通知（2016）261号.docx
- 业务分类体系.docx
- 中华人民共和国票据法(1).docx
- 中国人民银行 国家宗教事务局关于宗教活动场所和宗教院校开立单位银行结算账户有关事项的通知(银发〔2011〕119号).docx
- 中国人民银行 国家宗教事务局关于进一步明确宗教活动场所和宗教院校开立单位银行结算账户有关事项的通知(银发〔2014〕397号).docx
