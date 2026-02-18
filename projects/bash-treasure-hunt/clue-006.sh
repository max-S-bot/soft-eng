#!/usr/bin/env bash

set -euo pipefail

for file in puzzle/lots-of-files/*; do 
    if [ "$(cat "$file")" != "" ]; then
        cat "$file"
    fi
done

