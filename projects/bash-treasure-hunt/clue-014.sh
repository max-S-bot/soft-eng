#!/usr/bin/env bash

set -euo pipefail

file=""
max=0

check_dir() {
    local dir=$1
    local f
    for f in "$dir"/*; do 
        local s="$(du -b $f)"
        s="${s%"$f"}"
        if [ -f "$f" ]; then
            if [ "$s" -gt "$max" ]; then
                max="$s"
                file="$f"
            fi
        elif [ -d "$f" ]; then
            check_dir "$f"
        fi
    done
}

check_dir puzzle/sizes

cat "$file" | tail -n 1

