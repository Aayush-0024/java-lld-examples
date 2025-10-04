# Java Low Level Design (LLD) Examples

A comprehensive collection of Java Low Level Design patterns, principles, and examples with proper dependency management using Maven.

## 🚀 Project Overview

This repository contains practical implementations of various design patterns and principles commonly used in Java Low Level Design interviews and real-world applications. Each example includes:

- **Clean, well-documented code** with proper JavaDoc comments
- **Comprehensive unit tests** using JUnit 5
- **Logging integration** using SLF4J and Logback
- **Modern Java features** (Java 17+)
- **Best practices** for code organization and structure

## 📁 Project Structure

```
src/
├── main/java/com/lld/
│   ├── examples/
│   │   ├── singleton/          # Singleton pattern examples
│   │   ├── factory/            # Factory pattern examples
│   │   ├── observer/           # Observer pattern examples
│   │   ├── builder/            # Builder pattern examples
│   │   ├── strategy/           # Strategy pattern examples
│   │   └── decorator/          # Decorator pattern examples
│   ├── patterns/               # Additional design patterns
│   ├── principles/             # SOLID principles examples
│   └── utils/                  # Utility classes
├── test/java/com/lld/          # Corresponding test packages
└── resources/                  # Configuration files
```

## 🛠️ Prerequisites

- **Java 17 or higher**
- **Maven 3.6 or higher**
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd Java-LLD
```

### 2. Verify Java Installation

```bash
java -version
# Should show Java 17 or higher
```

### 3. Verify Maven Installation

```bash
mvn -version
# Should show Maven 3.6 or higher
```

### 4. Build the Project

```bash
mvn clean compile
```

### 5. Run Tests

```bash
mvn test
```

### 6. Run Quality Checks

```bash
mvn clean verify -Pquality-checks
```

## 📚 Design Patterns Covered

### 1. Creational Patterns

#### Singleton Pattern
- **Location**: `src/main/java/com/lld/examples/singleton/`
- **Example**: `DatabaseConnection.java`
- **Features**: Thread-safe implementation using double-checked locking
- **Use Case**: Database connections, Logger instances, Configuration managers

#### Factory Pattern
- **Location**: `src/main/java/com/lld/examples/factory/`
- **Example**: `VehicleFactory.java`
- **Features**: Creates objects without specifying their exact classes
- **Use Case**: Creating different types of vehicles, UI components, database connections

### 2. Behavioral Patterns

#### Observer Pattern
- **Location**: `src/main/java/com/lld/examples/observer/`
- **Example**: `NewsAgency.java`
- **Features**: One-to-many dependency between objects
- **Use Case**: Event handling, Model-View architectures, News broadcasting

## 🧪 Running Examples

### Singleton Pattern Example

```java
// Get singleton instance
DatabaseConnection connection = DatabaseConnection.getInstance();

// Use the connection
connection.connect();
connection.disconnect();

// Verify it's the same instance
DatabaseConnection anotherConnection = DatabaseConnection.getInstance();
assert connection == anotherConnection; // Same instance
```

### Factory Pattern Example

```java
// Create different types of vehicles
Vehicle car = VehicleFactory.createVehicle(VehicleType.CAR, "Toyota", "Camry");
Vehicle motorcycle = VehicleFactory.createVehicle(VehicleType.MOTORCYCLE, "Honda", "CBR600");

// Use the vehicles
car.start();
motorcycle.start();
```

### Observer Pattern Example

```java
// Create news agency and observers
NewsAgency agency = new NewsAgency();
TVChannel cnn = new TVChannel("CNN");
RadioStation bbc = new RadioStation("BBC Radio");

// Register observers
agency.addObserver(cnn);
agency.addObserver(bbc);

// Broadcast news (all observers will be notified)
agency.setNews("Breaking: Important news update");
```

## 🔧 Dependencies

### Core Dependencies

- **JUnit 5** (5.9.2) - Testing framework
- **Mockito** (4.11.0) - Mocking framework
- **Lombok** (1.18.26) - Reduces boilerplate code
- **SLF4J** (2.0.6) - Logging facade
- **Logback** (1.4.5) - Logging implementation
- **Jackson** (2.15.0) - JSON processing
- **Apache Commons Lang** (3.12.0) - Utility functions
- **Google Guava** (31.1-jre) - Additional utilities

### Build Tools

- **Maven Compiler Plugin** (3.11.0) - Java compilation
- **Maven Surefire Plugin** (3.0.0) - Unit test execution
- **Maven Failsafe Plugin** (3.0.0) - Integration test execution
- **SpotBugs** (4.7.3.0) - Static analysis
- **Checkstyle** (3.3.0) - Code style checking

## 🎯 Maven Commands

### Basic Commands

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Package the project
mvn package

# Install to local repository
mvn install

# Generate site documentation
mvn site
```

### Quality Checks

```bash
# Run all quality checks
mvn clean verify -Pquality-checks

# Run only Checkstyle
mvn checkstyle:check

# Run only SpotBugs
mvn spotbugs:check

# Generate SpotBugs report
mvn spotbugs:gui
```

### Advanced Commands

```bash
# Skip tests during build
mvn clean package -DskipTests

# Run specific test class
mvn test -Dtest=DatabaseConnectionTest

# Run tests with specific profile
mvn test -Pquality-checks

# Generate dependency tree
mvn dependency:tree

# Check for dependency updates
mvn versions:display-dependency-updates
```

## 📊 Code Quality

This project includes several quality assurance tools:

- **Checkstyle**: Enforces coding standards
- **SpotBugs**: Detects potential bugs
- **JUnit 5**: Comprehensive unit testing
- **Maven**: Dependency management and build automation

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🎓 Learning Resources

- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns)
- [SOLID Principles](https://en.wikipedia.org/wiki/SOLID)
- [Java Documentation](https://docs.oracle.com/en/java/)
- [Maven Documentation](https://maven.apache.org/guides/)

## 📞 Support

If you have any questions or need help with the examples, please:

1. Check the existing issues
2. Create a new issue with detailed description
3. Provide code examples and error messages if applicable

---

**Happy Learning! 🚀**
