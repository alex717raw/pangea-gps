#!/usr/bin/env bash
set -euo pipefail

usage() {
  cat <<'EOF'
Usage: safe-app-inventory.sh /path/to/App.app

Print a read-only markdown inventory for a macOS, Catalyst, or iOS-on-Mac app bundle.
EOF
}

compact() {
  tr '\n' ' ' | sed -E 's/[[:space:]]+/ /g; s/^ //; s/ $//'
}

pick_plist() {
  local app_path="$1"

  if [[ -f "$app_path/Contents/Info.plist" ]]; then
    printf '%s\n' "$app_path/Contents/Info.plist"
    return 0
  fi

  if [[ -f "$app_path/Info.plist" ]]; then
    printf '%s\n' "$app_path/Info.plist"
    return 0
  fi

  return 1
}

read_plist_key() {
  local plist_path="$1"
  local key="$2"

  /usr/libexec/PlistBuddy -c "Print :$key" "$plist_path" 2>/dev/null | compact || true
}

pick_executable() {
  local app_path="$1"
  local plist_path="$2"
  local executable_name

  executable_name="$(read_plist_key "$plist_path" "CFBundleExecutable")"
  if [[ -z "$executable_name" ]]; then
    return 1
  fi

  if [[ -f "$app_path/Contents/MacOS/$executable_name" ]]; then
    printf '%s\n' "$app_path/Contents/MacOS/$executable_name"
    return 0
  fi

  if [[ -f "$app_path/$executable_name" ]]; then
    printf '%s\n' "$app_path/$executable_name"
    return 0
  fi

  return 1
}

pick_framework_dir() {
  local app_path="$1"

  if [[ -d "$app_path/Contents/Frameworks" ]]; then
    printf '%s\n' "$app_path/Contents/Frameworks"
    return 0
  fi

  if [[ -d "$app_path/Frameworks" ]]; then
    printf '%s\n' "$app_path/Frameworks"
    return 0
  fi

  return 1
}

print_bundle_metadata() {
  local label="$1"
  local app_path="$2"
  local plist_path="$3"
  local executable_path="${4:-}"

  echo "## $label"
  echo
  printf -- '- App path: `%s`\n' "$app_path"
  printf -- '- Plist path: `%s`\n' "$plist_path"
  if [[ -n "$executable_path" ]]; then
    printf -- '- Executable path: `%s`\n' "$executable_path"
  fi
  local value
  value="$(read_plist_key "$plist_path" "CFBundleIdentifier")"
  [[ -n "$value" ]] && printf -- '- CFBundleIdentifier: `%s`\n' "$value"
  value="$(read_plist_key "$plist_path" "CFBundleExecutable")"
  [[ -n "$value" ]] && printf -- '- CFBundleExecutable: `%s`\n' "$value"
  value="$(read_plist_key "$plist_path" "CFBundleShortVersionString")"
  [[ -n "$value" ]] && printf -- '- CFBundleShortVersionString: `%s`\n' "$value"
  value="$(read_plist_key "$plist_path" "CFBundleVersion")"
  [[ -n "$value" ]] && printf -- '- CFBundleVersion: `%s`\n' "$value"
  value="$(read_plist_key "$plist_path" "MinimumOSVersion")"
  [[ -n "$value" ]] && printf -- '- MinimumOSVersion: `%s`\n' "$value"
  value="$(read_plist_key "$plist_path" "LSMinimumSystemVersion")"
  [[ -n "$value" ]] && printf -- '- LSMinimumSystemVersion: `%s`\n' "$value"
  value="$(read_plist_key "$plist_path" "DTPlatformName")"
  [[ -n "$value" ]] && printf -- '- DTPlatformName: `%s`\n' "$value"
  value="$(read_plist_key "$plist_path" "CFBundleSupportedPlatforms")"
  [[ -n "$value" ]] && printf -- '- CFBundleSupportedPlatforms: `%s`\n' "$value"
  echo
}

if [[ $# -ne 1 || "${1:-}" == "-h" || "${1:-}" == "--help" ]]; then
  usage
  exit 0
fi

target_app="$1"
if [[ ! -d "$target_app" || "$target_app" != *.app ]]; then
  printf 'error: expected a path to an .app bundle\n' >&2
  exit 1
fi

target_app="$(cd "$target_app" && pwd -P)"
primary_app="$target_app"
wrapper_inner_app=""

if [[ -d "$target_app/Wrapper" ]]; then
  wrapper_inner_app="$(find "$target_app/Wrapper" -mindepth 1 -maxdepth 1 -type d -name '*.app' -print 2>/dev/null | head -n 1 || true)"
  if [[ -n "$wrapper_inner_app" ]]; then
    primary_app="$wrapper_inner_app"
  fi
fi

target_plist="$(pick_plist "$target_app" || true)"
primary_plist="$(pick_plist "$primary_app" || true)"

if [[ -z "$primary_plist" ]]; then
  printf 'error: could not find Info.plist in %s\n' "$primary_app" >&2
  exit 1
fi

target_executable=""
primary_executable=""
[[ -n "$target_plist" ]] && target_executable="$(pick_executable "$target_app" "$target_plist" || true)"
primary_executable="$(pick_executable "$primary_app" "$primary_plist" || true)"

echo "# Safe App Inventory"
echo
printf -- '- Generated: `%s`\n' "$(date '+%Y-%m-%d %H:%M:%S %Z')"
printf -- '- Requested target: `%s`\n' "$target_app"
if [[ -n "$wrapper_inner_app" ]]; then
  printf -- '- Wrapper detected: yes (`%s`)\n' "$wrapper_inner_app"
else
  echo "- Wrapper detected: no"
fi
echo

if [[ -n "$target_plist" ]]; then
  print_bundle_metadata "Target Bundle" "$target_app" "$target_plist" "$target_executable"
fi

if [[ "$primary_app" != "$target_app" ]]; then
  print_bundle_metadata "Primary Inspected Bundle" "$primary_app" "$primary_plist" "$primary_executable"
fi

if [[ -n "$primary_executable" ]]; then
  echo "## Executable"
  echo
  printf -- '- `file`: %s\n' "$(file "$primary_executable")"
  echo
fi

framework_dir="$(pick_framework_dir "$primary_app" || true)"
if [[ -n "$framework_dir" ]]; then
  echo "## Embedded Frameworks"
  echo
  printf -- '- Directory: `%s`\n' "$framework_dir"
  printf -- '- Count: `%s`\n' "$(find "$framework_dir" -mindepth 1 -maxdepth 1 \( -type d -o -type f \) | wc -l | awk '{print $1}')"
  find "$framework_dir" -mindepth 1 -maxdepth 1 \( -type d -o -type f \) -print 2>/dev/null | sort | head -n 40 | sed 's#^#- `#; s#$#`#'
  echo
fi

echo "## Code Signature"
echo
codesign -dvv "$primary_app" 2>&1 | awk '
  /^(Executable|Identifier|Format|CodeDirectory v|Authority|TeamIdentifier)=/ {
    print "- " $0
  }
' || true

entitlement_keys="$(
  codesign -d --entitlements - "$primary_app" 2>/dev/null \
    | grep -o '<key>[^<]*</key>' \
    | sed -E 's#</?key>##g' \
    | sort -u \
    | head -n 20 || true
)"
if [[ -n "$entitlement_keys" ]]; then
  echo "- Entitlement keys:"
  printf '%s\n' "$entitlement_keys" | sed 's#^#  - `#; s#$#`#'
fi
echo

echo "## Resource Hints"
echo
interesting_files="$(
  {
    find "$target_app" -type f -name 'package-list.json' -print 2>/dev/null
    find "$target_app" -type f \( -iname 'mapsources.json' -o -name 'Package.resolved' \) -print 2>/dev/null
    find "$target_app" -type f -path '*/Resources/*.json' -print 2>/dev/null | head -n 20
  } | sort -u | head -n 25
)"
if [[ -n "$interesting_files" ]]; then
  printf '%s\n' "$interesting_files" | sed 's#^#- `#; s#$#`#'
else
  echo "- No obvious JSON manifest or map/source resource was found in the initial pass."
fi
echo

if [[ -n "$primary_executable" ]]; then
  echo "## Linked Dylibs"
  echo
  otool -L "$primary_executable" | sed -n '2,40p' | sed 's#^#- `#; s#$#`#'
  echo
fi

echo "## Next Safe Steps"
echo
echo "- Inspect nearby containers, logs, caches, and preferences without launching the app."
echo "- Open any SQLite databases with \`sqlite3 -readonly\`."
echo "- Mark every conclusion as Confirmed, Likely, or Unconfirmed."
