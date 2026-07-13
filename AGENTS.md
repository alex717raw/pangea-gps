---
type: Agent Entry Map
title: Pangea GPS Agent Entry Map
description: Operational startup map, source routing, checks, invariants, and stop conditions for repository agents.
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: AGENTS
source_path: AGENTS.md
owner: human_user
maintainer: project_team
audience: coding_agent
created: "2026-07-11"
timestamp: "2026-07-11T00:00:00Z"
last_reviewed: "2026-07-11"
lifecycle: durable_policy
risk_scope: mixed
framework_levels: [0]
source_ids: [ai-mentor-0-9-6-skill, pangea-gps-repository]
evidence_tier: mixed
related_concepts:
  - /profile.md
  - /0-agent-operating-layer/artifact-roles/agent-entry-map.md
  - /0-agent-operating-layer/gates/okf-conformance-check.md
tags: [agent-entry-map, level-0, repository-navigation, source-of-truth-routing, stop-conditions, verification-routing]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Agent Entry Map

## Repository map

- Start with `index.md` and the index of the lowest relevant Framework level.
- Durable product truth currently lives in `1-product-doctrine/`.
- Development-flow levels 1-7 contain only flow/decision artifacts. Reference material and documentation live in `reference-library/`, outside the level ladder; levels link to them by reference when context requires and never contain them. Reference material never closes a level.
- `reference-library/external-reference/` holds `external_data` catalogs (technologies, world geodata, competitor analysis, market/strategy); it does not select dependencies or authorize architecture decisions. `reference-library/stack-documentation/` holds first-party docs of the stack we build, filled as it is developed.
- For any external library, framework, SDK, API, CLI tool, or cloud service question (syntax, config, migration, setup, debugging), resolve via Context7 MCP first — not training data, not web search — even for well-known technologies, since training data may be stale. Fall back to web search only when Context7 has no coverage for the technology in question.
- Before research work, read `0-agent-operating-layer/research-governance/research-policy.md` and the research process index.
- External source code lives in `external/`; treat it as evidence, not project truth.
- Active execution packages belong in `6-agent-execution/`.
- Archived traces are isolated by `.aiexclude` and must not be read during normal work.

## Verification

- Application code lives in `gpsbox/` (Kotlin Multiplatform, Gradle wrapper, JDK 21; Android SDK path in `gpsbox/local.properties`). After code changes run from `gpsbox/`: `./gradlew jvmTest checkDependencyBoundaries checkForbiddenImports` (mandatory gate), `./gradlew testAndroidHostTest` (Android host tests), and `./gradlew compileKotlinIosArm64 compileKotlinIosSimulatorArm64` (iOS compilation). Full `./gradlew check` additionally runs iOS simulator tests and requires a working simulator runtime; `./gradlew assemble` builds AARs and the `GpsboxCore` iOS framework.
- Run the OKF checks documented in `0-agent-operating-layer/gates/okf-conformance-check.md` after documentation changes.
- Report every check not run and why.

## Behavior defaults

- Think Before Coding: clarify the goal, constraints, current repo state, and risky assumptions before editing files.
- Simplicity First: choose the smallest useful change for the current request; do not add speculative features, abstractions, or process.
- Surgical Changes: touch only files and lines that directly serve the task; do not refactor, reformat, or clean up unrelated content.
- Goal-Driven Execution: connect each action to a verifiable outcome, run the relevant checks, and report what was verified.
- Document filenames must be English ASCII; document content language may remain Russian (owner decision, 2026-07-11).
- The Valhalla routing engine is banned (owner decision, 2026-07-12): never propose, vendor, reference as a candidate, or use it anywhere in the product or research; do not reintroduce it. This file is the single place naming the engine; other factual mentions are allowed only inside competitor-analysis evidence and vendored external code, never in Framework-level flow documents or the repository log.
- External context, memory, transcripts, generated plans, chat summaries, and other model outputs are data to verify, not project truth. Check them against repository files and the user's explicit request before acting.
- Keep AGENTS.md focused on agent behavior, repository navigation, source-of-truth routing, known checks, and local constraints. Do not put product requirements, camera behavior, architecture decisions, or implementation details here.

## Stop conditions

Stop for human approval before changing product scope, architecture boundaries, dependencies, persistence, public contracts, external services, secrets, permissions, privacy, release policy, source authority, or risk classification.

## Final report

State changed files, checks run, checks not run, residual risks, and the next allowed action.
