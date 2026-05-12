# Phase 1 Environment Evidence

Generated: 2026-05-12T02:10:00+08:00

## java -version
```text
The operation couldn’t be completed. Unable to locate a Java Runtime.
Please visit http://www.java.com for information on installing Java.

```

## ./mvnw -version
```text
Maven Wrapper gap: system mvn is unavailable and wrapper jar is not vendored in this repository.
```

## docker info
```text
Client:
 Version:    29.2.1
 Context:    desktop-linux
 Debug Mode: false
 Plugins:
  agent: create or run AI agents (Docker Inc.)
    Version:  v1.29.0
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-agent
  ai: Docker AI Agent - Ask Gordon (Docker Inc.)
    Version:  v1.19.0
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-ai
  buildx: Docker Buildx (Docker Inc.)
    Version:  v0.32.1-desktop.1
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-buildx
  compose: Docker Compose (Docker Inc.)
    Version:  v5.1.0
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-compose
  debug: Get a shell into any image or container (Docker Inc.)
    Version:  0.0.47
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-debug
  desktop: Docker Desktop commands (Docker Inc.)
    Version:  v0.3.0
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-desktop
  dhi: CLI for managing Docker Hardened Images (Docker Inc.)
    Version:  v0.0.1
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-dhi
  extension: Manages Docker extensions (Docker Inc.)
    Version:  v0.2.31
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-extension
  init: Creates Docker-related starter files for your project (Docker Inc.)
    Version:  v1.4.0
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-init
  mcp: Docker MCP Plugin (Docker Inc.)
    Version:  v0.40.1
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-mcp
  model: Docker Model Runner (Docker Inc.)
    Version:  v1.1.5
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-model
  offload: Docker Offload (Docker Inc.)
    Version:  v0.5.70
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-offload
  pass: Docker Pass Secrets Manager Plugin (beta) (Docker Inc.)
    Version:  v0.0.24
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-pass
  sandbox: Docker Sandbox (Docker Inc.)
    Version:  v0.12.0
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-sandbox
  sbom: View the packaged-based Software Bill Of Materials (SBOM) for an image (Anchore Inc.)
    Version:  0.6.0
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-sbom
  scout: Docker Scout (Docker Inc.)
    Version:  v1.20.1
    Path:     /Users/yyhhl/.docker/cli-plugins/docker-scout

Server:
failed to connect to the docker API at unix:///Users/yyhhl/.docker/run/docker.sock; check if the path is correct and if the daemon is running: dial unix /Users/yyhhl/.docker/run/docker.sock: connect: no such file or directory
```

## psql --version
```text
sh: psql: command not found
```

## Gaps

- Java Runtime gap: `java -version` currently reports no Java Runtime.
- Maven Wrapper gap: `./mvnw -version` cannot run until Java is installed; this repository includes a wrapper entrypoint and wrapper properties.
- Docker gap: `docker info` currently cannot reach a Docker daemon.
- PostgreSQL client gap: `psql --version` command is unavailable.

## Phase 1 verification caveat

Generated: 2026-05-12T02:58:00+08:00

Focused contract commands requested:

```text
./mvnw test -Dtest='KnowledgeSourceContractTest,KnowledgeAtomCoreValidationTest,KnowledgeTypeCatalogTest,ProcessHierarchyContractTest,ScenarioTagAnchorTest,TraceabilityContractTest,LegalLevelAuthorizationPolicyTest,AuditAttributionContractTest'
```

Full suite command requested:

```text
./mvnw verify
```

Static checks passed while Java is unavailable:

- PASS: test -f src/test/resources/fixtures/phase1/README.md
- PASS: grep -q "CREATE TABLE knowledge_source" src/main/resources/db/migration/V001__knowledge_source_and_atom_core.sql
- PASS: grep -q "CREATE TABLE atom_core_contract" src/main/resources/db/migration/V001__knowledge_source_and_atom_core.sql
- PASS: grep -q "CREATE TABLE knowledge_type_catalog" src/main/resources/db/migration/V002__type_catalog_process_and_scenario.sql
- PASS: grep -q "CREATE TABLE process_node" src/main/resources/db/migration/V002__type_catalog_process_and_scenario.sql
- PASS: grep -q "CREATE TABLE scenario_tag" src/main/resources/db/migration/V002__type_catalog_process_and_scenario.sql
- PASS: grep -q "CREATE TABLE knowledge_atom_version" src/main/resources/db/migration/V003__traceability_governance_and_atom_version.sql
- PASS: grep -q "CREATE TABLE audit_event" src/main/resources/db/migration/V003__traceability_governance_and_atom_version.sql

Migration caveat: Docker/PostgreSQL are unavailable in this runtime, so Flyway/Testcontainers execution is pending a working local database runtime. Static migration checks passed for V001, V002, and V003.
