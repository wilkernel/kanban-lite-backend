#!/usr/bin/env bash
# Cria o banco kanban_lite e aplica o schema inicial.
# Uso: PGUSER=postgres PGPASSWORD=postgres ./init-db.sh
set -euo pipefail

DB_NAME="${DB_NAME:-kanban_lite}"
export PGHOST="${PGHOST:-localhost}" PGUSER="${PGUSER:-postgres}"

psql -tc "SELECT 1 FROM pg_database WHERE datname = '${DB_NAME}'" | grep -q 1 \
  || psql -c "CREATE DATABASE ${DB_NAME};"

psql -d "${DB_NAME}" -f "$(dirname "$0")/src/main/resources/db/migration/V1__init_schema.sql"
