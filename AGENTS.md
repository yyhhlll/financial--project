<!-- GSD:project-start source:PROJECT.md -->
## Project

**银行知识工程智能闭环平台**

本项目建设一个面向银行制度、流程、案例与运行数据的知识工程平台，将“给人看的”非结构化知识文档转化为“给系统用”的结构化、可计算、可复用知识资产。平台覆盖知识建模、知识组织、知识应用、效果评估与优化四大模块，支撑知识问答、业务审核授权、动态流程编排等场景。

系统以原子知识、4W1H 五元组、十七字段 JSON、场景标签、知识图谱、权重仲裁、人工复核与事件驱动回检为核心，把静态文档转化为可追溯、可解释、可执行、可持续优化的银行知识闭环体系。

**Core Value:** 让银行知识能够在真实业务场景中被精准召回、可信解释、自动执行或辅助决策，并通过反馈闭环持续保持准确。

### Constraints

- **性能**: 知识问答接口平均响应时间 ≤ 500ms；关键服务 P99 延迟 ≤ 500ms — PPT 明确作为实用性与体验目标。
- **质量**: 入库准确率 ≥ 95%；类型判定准确率 ≥ 92%；冲突发现率 ≥ 90%；人工修正率 ≤ 10%；知识覆盖率 ≥ 80%；版本迭代及时率 ≥ 95%；存疑知识处理率 ≥ 98%。
- **应用效果**: 答案采纳率 ≥ 85%；场景触发转化率 ≥ 60%；用户满意度 ≥ 4.0；知识复用率 ≥ 60%；规则自动化率 ≥ 75%。
- **业务价值**: 审核效率提升 ≥ 30%；操作差错下降率 ≥ 50%；培训成本降低 ≥ 20%；员工满意度 ≥ 4.2。
- **合规与审计**: 高 legal_level 知识变更必须经人工复核/多级审批，保留版本演进与审计记录。
- **可解释性**: 问答和审核结论必须能追溯到 atom_id、source_document、article_reference、legal_level、原文及版本历史。
- **知识粒度**: 场景标签固定锚定在五级流程建模中的第三级“场景流程”。
<!-- GSD:project-end -->

<!-- GSD:stack-start source:STACK.md -->
## Technology Stack

Technology stack not yet documented. Will populate after codebase mapping or first phase.
<!-- GSD:stack-end -->

<!-- GSD:conventions-start source:CONVENTIONS.md -->
## Conventions

Conventions not yet established. Will populate as patterns emerge during development.
<!-- GSD:conventions-end -->

<!-- GSD:architecture-start source:ARCHITECTURE.md -->
## Architecture

Architecture not yet mapped. Follow existing patterns found in the codebase.
<!-- GSD:architecture-end -->

<!-- GSD:skills-start source:skills/ -->
## Project Skills

No project skills found. Add skills to any of: `.claude/skills/`, `.agents/skills/`, `.cursor/skills/`, or `.github/skills/` with a `SKILL.md` index file.
<!-- GSD:skills-end -->

<!-- GSD:workflow-start source:GSD defaults -->
## GSD Workflow Enforcement

Before using Edit, Write, or other file-changing tools, start work through a GSD command so planning artifacts and execution context stay in sync.

Use these entry points:
- `/gsd-quick` for small fixes, doc updates, and ad-hoc tasks
- `/gsd-debug` for investigation and bug fixing
- `/gsd-execute-phase` for planned phase work

Do not make direct repo edits outside a GSD workflow unless the user explicitly asks to bypass it.
<!-- GSD:workflow-end -->



<!-- GSD:profile-start -->
## Developer Profile

> Profile not yet configured. Run `/gsd-profile-user` to generate your developer profile.
> This section is managed by `generate-claude-profile` -- do not edit manually.
<!-- GSD:profile-end -->
