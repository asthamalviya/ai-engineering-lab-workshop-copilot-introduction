# Copilot Workshop - Java Samples

This is a consolidated Maven project containing all Java sample code for the Copilot Introduction Workshop challenges.

## Project Structure

```
java-samples/
├── pom.xml                                      # Maven configuration
├── src/
│   ├── main/java/com/example/
│   │   ├── challenge01/                        # Test Generation Challenge
│   │   │   └── DiscountCalculator.java
│   │   ├── challenge02/                        # Code Archaeology Challenge
│   │   │   ├── ReportGenerator.java
│   │   │   └── Transaction.java
│   │   ├── challenge03/                        # Refactoring Challenge
│   │   │   └── DataService.java
│   │   └── challenge04/                        # Feature Development Challenge
│   │       ├── OrderSystem.java
│   │       ├── Order.java
│   │       ├── OrderItem.java
│   │       └── Customer.java
│   └── test/java/com/example/
│       ├── challenge01/
│       │   └── DiscountCalculatorTest.java
│       ├── challenge02/
│       ├── challenge03/
│       └── challenge04/
└── README.md                                    # This file
```

## Requirements

- Java 11 or higher
- Maven 3.6 or higher (installed locally)

## Building the Project

```bash
# Navigate to the project directory
cd java-samples

# Compile all challenges
mvn clean compile

# Run all tests
mvn test

# Package as JAR
mvn package
```

## Running Individual Challenges

Each challenge has a main class that can be executed:

### Challenge 01: Discount Calculator

```bash
mvn exec:java -Dexec.mainClass="com.example.challenge01.DiscountCalculator"
```

### Challenge 02: Report Generator

```bash
mvn exec:java -Dexec.mainClass="com.example.challenge02.ReportGenerator"
```

### Challenge 03: Data Service

```bash
mvn exec:java -Dexec.mainClass="com.example.challenge03.DataService"
```

### Challenge 04: Order System

```bash
mvn exec:java -Dexec.mainClass="com.example.challenge04.OrderSystem"
```

## Challenge Descriptions

### Challenge 01: Test Generation

**Focus**: Generating comprehensive unit tests

**Files**: `DiscountCalculator.java`, `DiscountCalculatorTest.java`

**Goal**: Generate tests covering happy paths, edge cases, error handling, and different customer tiers.

### Challenge 02: Code Archaeology

**Focus**: Understanding and refactoring complex code

**Files**: `ReportGenerator.java`, `Transaction.java`

**Goal**: Identify method responsibilities, break up complex logic, and handle edge cases.

**Questions to Consider**:
- What responsibilities does the `generateReport` method have?
- How could it be broken up?
- What edge cases need handling?

### Challenge 03: Refactoring

**Focus**: Improving code readability and type safety

**Files**: `DataService.java`

**Goal**: Improve variable naming, extract methods, add type safety, and enhance readability.

**Key Issues**:
- Poor variable names (`d`, `c`, `r`, `rd`, `tc`, `ts`)
- Complex nested logic
- Lack of type safety with `Map<String, Object>`

### Challenge 04: Feature Development

**Focus**: Extending existing code with new features

**Files**: `OrderSystem.java`, `Order.java`, `OrderItem.java`, `Customer.java`

**Goal**: Implement new features such as:
- Bulk discounts
- Shipping options and costs
- Tax calculation
- Order validation

**Approach**:
1. Write tests first (JUnit)
2. Implement the feature
3. Refactor for quality

## Running Tests

```bash
# Run all tests
mvn test

# Run tests for a specific challenge
mvn test -Dtest="com.example.challenge01.*"

# Run a specific test class
mvn test -Dtest="DiscountCalculatorTest"
```

## Project Details

- **Group ID**: `com.example`
- **Artifact ID**: `copilot-workshop-samples`
- **Version**: `1.0.0-SNAPSHOT`
- **Java Version**: 11
- **Test Framework**: JUnit 5

## Dependencies

- JUnit 5 (Jupiter) - for unit testing
- JUnit 5 Parameterised Tests - for data-driven testing

## Tips for Working with This Project

1. **IDE Integration**: Import as a Maven project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
2. **Package Organisation**: Each challenge is in its own package for clear separation
3. **Test Organisation**: Test classes mirror the package structure in `src/test/java`
4. **Running from IDE**: Use your IDE's built-in runners to execute main classes or tests
5. **Maven Commands**: All standard Maven commands work from the `java-samples` directory
