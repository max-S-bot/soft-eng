#!/usr/bin/env bash

set -euo pipefail

col="$(awk -F '' '{print $1}' puzzle/columns.txt)"

echo ${col//"
"/""}