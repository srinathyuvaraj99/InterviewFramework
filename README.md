# Activity RestAssured API Testing Framework

A comprehensive REST API testing framework built with RestAssured and TestNG for automated testing of CRUD operations on Activity endpoints.

## Overview

This project demonstrates a structured approach to API automation testing using industry-standard tools and best practices. It tests CRUD (Create, Read, Update, Delete) operations against the [FakeRestAPI](https://fakerestapi.azurewebsites.net/api/v1/) service.

## Project Structure

```
ActivityRestAssured/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
│       ├── java/
│       │   ├── api/
│       │   │   ├── endPoints/
│       │   │   │   ├── EndPoints.java       # API endpoint methods
│       │   │   │   └── Routes.java          # Base URLs and route definitions
│       │   │   ├── payloads/
│       │   │   │   └── ActivityData.java    # Activity POJO model
│       │   │   └── tests/
│       │   │       └── flowTest.java        # Test cases
│       │   └── resources/
│       └── testng.xml                       # TestNG configuration
├── pom.xml                                  # Maven project configuration
└── README.md                                # This file
```

## Key Features

- **RestAssured Integration**: Fluent API for REST request creation and validation
- **TestNG Framework**: Powerful test execution with grouping, priorities, and reporting
- **Page Object Model**: Centralized endpoint management through the EndPoints class
- **Data-Driven Testing**: Uses JavaFaker for dynamic test data generation
- **JSON Processing**: Gson and JSONPath for JSON manipulation and assertions
- **Reporting**: ExtentReports for comprehensive test execution reports
- **Excel Support**: Apache POI for data-driven testing from spreadsheets

## Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| RestAssured | 5.5.5 | REST API testing library |
| TestNG | 7.11.0 | Test framework and runner |
| Java | 8+ | Programming language |
| Maven | Latest | Build and dependency management |
| Gson | 2.13.1 | JSON serialization/deserialization |
| JSONPath | 2.9.0 | JSON query and extraction |
| JavaFaker | 1.0.2 | Test data generation |
| Apache POI | 5.4.1 | Excel file handling |
| ExtentReports | 5.1.2 | HTML test reporting |

## Prerequisites

- **Java Development Kit (JDK)** 8 or higher
- **Maven** 3.6+
- **Git** (for cloning the repository)

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/srinathyuvaraj99/ActivityRestAssured.git
   cd ActivityRestAssured
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Verify setup**
   ```bash
   mvn --version
   java -version
   ```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=api.tests.flowTest
```

### Run tests using TestNG configuration
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run tests with a specific group
```bash
mvn test -Dgroups=creation
```

## Test Cases

The framework includes automated tests for all CRUD operations:

| Test | Method | Endpoint | Purpose |
|------|--------|----------|---------|
| `testCreateActivity` | POST | `/Activities` | Create a new activity |
| `testPutActivity` | PUT | `/Activities/{id}` | Update an existing activity |
| `testGetActivity` | GET | `/Activities/{id}` | Retrieve an activity by ID |
| `testDeleteActivity` | DELETE | `/Activities/{id}` | Delete an activity |

### Test Execution Order
Tests are prioritized to ensure logical flow:
1. **Priority 1**: Create activity (`testCreateActivity`) - Group: `creation`
2. **Priority 2**: Update activity (`testPutActivity`) - Group: `update`
3. **Priority 3**: Fetch activity (`testGetActivity`) - Group: `fetch`
4. **Priority 4**: Delete activity (`testDeleteActivity`) - Group: `delete`

## API Endpoints

Base URL: `https://fakerestapi.azurewebsites.net/api/v1/`

- **POST** `/Activities` - Create a new activity
- **GET** `/Activities/{id}` - Retrieve activity by ID
- **PUT** `/Activities/{id}` - Update an activity
- **DELETE** `/Activities/{id}` - Delete an activity

## Activity Data Model

```json
{
  "id": 1,
  "title": "Activity Name",
  "dueDate": "2026-06-04T16:47:58.135Z",
  "completed": false
}
```

## Project Architecture

### EndPoints Class
Central point for all API method definitions. Each method handles:
- Request building with RestAssured
- Content type and accept headers
- Path parameters and request body
- Response object return

### Routes Class
Maintains all base URLs and endpoint routes as static constants:
- Base URL
- Individual endpoint paths with path parameters

### ActivityData Class
POJO representing the Activity model:
- Properties: `id`, `title`, `dueDate`, `completed`
- Getters and setters for all properties

### flowTest Class
Test class containing all test cases with:
- Setup using `@BeforeClass` with JavaFaker
- Priority-based test execution
- Test grouping for selective execution
- Assertions for response validation

## Test Reports

Test reports are generated in two locations:

- **TestNG Reports**: `target/surefire-reports/`
- **Extended Reports**: `test-output/`
- **HTML Reports**: `emailable-report.html`

Open the HTML report in a browser to view detailed test execution results.

## Data Generation

The framework uses **JavaFaker** to generate dynamic test data:

```java
Faker faker = new Faker();
int id = Integer.parseInt(faker.number().digits(2));        // Random 2-digit ID
String title = "Activity" + faker.number();                 // Random activity title
boolean completed = faker.bool().bool();                    // Random boolean
```

This ensures unique data for each test execution.

## Configuration

### TestNG Configuration (testng.xml)
```xml
<suite name="Suite">
  <test thread-count="5" name="Test">
    <classes>
      <class name="api.tests.flowTest"/>
    </classes>
  </test>
</suite>
```

- **Thread Count**: 5 parallel threads for faster execution
- **Test Classes**: Specifies which test classes to run

### Maven Configuration (pom.xml)
- **Project ID**: `FrameworkAPI`
- **Version**: `0.0.1-SNAPSHOT`
- **Dependencies**: All necessary libraries are defined with specific versions

## Best Practices Implemented

✅ **Modular Design** - Separation of concerns with EndPoints, Routes, and Payloads  
✅ **Reusability** - Centralized API methods to reduce code duplication  
✅ **Data-Driven** - Dynamic test data generation for varied test scenarios  
✅ **Maintainability** - Clear naming conventions and organized package structure  
✅ **Reporting** - Comprehensive test execution reports with detailed logs  
✅ **Version Control** - Dependencies pinned to specific versions for consistency  

## Troubleshooting

### Issue: Tests fail with connection error
**Solution**: Ensure the FakeRestAPI service is accessible. Check internet connectivity and firewall settings.

### Issue: Maven build fails
**Solution**: 
```bash
mvn clean install -U
```
The `-U` flag forces Maven to update dependencies.

### Issue: Tests timeout
**Solution**: Increase timeout in TestNG configuration or check internet speed.

## Future Enhancements

- [ ] Add authentication and authorization tests
- [ ] Implement base test class for common test setup
- [ ] Add parameterized tests with test data providers
- [ ] Integrate with CI/CD pipeline (Jenkins, GitHub Actions)
- [ ] Add API response schema validation
- [ ] Implement custom test listeners for advanced reporting
- [ ] Add performance and load testing capabilities

## Contributing

Contributions are welcome! Please:
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Submit a Pull Request

## Contact & Support

For questions or issues, please open a GitHub issue or contact the repository maintainer.

## License

This project is open source and available under the MIT License.

---

**Last Updated**: June 2026  
**Framework Version**: 0.0.1-SNAPSHOT  
**Java Version**: 8+  
**Maven Version**: 3.6+
