# Safety Checklist

Read this before any step that goes beyond simple file listing.

## Allowed by default

- Read plist files with `plutil -p` or `/usr/libexec/PlistBuddy`.
- Inspect binaries with `file`, `otool -L`, `codesign -d`, `strings`, `nm`, and `mdls`.
- Search the filesystem with `ls`, `find`, and `rg`.
- Query databases only in read-only mode with `sqlite3 -readonly`.
- Read existing logs with `log show`, plain-text log files, `ps`, and `lsof -p`.
- Query `localhost` or `127.0.0.1` endpoints only when the app already exposed them and the request stays read-only.
- Copy a file out to a temp directory only when a tool requires a separate copy for inspection. Never write anything back.

## Ask first

- Launching the app, quitting it, relaunching it, or sending AppleScript or UI automation events.
- Attaching `lldb`, Frida, packet capture, a TLS proxy, or any other live instrumentation.
- Running commands that can trigger sync, login refresh, downloads, migrations, purchases, or permission prompts.
- Inspecting obviously sensitive user content that is not needed to answer the user's question.
- Keeping a long-running `log stream` or any other observer attached to a live process.

## Never do inside this skill

- `rm`, `mv`, cleanup scripts, cache purges, or any destructive maintenance.
- `defaults write`, `plutil -replace`, `xattr -d`, `chmod`, `chown`, `chgrp`, or `codesign`.
- `install_name_tool`, `spctl --add`, `csrutil`, or any signature or trust manipulation.
- SQLite writes, `VACUUM`, `REINDEX`, `PRAGMA journal_mode`, or any migration-style command.
- Editing files inside `/Applications`, inside the app bundle, or inside the app's containers.
- `sudo` or anything else that escalates privileges.

## Evidence discipline

- Prefer a smaller set of strong proofs over a large dump of weak clues.
- Mark each statement as `Confirmed`, `Likely`, or `Unconfirmed`.
- Include exact paths and dates for anything time-sensitive.
- Say when a conclusion depends on the app already being open or on stale cached artifacts.
