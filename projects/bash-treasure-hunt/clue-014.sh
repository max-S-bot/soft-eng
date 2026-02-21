#!/usr/bin/env bash

set -euo pipefail
shopt -s globstar

file=""
max=0

for f in puzzle/sizes/**/*; do 
    if [ ! -f "$f" ]; then continue; fi
    s="$(du -b "$f" | cut -f1)"
    if [ "$s" -gt "$max" ]; then
        max="$s"
        file="$f"
    fi
done

cat "$file" | tail -n 1

