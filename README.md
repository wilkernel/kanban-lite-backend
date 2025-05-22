# Kanban Lite Backend

Backend application for Kanban Lite project built with Jakarta EE.

## Technologies

- Java 17
- Jakarta EE 10
- Maven
- PostgreSQL
- Payara Server 6
- Docker & Docker Compose

## Project Structure

The project is organized into the following modules:

- `kanban-lite-api`: REST API endpoints and application configuration
- `kanban-lite-core`: Business logic and domain models
- `kanban-lite-persistence`: Database access and entity management

## Prerequisites

- Java 17 or higher
- Maven 3.8 or higher
- Docker and Docker Compose
- Git

## Setup and Running

1. Clone the repository:
```bash
git clone <repository-url>
cd kanban-lite/backend
```

2. Build the project:
```bash
mvn clean package
```

3. Start the application using Docker Compose:
```bash
docker-compose up -d
```

4. Configure Payara Server:
```bash
./setup-payara.sh
```

The application will be available at:
- Backend API: http://localhost:8081/kanban-lite-api
- Payara Admin Console: http://localhost:4848 (username: admin, password: glassfish)

## Database Configuration

The application uses PostgreSQL with the following default configuration:
- Host: localhost
- Port: 5433
- Database: kanban_lite
- Username: postgres
- Password: postgres

## Development

### Building

To build the project:
```bash
mvn clean package
```

### Running Tests

To run the tests:
```bash
mvn test
```

### Code Style

The project follows standard Java code style conventions.

## Docker Services

The application uses the following Docker services:

### PostgreSQL
- Image: postgres:14
- Port: 5433
- Data persistence: Docker volume

### Payara Server
- Image: payara/server-full:6.2024.1
- Ports: 
  - 8081 (Application)
  - 4848 (Admin Console)
- Auto-deploys the WAR file

## Contributing

1. Create a feature branch from `develop`
2. Make your changes
3. Submit a pull request

## License

[Add your license information here] 