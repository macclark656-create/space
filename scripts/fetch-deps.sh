#!/usr/bin/env bash
# Downloads the exact compile-time jars from your pack (URLs + sha512 come from the .mrpack index).
set -euo pipefail
mkdir -p libs
while IFS=$'\t' read -r name url sha; do
  [ -z "$name" ] && continue
  out="libs/$name"
  if [ ! -f "$out" ]; then curl -fsSL "$url" -o "$out"; fi
  echo "$sha  $out" | sha512sum -c - >/dev/null || { echo "HASH MISMATCH: $name"; exit 1; }
  echo "ok $name"
done < deps.tsv
