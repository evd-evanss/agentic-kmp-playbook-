#!/usr/bin/env bash
set -euo pipefail

echo "[verify] repository artifacts"
test -f CONSTITUTION.md
test -f AGENTS.md
test -d specs

echo "[verify] commonMain must not import Android APIs"
if grep -R --line-number --include='*.kt' '^import android\.' sample/shared/src/commonMain 2>/dev/null; then
  echo "ERROR: Android import found in commonMain" >&2
  exit 1
fi

echo "[verify] commonMain must not import Apple platform APIs"
if grep -R --line-number --include='*.kt' '^import platform\.' sample/shared/src/commonMain 2>/dev/null; then
  echo "ERROR: Apple platform import found in commonMain" >&2
  exit 1
fi

if [[ -x ./gradlew ]]; then
  echo "[verify] Gradle checks"
  ./gradlew check
else
  echo "[verify] gradlew not present in this educational scaffold; structural checks completed"
fi
