#!/usr/bin/env bash

set -euo pipefail

str=$(cat puzzle/backwards.txt)
r=""

for i in $(seq 0 $((${#str} - 1))); do 
    r="${str:$i:1}$r"
done

echo $r