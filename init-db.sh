#!/bin/bash

# Create database
psql -U postgres -c "CREATE DATABASE kanban_lite;"

# Create schema
psql -U postgres -d kanban_lite -c "CREATE SCHEMA IF NOT EXISTS public;"

# Grant privileges
psql -U postgres -d kanban_lite -c "GRANT ALL ON SCHEMA public TO postgres;"
psql -U postgres -d kanban_lite -c "GRANT ALL ON SCHEMA public TO public;"

# Run migration script
PGPASSWORD=postgres psql -U postgres -h localhost -d kanban_lite_db -f src/main/resources/db/migration/V1__init_schema.sql 