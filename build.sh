#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

mkdir -p out/classes out/lib
mapfile -t sources < <(find src -type f -name '*.java' | sort)

javac -d out/classes "${sources[@]}"
jar --create --file out/lib/a3dt.jar -C out/classes .
echo "Created out/lib/a3dt.jar"
