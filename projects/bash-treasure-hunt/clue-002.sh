#!/usr/bin/env bash

set -euo pipefail

sed -n "$(cat puzzle/lines.txt | wc -l)p" puzzle/lines.txt
