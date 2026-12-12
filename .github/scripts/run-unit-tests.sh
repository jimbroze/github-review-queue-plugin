#!/usr/bin/env bash
# Runs the unit tests and writes passed=true or passed=false to $GITHUB_OUTPUT.
# When they fail, writes the failing tests and their messages to the file given as $1, at most MAX_FAILURES_BYTES.
set -uo pipefail

failures_file=$1
readonly MAX_FAILURES_BYTES=20000
gradle_log=$(mktemp)

rm -rf build/test-results/test
./gradlew test --continue 2>&1 | tee "$gradle_log"
gradle_status=${PIPESTATUS[0]}

if [ "$gradle_status" -eq 0 ]; then
  echo "passed=true" >> "$GITHUB_OUTPUT"
  exit 0
fi

failures=$(python3 -I "$(dirname "$0")/summarize-test-failures.py" build/test-results/test)
if [ -z "$failures" ]; then
  compile_errors=$(grep -E '^e: ' "$gradle_log")
  failures=${compile_errors:-$(tail -n 80 "$gradle_log")}
fi
printf '%s\n' "$failures" | head -c "$MAX_FAILURES_BYTES" > "$failures_file"
if [ "${#failures}" -gt "$MAX_FAILURES_BYTES" ]; then
  printf '\n[truncated]\n' >> "$failures_file"
fi
echo "passed=false" >> "$GITHUB_OUTPUT"
