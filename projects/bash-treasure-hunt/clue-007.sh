#!/usr/bin/env bash

set -euo pipefail

tail $(grep -l needle puzzle/needle/*) -n 1