# Mini Transaction Application

A Spring Boot-based microservice for handling mini transactions with comprehensive monitoring, caching, and API documentation.

## 🚀 Features

- **Transaction Management**: Handle mini transactions with proper validation
- **Database Integration**: MySQL database with JPA/Hibernate
- **Caching**: Redis integration for improved performance
- **Validation**: Jakarta Bean Validation for request validation

## 🛠️ Technology Stack

- **Java**: 21
- **Spring Boot**: 3.5.4
- **Database**: MySQL 8.0
- **Cache**: Redis
- **Build Tool**: Maven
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

## 🧪 Testing

Run the test suite:

```bash
./mvnw test
```




