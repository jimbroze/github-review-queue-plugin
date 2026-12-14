#!/usr/bin/env bash
set -euo pipefail

jq -c '
  def text: if type == "string" then . else map(.text? // "") | join(" ") end;
  (
    [.[] | select(.type == "user") | .message.content[]? | select(.type? == "tool_result")]
    | map({key: .tool_use_id, value: (.content | text)})
    | from_entries
  ) as $reasons
  | .[]
  | select(.type == "result")
  | .permission_denials[]?
  | [.tool_name, (.tool_input | .command // .file_path // "" | .[0:300]), ($reasons[.tool_use_id] // "" | .[0:300])]
' "$1"
