#!/usr/bin/env bash
# Starts PostgreSQL for the Speaking backend (Docker container "speaking-postgres").
# Credentials match the defaults in src/main/resources/application.yml.
set -euo pipefail

CONTAINER_NAME="${SPEAKING_DB_CONTAINER:-speaking-postgres}"
DB_NAME="${DB_NAME:-speaking}"
DB_USER="${DB_USER:-speaking}"
DB_PASSWORD="${DB_PASSWORD:-speaking}"
DB_PORT="${DB_PORT:-5432}"
POSTGRES_IMAGE="postgres:16"

if ! command -v docker >/dev/null 2>&1; then
  echo "Docker is required (run: bash scripts/install_necessary.sh), or start your own PostgreSQL" >&2
  echo "with database/user/password '$DB_NAME'/'$DB_USER'/'$DB_PASSWORD' on port $DB_PORT)." >&2
  exit 1
fi

if docker ps --format '{{.Names}}' | grep -qx "$CONTAINER_NAME"; then
  echo "PostgreSQL is already running ($CONTAINER_NAME)."
  exit 0
fi

if docker ps -a --format '{{.Names}}' | grep -qx "$CONTAINER_NAME"; then
  echo "Starting existing PostgreSQL container $CONTAINER_NAME..."
  docker start "$CONTAINER_NAME" >/dev/null
else
  echo "Creating PostgreSQL container $CONTAINER_NAME ($POSTGRES_IMAGE)..."
  docker run -d --name "$CONTAINER_NAME" \
    -e POSTGRES_DB="$DB_NAME" \
    -e POSTGRES_USER="$DB_USER" \
    -e POSTGRES_PASSWORD="$DB_PASSWORD" \
    -p "$DB_PORT:5432" \
    -v speaking_pgdata:/var/lib/postgresql/data \
    "$POSTGRES_IMAGE" >/dev/null
fi

echo -n "Waiting for PostgreSQL to accept connections"
for _ in $(seq 1 30); do
  if docker exec "$CONTAINER_NAME" pg_isready -U "$DB_USER" -d "$DB_NAME" >/dev/null 2>&1; then
    echo " - ready on localhost:$DB_PORT."
    exit 0
  fi
  echo -n "."
  sleep 1
done
echo
echo "PostgreSQL did not become ready in time. Check: docker logs $CONTAINER_NAME" >&2
exit 1
