#!/usr/bin/env bash
set -euo pipefail
export LANG=C.UTF-8 LC_ALL=C.UTF-8
SITE="$(cd -- "$(dirname -- "$0")" && pwd)"
ROOT="${1:-$(dirname "$SITE")}"
OUTPUT="${2:-$SITE/build/site}"
ENGINE="${LINOTYPE_DIR:?Set LINOTYPE_DIR to Linotype checkout}"
THEME="$SITE/assets"
CLASSES="$(mktemp -d)"
trap 'rm -rf -- "$CLASSES"' EXIT
mapfile -d '' SOURCES < <(find "$ENGINE/core/src/main/java" "$ENGINE/linotype/src/main/java" "$SITE/src" -name '*.java' ! -name ProjectCodec.java -print0)
"${JAVA_HOME:+$JAVA_HOME/bin/}javac" --release 27 -encoding UTF-8 -d "$CLASSES" "${SOURCES[@]}"
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -cp "$CLASSES" ru.astronika.website.Main "$ROOT" "$SITE" "$THEME" "$OUTPUT"
