---
name: safe-app-reverse-engineering
description: Read-only reverse engineering and stack discovery for installed macOS, iOS-on-Mac, and Catalyst apps. Use when Codex must inspect a local .app bundle and nearby runtime/container artifacts to identify frameworks, UI or map stack, networking, storage, logs, SQLite databases, dynamic assets, architecture, or when the user asks to исследовать приложение, понять стек, сделать реинжиниринг, inspect bundle internals, or produce an evidence-backed stack matrix without modifying, deleting, or breaking anything.
---

# Safe App Reverse Engineering

Inspect installed apps as evidence, not as a workspace. Build an evidence-backed stack report from local artifacts while keeping the target unchanged.

## Non-Negotiable Safety Rules

- Stay read-only by default. Never delete, move, patch, re-sign, chmod, chown, quarantine-toggle, or clean anything inside the app bundle or its containers.
- Do not launch, quit, automate, attach a debugger to, or otherwise influence the app unless the user explicitly asks for that risk. Prefer existing logs, caches, containers, and already-running processes over active interaction.
- Do not use `sudo`, `defaults write`, `rm`, `mv`, `codesign`, `install_name_tool`, `xattr -d`, or any SQLite write command.
- Open SQLite only in read-only mode: `sqlite3 -readonly <db>` or `sqlite3 'file:<db>?mode=ro'`.
- If a workflow truly needs a copied artifact, copy it to a neutral temp directory and inspect the copy. Never mutate the original.
- If a requested step could change app state, say so plainly and ask first.

Read [references/safety-checklist.md](references/safety-checklist.md) before any runtime-heavy step or whenever the task starts drifting beyond inspection.

## Workflow

### Thread Discipline

- Keep the investigation deterministic inside one thread. Do not branch into multiple competing flows or ask the user to guess the next step.
- Alternate in a strict loop: `agent-only terminal work -> one explicit user action in the app -> post-action inspection -> synthesis -> next explicit user action`.
- Before asking the user to touch the app, exhaust the read-only terminal work that can still narrow the search space.
- Ask for exactly one concrete in-app action at a time. Name the screen, control, and expected visible outcome.
- After the user reports the action is done, immediately collect the post-action delta before asking for anything else.
- If the result is ambiguous, tighten the next request instead of asking a broad exploratory question.

### 1. Resolve the target

- Identify the installed `.app` path.
- Determine whether it is a native macOS app, a Catalyst app, or an iOS-on-Mac wrapper with an inner `Wrapper/*.app`.
- Run `scripts/safe-app-inventory.sh <path-to-app>` first and use its output as the baseline bundle profile.
- If the user already has notes or a prior report, read those before expanding the investigation.

### 2. Build the bundle baseline

- Inspect only what is already on disk: `Info.plist`, entitlements, executable type, frameworks, manifests such as `package-list.json`, style/config JSON, embedded plist files, and obvious resources.
- Use focused read-only commands: `plutil`, `codesign -d`, `file`, `otool -L`, `ls`, `find`, `rg`, `mdls`, and `strings` with narrow patterns.
- Separate direct evidence from inference. A linked framework is confirmed; a guessed backend framework is only likely unless another artifact proves it.

### 3. Expand to runtime artifacts without mutating state

- Search for related artifacts in `~/Library/Containers`, `~/Library/Group Containers`, `~/Library/Application Support`, `~/Library/Caches`, `~/Library/Logs`, and `~/Library/Preferences`.
- If the app is already running, inspect `ps`, `lsof -p`, open localhost ports, and recent logs.
- When the user can reproduce a flow manually, prefer a runtime-delta pass: ask them to trigger the feature, then inspect only artifacts changed in the last few minutes with `find ... -mmin`, fresh log lines, live sockets, and newly opened files. This is especially effective for routing, navigation, recording, download, sync, and paywall flows.
- If the app is not running, do not open it just to gather more evidence unless the user explicitly accepts that state change.
- Treat local endpoints as app internals. Query them only when they are already exposed by a running app, and prefer `GET` over methods the app may not support.
- Do not attribute a localhost port to the target app until you confirm the owning process with `lsof -iTCP:<port>`. A visible loopback connection may belong to a shared system or user proxy rather than the app itself.

### 4. Run the cooperative investigation loop

#### Phase A. Agent-only baseline

- Complete every safe terminal-side step that does not require changing app state first.
- Capture a baseline snapshot of the current state: running processes, open files, listening localhost ports, recent logs, recently modified container files, and key read-only database facts.
- Record the exact clock time of the baseline. Later comparisons should use this timestamp, not vague phrases like "recently".
- Summarize what is already known and what still requires user interaction.

#### Phase B. Single explicit user action

- Ask the user for one action only, with a deterministic format:
  `Open <screen> -> tap <control> -> wait <N> seconds -> stop.`
- State exactly what the user should not do during that step, if extra actions would contaminate the delta.
- Prefer actions that isolate one subsystem at a time: open route planner, start navigation, begin track recording, stop track recording, open downloads, log in, log out.
- Do not stack multiple in-app actions into one request unless the product UI makes them inseparable.

#### Phase C. Immediate post-action collection

- As soon as the user confirms the action, collect the delta in the same thread before proposing the next action.
- Re-run the same families of commands used for the baseline so the comparison stays deterministic: `find ... -mmin`, `lsof -p`, per-port `lsof -i`, filtered `log show`, read-only SQLite queries, file headers with `xxd` where needed, and cache metadata checks.
- Compare `before` and `after` explicitly: new files, changed sizes, new sockets, new domains, new log markers, new open descriptors, changed cache rows.
- Separate direct consequences of the requested user action from unrelated background noise such as telemetry flushes, widget refreshes, or proxy churn.

#### Phase D. Decide the next step

- If the delta answered the question, synthesize it immediately and stop asking for more actions.
- If the delta is partial, state what remains unresolved and ask for the next single action that best disambiguates it.
- If the app produced no useful delta, say so plainly and choose a narrower or more forceful next action rather than repeating the same step vaguely.

### 5. Inspect data stores and dynamic assets

- Query databases read-only and summarize schema, key tables, and what each store appears to contain.
- Compare bundled assets with live-downloaded copies when both exist. Configuration drift is often as important as the app version.
- Look for map styles, sprites, glyphs, PMTiles, caches, telemetry configs, sync markers, and route or search hints when relevant.
- For feature-specific runtime evidence, inspect open descriptors with targeted `lsof -p` filters and correlate them with recently modified files. This helps separate renderer/cache activity from navigation, recording, sync, or search state.
- If the app writes opaque binary artifacts such as temporary tracks or navigation state, inspect the header and first bytes with `xxd` before inferring the format. A stable magic value is stronger evidence than a guessed filename suffix.
- Validate cache databases before drawing conclusions. For example, a present `tileCache.db` may still be inactive or empty, while the real hot path lives in adjacent `.cache` files or other stores.
- Inspect URL cache metadata, HTTP storage SQLite files, and alt-service records when direct remote hosts are hidden behind a proxy. These often reveal which domains are actually in play even when packet destinations do not.
- For UI and interaction questions, separate the renderer layer, the UI framework, and the app's wrapper or controller layer.

### 6. Synthesize findings

- Produce three buckets: `Confirmed`, `Likely`, and `Unconfirmed`.
- Record exact dates, absolute paths, the evidence source, a confidence level, and why each finding matters for engineering or debugging.
- Prefer matrices and short narrative summaries over raw dumps.

### 7. Deliver the report

- Give a short narrative summary first.
- When the user wants a saved document, start from [assets/stack-matrix-template.md](assets/stack-matrix-template.md).
- Write the report in the user's language, but keep product names, paths, symbols, domains, and framework names literal.
- End with a safety note stating that the investigation was read-only and list any actions you intentionally did not take.

## Useful Patterns

- Use the report shape from `GOAT_MAPS_STACK_MATRIX.md` as the target: findings, evidence, confidence, and engineering impact.
- Mirror the Goat Maps investigation flow: bundle facts first, then runtime artifacts, then storage, then network clues, then synthesis.
- For guided live investigations, work in deltas: baseline the running process, have the user trigger one concrete flow, then collect `nettop`, `lsof -p`, `find -mmin`, filtered `log show`, and read-only SQLite snapshots immediately afterward.
- Use a fixed loop for cooperative sessions:
  `1. baseline -> 2. one user action -> 3. immediate delta collection -> 4. conclusion or next action`.
- Phrase in-app requests as deterministic mini-protocols, not conversational suggestions.
- Reuse the same command families before and after the user action so the delta is attributable and comparable.
- On map and navigation apps, explicitly separate four buckets: renderer, UI wrapper, live map caches, and feature-specific runtime artifacts such as route state, navigation state, or track recording files.
- Treat widget refreshes, notification churn, and repeated search updates in logs as behavioral evidence. They can confirm that a recording or navigation flow is active even when the primary data format is opaque.
- When a loopback proxy is present, correlate process sockets, cache metadata, and per-port ownership before inferring backend topology.
- For map-heavy apps, explicitly answer which layer owns gestures, camera, rendering, overlays, and any SwiftUI or UIKit bridge.
- For general apps, explicitly answer distribution model, UI stack, data model, sync/auth, telemetry, offline/cache behavior, and risky or fragile subsystems.

## Resources

- `scripts/safe-app-inventory.sh`: baseline read-only bundle inventory for a `.app`.
- [references/safety-checklist.md](references/safety-checklist.md): allowed, ask-first, and forbidden operations.
- [assets/stack-matrix-template.md](assets/stack-matrix-template.md): markdown template for a full saved report.
