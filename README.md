# Generic API Automation Framework

A comprehensive, generic API automation framework built with Java, TestNG, and RestAssured. This framework supports multiple authentication types and provides utilities for API testing.

## Features

- **Multiple Authentication Types**: Support for OAuth2 (Password Grant & Client Credentials), Basic Auth, API Key, Bearer Token, Custom Headers, and No Auth
- **Extent Reports**: Beautiful HTML reports with detailed test execution results
- **Request/Response Logging**: Automatic logging of requests and responses with cURL command generation
- **Excel Data Support**: Read and write test data from Excel files
- **JSON Utilities**: Helper methods for JSON manipulation
- **Slack Integration**: Optional Slack notifications for test results
- **Database Support**: Optional database connection utilities
- **Generic & Configurable**: No project-specific dependencies, easily adaptable to any API

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- IDE (IntelliJ IDEA, Eclipse, etc.)

## Project Structure

```
api_automation_framework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── api/
│   │   │           └── framework/
│   │   │               ├── auth/              # Authentication modules
│   │   │               ├── config/            # Configuration interfaces
│   │   │               ├── data/               # Data handling utilities
│   │   │               ├── helper/            # Helper functions
│   │   │               └── util/               # Utility classes
│   │   └── resources/
│   │       ├── dev.properties                 # Environment configuration
│   │       └── APIList.xlsx                    # Test data (optional)
│   └── test/
│       └── java/                               # Your test classes
├── pom.xml
└── README.md
```

## Setup

1. **Clone or download the framework**

2. **Configure your environment**:
   - Edit `src/main/resources/dev.properties` with your API details
   - Set the `auth.type` to match your authentication method
   - Configure the corresponding authentication parameters

3. **Build the project**:
   ```bash
   mvn clean install
   ```

## Authentication Types

### 1. OAuth2 Password Grant

```properties
auth.type=OAUTH2_PASSWORD_GRANT
oauth2.token.url=https://auth.example.com
oauth2.token.uri=/oauth/token
oauth2.client.id=your_client_id
oauth2.client.secret=your_client_secret
oauth2.username=your_username
oauth2.password=your_password
```

### 2. OAuth2 Client Credentials

```properties
auth.type=OAUTH2_CLIENT_CREDENTIALS
oauth2.token.url=https://auth.example.com
oauth2.token.uri=/oauth/token
oauth2.client.id=your_client_id
oauth2.client.secret=your_client_secret
```

### 3. Basic Authentication

```properties
auth.type=BASIC_AUTH
basic.auth.username=your_username
basic.auth.password=your_password
```

### 4. API Key

```properties
auth.type=API_KEY
api.key=your_api_key_here
api.key.header.name=X-API-Key
```

### 5. Bearer Token

```properties
auth.type=BEARER_TOKEN
bearer.token=your_bearer_token_here
```

### 6. Custom Headers

```properties
auth.type=CUSTOM_HEADERS
# Add custom headers in your code
```

### 7. No Authentication

```properties
auth.type=NO_AUTH
```

## Usage

### Creating a Test Class

```java
package com.api.framework.tests;

import org.aeonbits.owner.ConfigFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.api.framework.config.Environment;
import com.api.framework.util.APIUtility;
import com.api.framework.util.AuthHelper;
import com.api.framework.util.BaseTest;
import com.api.framework.util.ReportUtils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleAPITest extends BaseTest {
    
    private Environment env;
    private AuthHelper authHelper;
    
    @BeforeClass
    public void setup() {
        env = ConfigFactory.create(Environment.class);
        authHelper = new AuthHelper();
        RestAssured.baseURI = env.baseUrl();
        test = extent.createTest("Sample API Test");
        extenttest.set(test);
    }
    
    @Test
    public void testGetRequest() {
        RequestSpecification request = RestAssured.given();
        
        // Apply authentication
        request = authHelper.authenticate(request);
        
        // Execute request
        Response response = APIUtility.executeGetRequestAndLogCurl(request, test);
        
        // Verify response
        response.then().statusCode(200);
        
        // Log response
        ReportUtils.logResponse(test, response.getBody().asString(), true);
    }
    
    @Test
    public void testPostRequest() {
        String requestBody = "{\"key\":\"value\"}";
        
        RequestSpecification request = RestAssured.given()
            .header("Content-Type", "application/json")
            .body(requestBody);
        
        // Apply authentication
        request = authHelper.authenticate(request);
        
        // Execute request
        Response response = APIUtility.executeRequestAndLogCurl(
            APIUtility.POST, request, test);
        
        // Verify response
        response.then().statusCode(201);
        
        // Log response
        ReportUtils.logResponse(test, response.getBody().asString(), true);
    }
}
```

### Using Authentication Programmatically

```java
import com.api.framework.auth.AuthType;
import com.api.framework.auth.AuthenticationManager;
import java.util.HashMap;
import java.util.Map;

// OAuth2 Password Grant
Map<String, String> config = new HashMap<>();
config.put("tokenUrl", "https://auth.example.com");
config.put("tokenUri", "/oauth/token");
config.put("clientId", "client_id");
config.put("clientSecret", "client_secret");
config.put("username", "username");
config.put("password", "password");

AuthenticationManager authManager = AuthenticationManager.create(
    AuthType.OAUTH2_PASSWORD_GRANT, config);

RequestSpecification request = RestAssured.given();
request = authManager.authenticate(request);
```

### Using Different Authentication Types Programmatically

```java
// Basic Auth
Map<String, String> basicConfig = new HashMap<>();
basicConfig.put("username", "user");
basicConfig.put("password", "pass");
AuthenticationManager basicAuth = AuthenticationManager.create(
    AuthType.BASIC_AUTH, basicConfig);

// API Key
Map<String, String> apiKeyConfig = new HashMap<>();
apiKeyConfig.put("apiKey", "your-key");
apiKeyConfig.put("headerName", "X-API-Key");
AuthenticationManager apiKeyAuth = AuthenticationManager.create(
    AuthType.API_KEY, apiKeyConfig);

// Bearer Token
Map<String, String> bearerConfig = new HashMap<>();
bearerConfig.put("token", "your-token");
AuthenticationManager bearerAuth = AuthenticationManager.create(
    AuthType.BEARER_TOKEN, bearerConfig);
```

## Running Tests

### Using Maven

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=SampleAPITest

# Run with specific environment
mvn test -Denv=dev
```

### Using TestNG XML

Create a `testng.xml` file:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="API Test Suite">
    <test name="API Tests">
        <classes>
            <class name="com.api.framework.tests.SampleAPITest"/>
        </classes>
    </test>
</suite>
```

Then run:
```bash
mvn test
```

## Reports

Test execution reports are generated in the `HTMLReport/` directory. Open `HTMLReport/API_AutomationReport.html` in a browser to view detailed test results.

## Configuration

### Environment Properties

Create environment-specific property files (e.g., `dev.properties`, `staging.properties`, `prod.properties`) in `src/main/resources/`.

Set the environment using:
```bash
mvn test -Denv=dev
```

### Slack Integration

To enable Slack notifications:

1. Set `slack.enabled=true` in your properties file
2. Configure `slack.webhook.url` and `slack.channel`
3. Test results will be automatically sent to Slack after test execution

## Utilities

### CommonFunctions

Provides utility methods for:
- Date/time operations
- Random string generation
- File operations
- String comparisons

### JSONHandler

Utilities for:
- Reading JSON files
- Writing to JSON files
- JSON manipulation

### ExcelDataConfig

Read and write test data from Excel files:
```java
ExcelDataConfig excel = new ExcelDataConfig();
String data = excel.getData("Sheet1", 0, 0);
```

## Contributing

This is a generic framework designed to be customized for your specific needs. Feel free to:
- Add new authentication types
- Extend utility classes
- Add new features
- Customize reporting

## License

This framework is provided as-is for API automation purposes.

## Support

For issues or questions, please refer to the code documentation or create an issue in your repository.
