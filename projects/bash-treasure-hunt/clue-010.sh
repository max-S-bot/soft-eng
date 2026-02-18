#!/usr/bin/env bash

set -euo pipefail

str=$(echo "Arrays.stream(Files.readString(Path.of(\"puzzle/rot13.txt\")).split(\"\")).reduce(\"\", (a, c) -> {
char ch = c.charAt(0);
if (ch >= 'a' && ch <='z')
    ch = (char) ('a' + (ch - 'a' + 13) % 26);
else if (ch >= 'A' && ch <= 'Z')
    ch = (char) ('A' + (ch - 'A' + 13) % 26);
return a+ch;
})" | jshell | tail -n 1)

str=${str#"\$1 ==> \""}
echo ${str%"\\n\""}
