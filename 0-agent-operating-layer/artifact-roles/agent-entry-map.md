---
type: Artifact Role
title: Agent Entry Map Role
description: Defines the requirements and constraints for the entry map for AI agents.
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-okf-guardian-v1
profile_version: "1.0.0"
concept_id: 0-agent-operating-layer/artifact-roles/agent-entry-map
source_path: 0-agent-operating-layer/artifact-roles/agent-entry-map.md
owner: human_user
maintainer: ai_mentor_skill
audience: mentor_agent
created: "2026-07-10"
timestamp: "2026-07-10T00:00:00Z"
last_reviewed: "2026-07-10"
lifecycle: durable_policy
risk_scope: mixed
framework_levels: [0, 7]
source_ids: [ai-mentor-0-9-6-skill, project-agent-entry-map]
evidence_tier: not_applicable
related_concepts:
  - /AGENTS.md
tags: [artifact-role, agent-entry-map, source-of-truth]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Purpose
Guides AI agents upon entry to the repository.

# Source and authority
Established during OKF bootstrap.

# Rules or meaning
The concrete repository entry map is `AGENTS.md`. It must stay short, operational, English-language, and limited to agent behavior, repository navigation, source-of-truth routing, checks, invariants, and stop conditions.

# Links
`/AGENTS.md`

# Verification
Must be checked during OKF conformance validation.
