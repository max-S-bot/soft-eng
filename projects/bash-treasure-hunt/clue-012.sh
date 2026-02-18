#!/usr/bin/env bash

set -euo pipefail

gzip -dkf puzzle/gzipped.gz

echo $(<puzzle/gzipped)