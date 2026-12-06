#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

mkdir -p out/test-classes
mapfile -t sources < <(find src test -type f -name '*.java' | sort)

javac -d out/test-classes "${sources[@]}"
java -ea -cp out/test-classes org.jreksahrip.a3dt.TestRunner
