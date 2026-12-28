#!/usr/bin/env bash
set -uo pipefail

log_file="${TMPDIR:-/tmp}/pkl-kotlin-explicit-api-repro.log"

set +e
./gradlew clean compileKotlin --console=plain 2>&1 | tee "$log_file"
gradle_status=${PIPESTATUS[0]}
set -e

if [[ "$gradle_status" -eq 0 ]]; then
    echo "ERROR: compilation unexpectedly succeeded; the reproduction no longer reproduces the issue." >&2
    exit 1
fi

if ! grep -Fq "explicit API mode" "$log_file"; then
    echo "ERROR: Gradle failed, but the expected Kotlin explicit API diagnostic was not found." >&2
    exit 1
fi

echo "Verified: the official Pkl Kotlin generator output fails Kotlin explicit API checks as expected."
