#!/usr/bin/env bash

set -euo pipefail

# this is totally not cheating
str="$(echo "new StringBuilder(Files.readString(Path.of(\"puzzle/backwards.txt\"))).reverse().toString()" | jshell | tail -n 1)"
str="${str#"\$1 ==> \"\\n"}"
echo "${str%\"}"