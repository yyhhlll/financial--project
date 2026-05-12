# Roadmap: 银行知识工程智能闭环平台

## Overview

v1.0 先建立可信知识底座：数据契约、流程场景模型、原子知识建模流水线；随后建设图谱组织、冲突治理与人工复核；再交付知识问答、审核授权、动态流程编排三类应用；最后用量化指标、回检工单和闭环验证把系统变成持续自我优化的“活体”知识体系。

## Phases

**Phase Numbering:**
- Integer phases (1, 2, 3): Planned milestone work
- Decimal phases (2.1, 2.2): Urgent insertions (marked with INSERTED)

- [x] **Phase 1: Knowledge Foundation & Contracts** - 建立知识源、原子知识数据模型、知识类型、五级流程和治理约束的基础契约。Completed 2026-05-12.
- [ ] **Phase 2: Modeling Pipeline** - 实现文档切片、4W1H 抽取、十七字段结构化表达和七步流水线状态。
- [ ] **Phase 3: Scenario Graph & Knowledge Packages** - 建立多维标签、图谱关系、权重和场景知识包动态组装能力。
- [ ] **Phase 4: Conflict Governance & Review** - 实现三重冲突检测、人工复核、多级审批、版本与审计闭环。
- [ ] **Phase 5: Knowledge Q&A Service** - 交付多渠道问答、混合检索、图谱/权重答案组装和可追溯回答。
- [ ] **Phase 6: Audit Authorization Rules** - 将结构化知识转换为可执行审核规则并提供 L1-L4 分层执行机制。
- [ ] **Phase 7: Dynamic Orchestration Runtime** - 基于场景知识包编排 Skills/API、动态分流、人机协同和实时运行支撑。
- [ ] **Phase 8: Evaluation & Optimization Loop** - 建立指标、日志、触发器、回检工作台和修正后再评估闭环。

## Phase Details

### Phase 1: Knowledge Foundation & Contracts
**Goal**: 形成可被后续流水线、图谱、问答、规则和编排共同依赖的知识工程基础契约。
**Depends on**: Nothing (first phase)
**Requirements**: [MOD-01, MOD-04, MOD-05, ORG-01, ORG-02, NFR-03, NFR-04]
**Success Criteria** (what must be TRUE):
  1. 用户可以登记知识来源并保存来源类型、引用、版本、生效日期和权威层级。
  2. 系统可以校验并保存符合十七字段 JSON 契约的原子知识。
  3. 用户可以维护五级流程模型，并把场景标签唯一锚定到第三级“场景流程”。
  4. 任一知识或结论都具备来源、条款、版本和权限约束的追溯字段。
**Plans**: 5 plans

Plans:
- [x] 01-00-PLAN.md — Wave 0 repo-local sample fixtures from external data
- [x] 01-01-PLAN.md — Wave 0 Spring Boot scaffold, shared enum contracts, environment evidence
- [x] 01-02-PLAN.md — Knowledge source registry and canonical 17-field atom validation
- [x] 01-03-PLAN.md — Seven-type catalog, five-level process hierarchy, scenario tag anchors
- [x] 01-04-PLAN.md — Traceability read model, legal-level RBAC policy, audit primitives

### Phase 2: Modeling Pipeline
**Goal**: 把原始银行知识文档转化为可复核、可入库的结构化原子知识草案。
**Depends on**: Phase 1
**Requirements**: [MOD-02, MOD-03, MOD-06]
**Success Criteria** (what must be TRUE):
  1. 用户上传文档后可以看到切片结果及其原文位置。
  2. 系统能为每个片段生成 4W1H 初始抽取结果。
  3. 用户可以查看七步流水线中每条知识的当前状态、输出物和下一步动作。
**Plans**: 6 plans

Plans:
- [ ] 02-00-PLAN.md — Wave 1 setup: fixtures, env evidence, secret-ignore, POI dependency, shared common contracts, 4W1H schema
- [ ] 02-01-PLAN.md — Wave 2: document intake/import and parser boundary for `.docx`/`.xlsx`
- [ ] 02-02-PLAN.md — Wave 2: standalone source-linked DOCX/XLSX slicing module
- [ ] 02-03-PLAN.md — Wave 3: standalone 4W1H extraction, DeepSeek provider abstraction, strict schema, fallback/error evidence
- [ ] 02-04-PLAN.md — Wave 4: AtomDraft builder around Phase 1 `KnowledgeAtomCore` without modifying the 17-field core
- [ ] 02-05-PLAN.md — Wave 4: seven-step pipeline read model/API contract with first four real states and later three `PENDING_FUTURE_PHASE`

### Phase 3: Scenario Graph & Knowledge Packages
**Goal**: 将原子知识按场景、标签、关系和权重组织成可动态召回、导航和推理的场景知识包。
**Depends on**: Phase 2
**Requirements**: [ORG-03, ORG-04, ORG-05, ORG-06, ORG-07, ORG-08, ORG-09]
**Success Criteria** (what must be TRUE):
  1. 用户可以给原子知识设置业务流程、实体对象、知识属性和多场景标签。
  2. 系统可以建立流程、逻辑/构成、依赖、冲突/约束四类图谱关系。
  3. 系统可以表达 AND、OR、NOT 组合逻辑并用于后续规则/问答推理。
  4. 系统可以按场景标签召回知识，并按图谱关系和权重组装场景知识包。
**Plans**: 4 plans

Plans:
- [ ] 03-01: 实现多维标签、场景关联和来源分类管理
- [ ] 03-02: 实现知识图谱节点、边、关系类型和逻辑组合建模
- [ ] 03-03: 实现主观权重、客观权重、综合权重的存储与更新接口
- [ ] 03-04: 实现场景知识包召回、排序、导航与可视化预览

### Phase 4: Conflict Governance & Review
**Goal**: 在知识入库和变更前发现重复、冲突、分类错误，并通过人工复核与审批形成权威知识库。
**Depends on**: Phase 3
**Requirements**: [MOD-07, GOV-01, GOV-02, GOV-03, GOV-04, GOV-05, GOV-06]
**Success Criteria** (what must be TRUE):
  1. 系统能发现语义重复、逻辑冲突和类型一致性问题，并阻止高风险知识直接入库。
  2. 复核人员可以在工作台查看冲突差异、图谱上下文、版本历史和复核原因。
  3. 高 legal_level 或高权重知识变更必须经过配置化多级审批。
  4. 所有仲裁、审批、版本替代和废弃操作都有完整审计记录。
**Plans**: 4 plans

Plans:
- [ ] 04-01: 实现语义相似度、规则逻辑和类型一致性三重冲突检测
- [ ] 04-02: 实现复核工作台、冲突高亮、图谱上下文和操作入口
- [ ] 04-03: 实现版本化变更、替代/合并/废弃和多级审批
- [ ] 04-04: 实现审计日志、仲裁依据记录和治理指标输出

### Phase 5: Knowledge Q&A Service
**Goal**: 将结构化知识转化为员工可使用的多渠道、低延迟、可追溯知识问答能力。
**Depends on**: Phase 4
**Requirements**: [QA-01, QA-02, QA-03, QA-04, QA-05, QA-06, NFR-01, NFR-02]
**Success Criteria** (what must be TRUE):
  1. 员工可以通过 API、企业 IM 或业务系统助手发起自然语言问题。
  2. 系统可以融合全文检索、结构化过滤和语义检索召回知识。
  3. 答案可以按流程步骤组织，补全前置条件并提示冲突/约束风险。
  4. 用户可以从答案钻取到 atom_id、来源文档、条款、legal_level 和版本历史。
  5. 问答接口平均响应时间和关键服务 P99 延迟满足 500ms 目标。
**Plans**: 4 plans

Plans:
- [ ] 05-01: 实现知识查询 API、GraphQL、结构化过滤与渠道适配
- [ ] 05-02: 实现 Elasticsearch + 向量检索的混合召回
- [ ] 05-03: 实现图谱/权重驱动的答案组装、RAG 上下文和来源钻取
- [ ] 05-04: 完成性能优化、并发能力、缓存和延迟监控

### Phase 6: Audit Authorization Rules
**Goal**: 将结构化知识转换为可执行、可解释、可人工升级的银行审核授权规则服务。
**Depends on**: Phase 5
**Requirements**: [RULE-01, RULE-02, RULE-03, RULE-04, RULE-05, RULE-06]
**Success Criteria** (what must be TRUE):
  1. 业务系统触发审核节点时，规则服务能按交易上下文召回对应场景审核规则包。
  2. 系统能解析规则适用范围、AND/OR/NOT 逻辑和参数，并绑定实时业务字段。
  3. Drools 规则或决策表可以被生成、加载和执行。
  4. 审核结果按 L1-L4 分层返回自动通过、提示确认、人工复核或完全人工处理。
  5. L3/L4 事件可以通过 Kafka 通知复核工作台并追踪后续处理。
**Plans**: 4 plans

Plans:
- [ ] 06-01: 实现场景匹配、审核规则知识包召回和交易上下文绑定
- [ ] 06-02: 实现规则逻辑解析、参数化和 Drools 规则生成
- [ ] 06-03: 实现统一规则执行 API 与 L1-L4 分层执行策略
- [ ] 06-04: 实现复核事件通知、结果回写和规则执行审计

### Phase 7: Dynamic Orchestration Runtime
**Goal**: 把知识包、规则、模型和人工节点编排为可动态分流、自适应反馈的智能业务流程。
**Depends on**: Phase 6
**Requirements**: [ORC-01, ORC-02, ORC-03, ORC-04, ORC-05, ORC-06, NFR-05]
**Success Criteria** (what must be TRUE):
  1. OCR、规则筛查、模型评分、置信度评估、人工审核等能力可作为标准 Skills/API 被编排。
  2. 编排中枢可以基于场景知识包、图谱关系、权重和规则执行结果生成动态路径。
  3. 风险、异常、低置信度、is_ambiguous、高 legal_level 等信号会触发人机协同或专家终审。
  4. 执行结果、人工修正和驳回理由会作为反馈事件回流知识工程体系。
  5. 运行时具备事件流、实时计算、缓存、监控和效果波动预警能力。
**Plans**: 4 plans

Plans:
- [ ] 07-01: 封装 Skills/API 能力中台和编排输入契约
- [ ] 07-02: 实现编排中枢、路径决策和人机/专家升级机制
- [ ] 07-03: 集成 Flink/Kafka/Redis/规则引擎/监控运行支撑
- [ ] 07-04: 实现执行反馈、阈值调优信号和模型/规则效果监控

### Phase 8: Evaluation & Optimization Loop
**Goal**: 用指标、反馈、事件触发和回检工作台完成“触发 → 分析 → 修正 → 再评估”的准确性闭环。
**Depends on**: Phase 7
**Requirements**: [EVAL-01, EVAL-02, EVAL-03, EVAL-04, EVAL-05, EVAL-06]
**Success Criteria** (what must be TRUE):
  1. 系统可以展示知识质量、应用效果和业务价值三类指标。
  2. 用户负反馈、指标阈值异常、监管新规、制度修订和重大差错可以生成回检工单。
  3. 复核人员可以按场景展开知识包、查看图谱关系、定位根因并批量更新依赖规则。
  4. 修正生效后，系统可以复位异常指标并持续监控后续效果。
**Plans**: 3 plans

Plans:
- [ ] 08-01: 实现质量/效果/业务价值指标、日志采集和运营看板
- [ ] 08-02: 实现多源触发机制、回检工单和复核工作台
- [ ] 08-03: 实现批量修正、闭环验证、指标复位和持续监控

## Progress

**Execution Order:**
Phases execute in numeric order: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8

| Phase | Plans Complete | Status | Completed |
|-------|----------------|--------|-----------|
| 1. Knowledge Foundation & Contracts | 5/5 | Complete | 2026-05-12 |
| 2. Modeling Pipeline | 0/6 | Not started | - |
| 3. Scenario Graph & Knowledge Packages | 0/4 | Not started | - |
| 4. Conflict Governance & Review | 0/4 | Not started | - |
| 5. Knowledge Q&A Service | 0/4 | Not started | - |
| 6. Audit Authorization Rules | 0/4 | Not started | - |
| 7. Dynamic Orchestration Runtime | 0/4 | Not started | - |
| 8. Evaluation & Optimization Loop | 0/3 | Not started | - |
