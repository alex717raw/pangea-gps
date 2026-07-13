---
type: OKF Profile
title: Pangea GPS OKF Profile
description: OKF knowledge profile for the level-oriented Pangea GPS repository.
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-project-okf-v1
profile_version: "1.0.0"
concept_id: profile
source_path: profile.md
owner: human_user
maintainer: project_team
audience: coding_agent
created: "2026-07-10"
timestamp: "2026-07-11T00:00:00Z"
last_reviewed: "2026-07-11"
lifecycle: durable_policy
risk_scope: mixed
framework_levels: [0, 6, 7]
source_ids: [project-agent-entry-map]
evidence_tier: not_applicable
related_concepts:
  - /AGENTS.md
  - /0-agent-operating-layer/artifact-roles/agent-entry-map.md
  - /0-agent-operating-layer/gates/okf-conformance-check.md
tags: [project-okf, level-oriented-structure, source-of-truth, repository-knowledge, agent-context]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Scope

Defines the OKF structure and Framework level routing for the Pangea GPS repository.

# Authority model

Stable project documents define durable truth. Level indexes provide navigation and closure status. Active packages apply only to their current task. Archived traces and external evidence are not live project truth.

Development-flow levels 1-7 hold only flow/decision artifacts. Reference material and documentation live in `reference-library/`, outside the level ladder: `external-reference/` (`external_data`, non-authoritative catalogs) and `stack-documentation/` (first-party `stable` docs of the built stack). Levels link to these by reference; reference material never closes a level.

# Bundle root

`./` is the main OKF bundle root. Reference and technical/geodata/competitor evidence is consolidated under `reference-library/`, outside Levels 1-7. Research rules and templates remain at Level 0 under `research-governance/`. The residual `research/` directory contains only protected legacy repository metadata and historical material; it is excluded from live context.

# Concept types

Profile, Artifact Role, Mechanical Gate, Research Policy, Research Template, Research Evidence, Archived Trace.

# Repair policy

The AI Mentor OKF guardian repair policy applies.

# Verification commands

Run the strict OKF linter and index check documented in `0-agent-operating-layer/gates/okf-conformance-check.md`.
