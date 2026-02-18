#!/usr/bin/env bash

set -euo pipefail

str=""
awk -F '' '{print $1}' puzzle/columns.txt > 11

for i in $(seq 1 $(cat 11 | wc -l)); do
    str="$str$(sed -n "$i"p 11)"
done

rm 11

echo "$str"
