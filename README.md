# Fitness Tracker API

A Spring Boot application for tracking daily fitness activities including steps and calories. This project provides REST APIs for generating fitness data, retrieving summaries, and analyzing weekly activity patterns.

## Prerequisites

- **Java 21** (Any JDK distribution: Oracle, OpenJDK, Eclipse Temurin, GraalVM, etc.)
- Maven 3.6+ (Maven Wrapper included)
- Git

## Java 21 Setup

This project requires Java 21. If you have multiple Java versions installed, ensure Java 21 is active:

### Finding Your Java 21 Installation
First, locate your Java 21 installation directory:
- **Windows**: Common locations include `C:\Program Files\Java\`, `C:\Users\[USERNAME]\.jdks\`, or wherever you installed Java 21
- **macOS**: `/Library/Java/JavaVirtualMachines/` or `/usr/local/opt/` (if using Homebrew)
- **Linux**: `/usr/lib/jvm/` or `/opt/` depending on your distribution

### Setting Environment Variables

#### Windows (PowerShell)
```powershell
# Replace [JAVA_21_PATH] with your actual Java 21 installation path
$env:JAVA_HOME="[JAVA_21_PATH]"
$env:PATH="[JAVA_21_PATH]\bin;$env:PATH"

# Verify Java version
java -version
```

#### macOS/Linux
```bash
# Replace [JAVA_21_PATH] with your actual Java 21 installation path
export JAVA_HOME=[JAVA_21_PATH]
export PATH=$JAVA_HOME/bin:$PATH

# Verify Java version
java -version
```

### Alternative: Using SDKMAN (macOS/Linux)
```bash
# Install SDKMAN if not already installed
curl -s "https://get.sdkman.io" | bash

# Install and use Java 21
sdk install java 21.0.6-graal
sdk use java 21.0.6-graal
```

Expected output should show Java 21 (version may vary):
```
java version "21.0.x" 2024-xx-xx LTS
```

## Quick Start

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd hw-fitness
   ```

2. **Build the project**
   ```bash
   # Windows
   .\mvnw clean compile

   # macOS/Linux
   ./mvnw clean compile
   ```

3. **Run tests**
   ```bash
   # Windows
   .\mvnw test

   # macOS/Linux
   ./mvnw test
   ```

4. **Start the application**
   ```bash
   # Windows
   .\mvnw spring-boot:run

   # macOS/Linux
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Documentation

Once the application is running, you can access the interactive API documentation at:
- **Swagger UI**: `http://localhost:8080/swagger-ui/index.html`

## Project Structure

```
src/
├── main/
│   ├── java/hu/nitrowise/hwfitness/
│   │   ├── controller/          # REST controllers
│   │   ├── dto/                 # Data Transfer Objects
│   │   ├── mapper/              # MapStruct mappers
│   │   ├── model/               # JPA entities
│   │   ├── repository/          # Data repositories
│   │   ├── service/             # Business logic
│   │   ├── util/                # Utility classes
│   │   └── HwFitnessApplication.java
│   └── resources/
│       ├── db/changelog/        # Liquibase database migrations
│       └── application.yaml     # Application configuration
└── test/                        # Test classes
```

## API Endpoints

### Base URL: `/api/daily-activities`

| Method | Endpoint | Description | Parameters |
|--------|----------|-------------|------------|
| POST | `/generate` | Generate random fitness data | `days` (int) - Number of days to generate |
| GET | `/summary` | Get overall statistics | None |
| GET | `/last-week` | Get last week summary | None |

### Example Usage

```bash
# Generate 30 days of fitness data
curl -X POST "http://localhost:8080/api/daily-activities/generate?days=30"

# Get overall summary statistics
curl "http://localhost:8080/api/daily-activities/summary"

# Get last week's median values
curl "http://localhost:8080/api/daily-activities/last-week"
```

## Database

The application uses an in-memory H2 database with the following features:

- **Database Console**: Available at `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:hw_fitness_db`
  - Username: `sa`
  - Password: (empty)

- **Schema Management**: Liquibase handles database migrations
- **Data Persistence**: Data is lost when application stops (in-memory)

### Database Schema

**daily_activity** table:
- `id` (BIGINT, Primary Key)
- `activity_date` (DATE, Not Null)
- `steps` (INTEGER, Not Null)

## Features

### Data Generation
- Generates fitness data for approximately 70% of requested days
- Steps are biased toward 7,500 steps per day
- Calories calculated as steps × random multiplier (0.04-0.05)
- Data sorted by date (most recent first)

### Statistics
- **Summary**: Min, max, and average steps across all records
- **Last Week**: Median steps and calories for the last 7 days
- **Utilities**: Statistical functions including median calculation

## Technology Stack

- **Framework**: Spring Boot 3.x
- **Java Version**: 21
- **Database**: H2 (in-memory)
- **ORM**: Spring Data JPA
- **Migration**: Liquibase
- **Mapping**: MapStruct
- **Build Tool**: Maven
- **Testing**: JUnit 5, Spring Boot Test

## Development

### Running in Development Mode
```bash
# With live reload
.\mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Dspring.profiles.active=dev"
```

### Building for Production
```bash
# Create executable JAR
.\mvnw clean package

# Run the JAR
java -jar target/hw-fitness-0.0.1-SNAPSHOT.jar
```

## Troubleshooting

### Common Issues

1. **Java Version Mismatch**
   - Ensure Java 21 is active: `java -version`
   - Set JAVA_HOME correctly for your system

2. **Build Failures**
   - Clean and rebuild: `.\mvnw clean compile`
   - Check Maven wrapper permissions on Unix systems

3. **Database Issues**
   - H2 console not accessible: Verify application is running
   - Data not persisting: Expected behavior with in-memory database

4. **Test Failures**
   - Ensure Java 21 is active (tests use Java 21 APIs)
   - Run with verbose output: `.\mvnw test -X`

### Logs
Application logs are printed to console. For debugging:
```bash
# Enable debug logging
.\mvnw spring-boot:run -Dspring-boot.run.jvmArguments="-Dlogging.level.hu.nitrowise=DEBUG"
```

## Contributing

1. Ensure Java 21 is installed and active
2. Follow the existing code style and patterns
3. Add tests for new functionality
4. Update this README if adding new features

## License

This project is for educational purposes.
