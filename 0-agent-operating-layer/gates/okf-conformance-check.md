---
type: Mechanical Gate
title: OKF Conformance Check
description: Gate that ensures OKF conformance for the project bundle.
status: stable
authority: stable_contract
okf_version: "0.1-draft"
profile_id: ai-mentor-okf-guardian-v1
profile_version: "1.0.0"
concept_id: 0-agent-operating-layer/gates/okf-conformance-check
source_path: 0-agent-operating-layer/gates/okf-conformance-check.md
owner: human_user
maintainer: ai_mentor_skill
audience: coding_agent
created: "2026-07-10"
timestamp: "2026-07-10T00:00:00Z"
last_reviewed: "2026-07-10"
lifecycle: durable_policy
risk_scope: low
framework_levels: [0, 6, 7]
source_ids: [ai-mentor-0-9-6-skill, okf-conformance-rules]
evidence_tier: not_applicable
related_concepts:
  - /profile.md
  - /AGENTS.md
tags: [mechanical-gate, okf-validation, workflow-area]
optional_fields_policy: fill_maximum_available_values
empty_field_policy: use_not_applicable_or_unknown_with_reason_never_silent_blank
verification_status: required
---

# Rule
All concept files must pass the strict OKF profile validation.

# Command
`python3 /Users/admin/.codex/skills/ai-mentor-0-9-6/scripts/okf_lint.py --bundle . --strict`

# Failure message and fix guidance
Treat every finding as unresolved. Apply only repairs allowed by the AI Mentor OKF repair policy; request human approval for authority, status, risk, architecture, product, release, archive, or source-precedence changes.

# Scope and exceptions
Applies to the root Pangea GPS OKF bundle. `.aiexclude` removes protected legacy research metadata, vendored external code, reusable skill packages, and archived traces from the live OKF scan. Integrated research evidence under Levels 2 and 5 remains in scope.
