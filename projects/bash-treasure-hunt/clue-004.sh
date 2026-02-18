#!/usr/bin/env bash

set -euo pipefail



sha="$(cat puzzle/lines-sha.txt)"

for i in $(seq 1 $(cat puzzle/lines.txt | wc -l)); do
    if [ "$(sed -n "$i"p  puzzle/lines.txt | sha256sum)" = "$sha  -" ]; then 
        sed -n "$i"p  puzzle/lines.txt
        break
    fi
done
