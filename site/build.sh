#!/usr/bin/env bash
set -euo pipefail
export LANG=C.UTF-8 LC_ALL=C.UTF-8
SITE="$(cd -- "$(dirname -- "$0")" && pwd)"
ROOT="${1:-$(dirname "$SITE")}"
OUTPUT="${2:-$SITE/build/site}"
ENGINE="${LINOTYPE_DIR:?Set LINOTYPE_DIR to Linotype checkout}"
THEME="${ASTRONIKA_DIR:?Set ASTRONIKA_DIR to Astronika checkout}/website/src/main"
CLASSES="$(mktemp -d)"
trap 'rm -rf -- "$CLASSES"' EXIT
mapfile -d '' SOURCES < <(find "$ENGINE/linotype/src/main/java" "$SITE/src" -name '*.java' -print0)
"${JAVA_HOME:+$JAVA_HOME/bin/}javac" --release 27 -encoding UTF-8 -d "$CLASSES" "${SOURCES[@]}" "$THEME/java/ru/astronika/website/BlueprintTheme.java" "$THEME/java/ru/astronika/website/TechnologyMap.java"
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -cp "$CLASSES" ru.astronika.website.Main "$ROOT" "$SITE" "$THEME/resources/assets" "$OUTPUT"
