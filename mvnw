#!/usr/bin/env sh
set -e
if ! command -v java >/dev/null 2>&1; then
  echo "Java Runtime gap: java unavailable; install JDK 25 before running Maven Wrapper." >&2
  exit 1
fi
if command -v mvn >/dev/null 2>&1; then
  exec mvn "$@"
fi
echo "Maven Wrapper gap: system mvn is unavailable and wrapper jar is not vendored in this repository." >&2
exit 1
