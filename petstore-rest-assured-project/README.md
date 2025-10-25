# Pet Store REST Assured Project

A comprehensive REST Assured automation framework for testing the Pet Store API.

## Project Structure

```
petstore-rest-assured-project/
├── src/test/java/
│   ├── models/
│   │   ├── Pet.java          # Pet model with all properties
│   │   ├── Category.java     # Category model for pet categories
│   │   └── Tag.java          # Tag model for pet tags
│   ├── clients/
│   │   └── PetClient.java    # API client for pet operations
│   ├── tests/
│   │   ├── PetAPITests.java  # Test cases for pet API
│   │   └── TestBase.java     # Base test class with common setup
│   └── utils/
│       └── TestDataGenerator.java # Utility for generating test data
├── src/test/resources/
│   └── testng.xml           # TestNG configuration
├── pom.xml                  # Maven configuration
└── README.md               # This file
```

## Features

- **Model Classes**: Complete data models for Pet, Category, and Tag
- **API Client**: Comprehensive PetClient with all CRUD operations
- **Test Suite**: Full test coverage for pet API operations
- **Test Data Generation**: Utility for creating test data
- **TestNG Integration**: Organized test execution with different profiles

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running Tests

1. **Run all tests:**
   ```bash
   mvn test
   ```

2. **Run with specific profile:**
   ```bash
   mvn test -Psmoke      # Smoke tests only
   mvn test -Pregression # Regression tests only
   mvn test -Pparallel  # Parallel execution
   ```

3. **Generate Allure report:**
   ```bash
   mvn allure:report
   ```

## Test Coverage

The framework includes comprehensive tests for:

- ✅ Add new pet
- ✅ Find pets by status
- ✅ Find pet by ID
- ✅ Update pet
- ✅ Update pet with form data
- ✅ Delete pet
- ✅ Upload pet image
- ✅ Complete pet workflow

## API Endpoints Covered

- `POST /pet` - Add a new pet
- `PUT /pet` - Update an existing pet
- `GET /pet/findByStatus` - Find pets by status
- `GET /pet/{petId}` - Find pet by ID
- `POST /pet/{petId}` - Update pet with form data
- `DELETE /pet/{petId}` - Delete a pet
- `POST /pet/{petId}/uploadImage` - Upload pet image

## Test Data

The `TestDataGenerator` utility provides methods to generate:
- Random pets with all properties
- Pets with specific status/name
- Multiple pets for bulk operations
- Categories and tags
- Photo URLs

## Configuration

- **Base URL**: https://petstore.swagger.io/v2
- **Test Framework**: TestNG
- **HTTP Client**: REST Assured
- **JSON Processing**: Jackson
- **Reporting**: Allure

## Dependencies

- REST Assured 5.5.6
- TestNG 7.11.0
- Jackson 2.16.1
- Allure 2.25.0

## Contributing

1. Follow the existing code structure
2. Add new tests to the appropriate test class
3. Update documentation as needed
4. Ensure all tests pass before submitting changes
