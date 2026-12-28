#!/usr/bin/env bash
# Builds and starts the Spring Boot backend in the background.
# PID: .run/backend.pid   Log: .run/backend.log   URL: http://localhost:8080
set -euo pipefail

BACKEND_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
RUN_DIR="$BACKEND_DIR/.run"
PID_FILE="$RUN_DIR/backend.pid"
LOG_FILE="$RUN_DIR/backend.log"
JAR_FILE="$BACKEND_DIR/target/speaking-backend.jar"
PORT="${SERVER_PORT:-8080}"

mkdir -p "$RUN_DIR"

if [[ -f "$PID_FILE" ]] && kill -0 "$(cat "$PID_FILE")" 2>/dev/null; then
  echo "Backend is already running (PID $(cat "$PID_FILE"))."
  exit 0
fi

command -v mvn >/dev/null 2>&1 || { echo "Maven (mvn) is required but not installed. Run: bash scripts/install_necessary.sh" >&2; exit 1; }
command -v java >/dev/null 2>&1 || { echo "Java 17+ is required but not installed. Run: bash scripts/install_necessary.sh" >&2; exit 1; }

echo "Building backend..."
(cd "$BACKEND_DIR" && mvn -q -DskipTests package)

echo "Starting backend..."
nohup java -jar "$JAR_FILE" --server.port="$PORT" >"$LOG_FILE" 2>&1 &
echo $! >"$PID_FILE"

echo -n "Waiting for http://localhost:$PORT"
for _ in $(seq 1 60); do
  if ! kill -0 "$(cat "$PID_FILE")" 2>/dev/null; then
    echo
    echo "Backend exited during startup. Last log lines:" >&2
    tail -n 20 "$LOG_FILE" >&2
    rm -f "$PID_FILE"
    exit 1
  fi
  if curl -fs "http://localhost:$PORT/api/v1/speaking/materials" >/dev/null 2>&1; then
    echo " - up (PID $(cat "$PID_FILE")). Log: $LOG_FILE"
    exit 0
  fi
  echo -n "."
  sleep 1
done
echo
echo "Backend did not respond in time. See $LOG_FILE" >&2
exit 1
