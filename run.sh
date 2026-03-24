#!/bin/bash

# Ensure the script is executable
# chmod +x run.sh

echo "Stopping and removing existing containers..."
docker-compose down

echo "Building and starting microservices..."
docker-compose up --build -d

echo "Services are starting up. Please wait a few moments for RabbitMQ to become healthy."
echo "RabbitMQ Management UI: http://localhost:15672 (guest/guest)"
echo "Producer Service: http://localhost:8081"
echo "Consumer Service: http://localhost:8082"
echo ""
echo "Check logs with: docker-compose logs -f"
