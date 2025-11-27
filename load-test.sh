#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8099}"
PATH="/api/v1/dashboards/trade-calculations"
CONCURRENCY="${CONCURRENCY:-10}"    # parallel requests
REQUESTS="${REQUESTS:-200}"         # total requests
SLEEP_BETWEEN="${SLEEP_BETWEEN:-0}" # seconds between request batches

echo "Hitting ${BASE_URL}${PATH} with ${REQUESTS} requests at concurrency ${CONCURRENCY}"

active=0
for ((i=1; i<=REQUESTS; i++)); do
  (/usr/bin/curl -fsS "${BASE_URL}${PATH}" >/dev/null || true) &
  active=$((active+1))
  if [ "$active" -ge "$CONCURRENCY" ]; then
    # wait for any background job to finish (bash 5 supports -n; fallback to plain wait)
    wait -n 2>/dev/null || wait
    active=$((active-1))
  fi
done

wait

if [ "${SLEEP_BETWEEN}" != "0" ]; then
  sleep "${SLEEP_BETWEEN}"
fi

echo "Done"
