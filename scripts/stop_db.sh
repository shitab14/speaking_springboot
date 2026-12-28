#!/usr/bin/env bash
# Stops the PostgreSQL container. Data is kept in the "speaking_pgdata" volume.
set -euo pipefail

CONTAINER_NAME="${SPEAKING_DB_CONTAINER:-speaking-postgres}"

if ! command -v docker >/dev/null 2>&1; then
  echo "Docker not found - nothing to stop."
  exit 0
fi

if docker ps --format '{{.Names}}' | grep -qx "$CONTAINER_NAME"; then
  docker stop "$CONTAINER_NAME" >/dev/null
  echo "PostgreSQL stopped ($CONTAINER_NAME)."
else
  echo "PostgreSQL is not running."
fi
