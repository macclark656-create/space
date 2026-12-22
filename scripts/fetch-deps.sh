#!/usr/bin/env bash
# Download and verify the exact compile-time jars from the pack index.
set -euo pipefail
mkdir -p libs
while IFS=$'\t' read -r name url sha; do
  [ -z "$name" ] && continue
  out="libs/$name"
  if [ -f "$out" ] && printf '%s  %s\n' "$sha" "$out" | sha512sum -c - >/dev/null 2>&1; then
    echo "ok $name"
    continue
  fi
  tmp="$out.part"
  rm -f "$tmp"
  curl --fail --location --silent --show-error --retry 5 --retry-delay 2 --connect-timeout 30 "$url" -o "$tmp"
  printf '%s  %s\n' "$sha" "$tmp" | sha512sum -c - >/dev/null || { echo "HASH MISMATCH: $name"; rm -f "$tmp"; exit 1; }
  mv "$tmp" "$out"
  echo "ok $name"
done < deps.tsv
