# RabbitMQ Microservices Project

This project consists of two Java microservices (Producer and Consumer) that communicate using RabbitMQ. All services are containerized using Docker.

## Project Structure
- `producer/`: Microservice that sends messages to RabbitMQ.
- `consumer/`: Microservice that listens to RabbitMQ and logs received messages.
- `docker-compose.yml`: Orchestration for RabbitMQ, Producer, and Consumer.
- `run.sh`: Startup script.
- `postman_collection.json`: Postman collection for testing the API.

## Prerequisites
- Docker and Docker Compose installed.

## How to Run

1.  **Start all services**:
    ```bash
    chmod +x run.sh
    ./run.sh
    ```
    This script will build the Java projects inside Docker containers and start everything.

2.  **Access RabbitMQ Management UI**:
    - URL: [http://localhost:15672](http://localhost:15672)
    - Credentials: `guest` / `guest`

## Testing the API

The Producer service runs on [http://localhost:8081](http://localhost:8081).
You can use the provided `postman_collection.json` or run the following `curl` commands:

### Send Name
```bash
curl -X POST http://localhost:8081/sendName \
     -H "Content-Type: application/json" \
     -d '{"name": "John Doe"}'
```

### Send Age
```bash
curl -X POST http://localhost:8081/sendAge \
     -H "Content-Type: application/json" \
     -d '{"age": 30}'
```

## Verifying Logs

To see the communication between microservices, check the Docker logs:
```bash
docker-compose logs -f
```

You should see English logs in the console:
- **Producer**: `Sending message to RabbitMQ: Name = John Doe`
- **Consumer**: `Received message from RabbitMQ (Name Queue): John Doe`
- **Producer**: `Sending message to RabbitMQ: Age = 30`
- **Consumer**: `Received message from RabbitMQ (Age Queue): 30`
