#!/bin/bash

# Wait for Payara to start
echo "Waiting for Payara to start..."
sleep 30

# Copy domain.xml to Payara container
docker cp kanban-lite-api/src/main/resources/domain.xml kanban-payara:/opt/payara/glassfish/domains/domain1/config/

# Restart Payara
docker restart kanban-payara

echo "Payara has been configured and restarted." 