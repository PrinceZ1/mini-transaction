# Mini Transaction Application

A Spring Boot-based microservice for handling mini transactions with comprehensive monitoring, caching, and API documentation.

## 🚀 Features

- **Transaction Management**: Handle mini transactions with proper validation
- **Database Integration**: MySQL database with JPA/Hibernate
- **Caching**: Redis integration for improved performance
- **API Documentation**: OpenAPI/Swagger UI for interactive API documentation
- **Monitoring**: Prometheus metrics and Spring Boot Actuator
- **Validation**: Jakarta Bean Validation for request validation
- **Logging**: Comprehensive logging with file output

## 🛠️ Technology Stack

- **Java**: 21
- **Spring Boot**: 3.5.4
- **Database**: MySQL 8.0
- **Cache**: Redis
- **Build Tool**: Maven
- **Documentation**: OpenAPI/Swagger UI
- **Monitoring**: Prometheus + Micrometer
- **Validation**: Jakarta Bean Validation
- **Utilities**: Lombok

## 📋 Prerequisites

Before running this application, make sure you have the following installed:

- **Java 21** or higher
- **Maven** 3.6+ or use the included Maven wrapper
- **MySQL** 8.0+ server running
- **Redis** server running

## 🚀 Getting Started

### 1. Database Setup

Create a MySQL database named `mini_transaction`:

```sql
CREATE DATABASE mini_transaction;
```

### 2. Configuration

Update the database and Redis configuration in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost/mini_transaction
    username: your_username
    password: your_password
  data:
    redis:
      host: localhost
      port: 6379
```

### 3. Running the Application

#### Using Maven Wrapper (Recommended)
```bash
# On Windows
./mvnw.cmd spring-boot:run

# On Unix/Linux/Mac
./mvnw spring-boot:run
```

#### Using Maven (if installed globally)
```bash
mvn spring-boot:run
```

#### Using IDE
Run the `MiniTransactionApplication.java` class directly from your IDE.

### 4. Verify Installation

Once the application starts successfully, you can access:

- **Application**: http://localhost:8080
- **API Documentation**: http://localhost:8080/swagger-ui.html
- **API Docs JSON**: http://localhost:8080/api-docs
- **Actuator Endpoints**: http://localhost:8080/actuator
- **Health Check**: http://localhost:8080/actuator/health

## 📁 Project Structure

```
src/main/java/com/princez1/mini_transaction/
├── controller/     # REST API controllers
├── service/        # Business logic services
├── repository/     # Data access layer
├── entity/         # JPA entities
├── dto/           # Data Transfer Objects
├── config/        # Configuration classes
├── exception/     # Custom exception handlers
└── MiniTransactionApplication.java  # Main application class
```

## 🔧 Configuration

### Application Properties

The application uses YAML configuration with the following key settings:

- **Database**: MySQL with connection pooling
- **JPA**: Hibernate with DDL auto-generation
- **Redis**: Local Redis instance for caching
- **Logging**: File-based logging to `./log/application.log`
- **Monitoring**: Prometheus metrics enabled
- **API Docs**: OpenAPI documentation at `/api-docs`

### Environment Variables

You can override configuration using environment variables:

```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://your-host/mini_transaction
export SPRING_DATASOURCE_USERNAME=your_username
export SPRING_DATASOURCE_PASSWORD=your_password
export SPRING_REDIS_HOST=your_redis_host
```

## 📊 Monitoring

The application includes comprehensive monitoring capabilities:

- **Health Checks**: `/actuator/health`
- **Metrics**: `/actuator/metrics`
- **Prometheus**: `/actuator/prometheus`
- **Application Info**: `/actuator/info`

## 🧪 Testing

Run the test suite:

```bash
./mvnw test
```

## 📝 API Documentation

The application automatically generates API documentation using OpenAPI/Swagger:

1. Start the application
2. Navigate to http://localhost:8080/swagger-ui.html
3. Explore and test the available endpoints

## 🔍 Logging

Application logs are written to `./log/application.log` with the following features:

- SQL query logging (TRACE level)
- Request/response logging (DEBUG level)
- Application-specific logging



