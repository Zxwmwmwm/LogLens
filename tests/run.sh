#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp=$(mktemp -d);trap 'rm -rf "$tmp"' EXIT
javac -encoding UTF-8 -d "$tmp" src/LogSelection.java tests/LogSelectionTest.java
java -cp "$tmp" loglens.LogSelectionTest
python3 tests/invariants.py
