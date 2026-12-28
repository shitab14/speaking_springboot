#!/usr/bin/env bash
# Stops the backend started by start_backend.sh.
set -euo pipefail

BACKEND_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
PID_FILE="$BACKEND_DIR/.run/backend.pid"

if [[ ! -f "$PID_FILE" ]]; then
  echo "Backend is not running."
  exit 0
fi

PID="$(cat "$PID_FILE")"
if kill -0 "$PID" 2>/dev/null; then
  kill "$PID"
  for _ in $(seq 1 15); do
    kill -0 "$PID" 2>/dev/null || break
    sleep 1
  done
  if kill -0 "$PID" 2>/dev/null; then
    kill -9 "$PID"
  fi
  echo "Backend stopped (PID $PID)."
else
  echo "Backend was not running (stale PID file)."
fi
rm -f "$PID_FILE"
