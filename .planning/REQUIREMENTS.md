# Requirements: 银行知识工程智能闭环平台

**Defined:** 2026-05-11
**Core Value:** 让银行知识能够在真实业务场景中被精准召回、可信解释、自动执行或辅助决策，并通过反馈闭环持续保持准确。

## v1 Requirements

Requirements for initial release. Each maps to roadmap phases.

### Knowledge Modeling

- [x] **MOD-01**: 用户可以导入监管制度、内部制度、操作手册、专家经验、历史案例等知识源，并记录来源类型、来源引用、版本、生效日期和权威层级。
- [ ] **MOD-02**: 系统可以按章节、条款或逻辑单元将原始文档切片，保留每个片段与原文位置的可追溯关系。
- [ ] **MOD-03**: 系统可以从文档片段中抽取 Who、What、How、When、Where 五类 4W1H 核心要素。
- [x] **MOD-04**: 系统可以将原子知识保存为十七字段 JSON，并校验必填字段、字段类型和来源追溯信息。
- [x] **MOD-05**: 系统可以将原子知识归类为禁止类、义务类、授权类、限制类、程序类、披露类、处罚类等核心知识类型之一。
- [ ] **MOD-06**: 用户可以查看文档上传、切片、要素提取、结构化表达、属性设置、冲突检查、人工复核入库七步流水线状态。
- [ ] **MOD-07**: 系统可以将知识新增、修改、删除统一记录为版本化变更，并保留 atom_id 的历史演进轨迹。

### Knowledge Organization

- [x] **ORG-01**: 用户可以维护银行五级流程模型：价值链、业务领域、场景流程、流程环节、流程步骤。
- [x] **ORG-02**: 系统可以将场景标签固定锚定到第三级“场景流程”，并确保场景标签具备唯一标识。
- [ ] **ORG-03**: 用户可以为原子知识设置业务流程标签、业务实体/对象标签、知识维度/属性标签。
- [ ] **ORG-04**: 系统支持一个原子知识关联一个或多个 related_scenarios，以便复用于多个业务场景。
- [ ] **ORG-05**: 系统可以建立流程关系、逻辑/构成关系、依赖关系、冲突/约束关系四类核心图谱边。
- [ ] **ORG-06**: 系统可以用图谱结构表达 AND、OR、NOT 组合逻辑，包括 requiresCondition、isAlternativeOf 和 negated 属性。
- [ ] **ORG-07**: 系统可以基于场景标签召回原子知识，并通过图谱关系动态组装场景知识包。
- [ ] **ORG-08**: 用户可以为知识设置法律法规/外部规范、内部制度/流程、专家经验/历史案例等来源分类。
- [ ] **ORG-09**: 系统可以计算并保存 source_priority_weight、data_driven_weight、relevance_weight 等权重字段。

### Governance & Review

- [ ] **GOV-01**: 系统可以对新旧知识进行语义相似度检测，当相似度超过阈值时标记为存疑并生成冲突报告。
- [ ] **GOV-02**: 系统可以对数值标准、条件判断等规则执行逻辑冲突检测，发现阈值矛盾或条件互斥时阻止直接入库。
- [ ] **GOV-03**: 系统可以检测同一 atom_id 是否被标记为多个互斥 rule_type，并强制进入复核。
- [ ] **GOV-04**: 复核人员可以在工作台并排查看冲突知识、新旧版本、差异高亮、review_reason、图谱关联和历史版本。
- [ ] **GOV-05**: 系统支持按 legal_level、来源权重和角色权限配置多级审批与权重仲裁流程。
- [ ] **GOV-06**: 系统完整记录人工复核、仲裁依据、审批结果、变更原因和操作人，形成可审计日志。

### Knowledge Q&A

- [ ] **QA-01**: 系统提供 RESTful API 与 GraphQL API，用于输入输出完整原子知识和问答结果。
- [ ] **QA-02**: 员工可以通过企业 IM 或业务系统内嵌智能助手用自然语言提问。
- [ ] **QA-03**: 用户可以按 atom_id、4W1H 要素、rule_type、business_categories、related_scenarios、关键词等维度检索知识。
- [ ] **QA-04**: 系统支持 Elasticsearch 全文检索与 Milvus/PGVector + BERT 语义检索的混合召回。
- [ ] **QA-05**: 系统可以根据 hasNextStep、dependsOn、conflictsWith、isConstrainedBy 等图谱关系组织步骤化答案、前置条件和风险提示。
- [ ] **QA-06**: 系统生成答案时必须展示来源依据，并支持钻取查看 atom_id、source_document、article_reference、legal_level、原文和版本历史。

### Audit & Authorization

- [ ] **RULE-01**: 业务系统触发交易或审核节点时，系统可以根据业务类型、交易码、操作步骤和场景标签召回审核规则知识包。
- [ ] **RULE-02**: 系统可以从结构化知识中识别适用范围、逻辑关系和规则参数，并绑定实时业务数据字段。
- [ ] **RULE-03**: 系统可以将解析后的规则逻辑转换为 Drools 可执行规则文件或决策表。
- [ ] **RULE-04**: 系统支持 L1 自动执行、L2 提示确认、L3 人工复核、L4 完全人工四层可解释执行机制。
- [ ] **RULE-05**: 系统提供统一规则执行 API，返回通过、拒绝、待复核、决策依据和后续动作建议。
- [ ] **RULE-06**: 系统可以通过 Kafka 将 L3/L4 复核事件异步通知复核工作台和相关负责人。

### Dynamic Orchestration

- [ ] **ORC-01**: 系统可以将 OCR、规则筛查、模型评分、置信度评估、人工审核等原子能力封装为标准化 Skills/API。
- [ ] **ORC-02**: 编排中枢可以读取场景知识包、图谱关系、权重和规则可执行化信息，生成业务流程执行路径。
- [ ] **ORC-03**: 编排中枢可以根据风险评分、异常模式、LLM 置信度、is_ambiguous、legal_level 等信号动态分流自动通过、人机协同或专家终审路径。
- [ ] **ORC-04**: 人工审核结果与系统建议存在重大分歧时，流程可以升级至更高层级专家终审。
- [ ] **ORC-05**: 系统可以将流程执行结果、人工修正、驳回理由作为标注数据反馈给知识工程体系。
- [ ] **ORC-06**: 系统提供 Flink、Kafka、Redis、规则引擎、监控平台等运行支撑，以支持实时编排和低延迟决策。

### Evaluation & Optimization

- [ ] **EVAL-01**: 系统可以统计入库准确率、类型判定准确率、冲突发现率、人工修正率、知识覆盖率、版本迭代及时率、存疑知识处理率。
- [ ] **EVAL-02**: 系统可以统计知识调用 PV/UV、答案采纳率、场景触发转化率、平均响应时间、用户满意度、知识复用率、规则自动化率。
- [ ] **EVAL-03**: 系统可以采集问答交互、规则执行、知识随行加载、用户负反馈、人工复核推翻等全量日志。
- [ ] **EVAL-04**: 系统可以由用户负反馈、指标阈值异常、监管新规、制度修订、重大业务差错事件生成回检工单。
- [ ] **EVAL-05**: 复核人员可以按场景标签展开场景知识包、查看图谱关系、定位根因并批量发起依赖规则更新。
- [ ] **EVAL-06**: 系统可以在修正生效后复位异常指标并持续监控后续周期，验证回检修正效果。

### Non-Functional Requirements

- [ ] **NFR-01**: 知识问答接口平均响应时间必须不高于 500ms，关键服务 P99 延迟必须不高于 500ms。
- [ ] **NFR-02**: 系统架构必须支持多用户并发查询和水平扩展。
- [x] **NFR-03**: 问答、审核、编排结论必须可解释、可追溯到原子知识、来源文档、条款引用和版本记录。
- [x] **NFR-04**: 高 legal_level 知识的修改权限必须通过 RBAC 与多级审批控制。
- [ ] **NFR-05**: 系统必须提供运行监控、指标预警和模型/规则效果波动检测能力。

## v2 Requirements

Deferred to future release. Tracked but not in current roadmap.

### Enterprise Rollout

- **ENT-01**: 接入真实生产核心银行系统并承载真实交易审核流量。
- **ENT-02**: 覆盖全行所有业务线、全部分支机构特色制度和完整历史案例库。
- **ENT-03**: 支持多租户、多法人、多区域监管差异化部署。
- **ENT-04**: 建立完整模型训练平台与自动模型重训练审批流水线。

## Out of Scope

Explicitly excluded. Documented to prevent scope creep.

| Feature | Reason |
|---------|--------|
| 完全替代人工合规/风控/审批责任 | 银行业务高风险决策必须保留人机协同、专家终审和审计责任链 |
| 无来源依据的大模型自由回答 | PPT 强调权威性、可追溯和结构化知识作为可信上下文 |
| 初始版本直接生产上线 | 生产接入需要额外安全、合规、压测和银行变更流程 |
| 一次性穷尽所有银行场景 | 先建设平台闭环和代表性场景能力，再逐步扩展 |
| 无版本记录的知识覆盖、删除或规则变更 | 知识工程必须保留 atom_id 版本历史和审批审计 |

## Traceability

Which phases cover which requirements. Updated during roadmap creation.

| Requirement | Phase | Status |
|-------------|-------|--------|
| MOD-01 | Phase 1 | Complete |
| MOD-02 | Phase 2 | Pending |
| MOD-03 | Phase 2 | Pending |
| MOD-04 | Phase 1 | Complete |
| MOD-05 | Phase 1 | Complete |
| MOD-06 | Phase 2 | Pending |
| MOD-07 | Phase 4 | Pending |
| ORG-01 | Phase 1 | Complete |
| ORG-02 | Phase 1 | Complete |
| ORG-03 | Phase 3 | Pending |
| ORG-04 | Phase 3 | Pending |
| ORG-05 | Phase 3 | Pending |
| ORG-06 | Phase 3 | Pending |
| ORG-07 | Phase 3 | Pending |
| ORG-08 | Phase 3 | Pending |
| ORG-09 | Phase 3 | Pending |
| GOV-01 | Phase 4 | Pending |
| GOV-02 | Phase 4 | Pending |
| GOV-03 | Phase 4 | Pending |
| GOV-04 | Phase 4 | Pending |
| GOV-05 | Phase 4 | Pending |
| GOV-06 | Phase 4 | Pending |
| QA-01 | Phase 5 | Pending |
| QA-02 | Phase 5 | Pending |
| QA-03 | Phase 5 | Pending |
| QA-04 | Phase 5 | Pending |
| QA-05 | Phase 5 | Pending |
| QA-06 | Phase 5 | Pending |
| RULE-01 | Phase 6 | Pending |
| RULE-02 | Phase 6 | Pending |
| RULE-03 | Phase 6 | Pending |
| RULE-04 | Phase 6 | Pending |
| RULE-05 | Phase 6 | Pending |
| RULE-06 | Phase 6 | Pending |
| ORC-01 | Phase 7 | Pending |
| ORC-02 | Phase 7 | Pending |
| ORC-03 | Phase 7 | Pending |
| ORC-04 | Phase 7 | Pending |
| ORC-05 | Phase 7 | Pending |
| ORC-06 | Phase 7 | Pending |
| EVAL-01 | Phase 8 | Pending |
| EVAL-02 | Phase 8 | Pending |
| EVAL-03 | Phase 8 | Pending |
| EVAL-04 | Phase 8 | Pending |
| EVAL-05 | Phase 8 | Pending |
| EVAL-06 | Phase 8 | Pending |
| NFR-01 | Phase 5 | Pending |
| NFR-02 | Phase 5 | Pending |
| NFR-03 | Phase 1 | Complete |
| NFR-04 | Phase 1 | Complete |
| NFR-05 | Phase 7 | Pending |

**Coverage:**
- v1 requirements: 51 total
- Mapped to phases: 51
- Unmapped: 0

---
*Requirements defined: 2026-05-11*
*Last updated: 2026-05-11 after initialization from 银行知识工程实施方案V3.0.pptx*
