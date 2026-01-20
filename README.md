# Unified Testing Framework

A comprehensive Selenium-based testing framework supporting **UI**, **API**, **Database**, and **Mobile** tests in a single repository.

## 🎯 Features

- **Multi-Platform Testing**: Web UI, API, Database, and Mobile (Appium) in one framework
- **Design Patterns**: Singleton, Factory, Page Object Model, Fluent Interface
- **Parallel Execution**: TestNG-based parallel test execution
- **Rich Reporting**: ExtentReports with screenshots and detailed logs
- **Configuration Management**: Centralized config.properties for environment management
- **Thread-Safe**: ThreadLocal implementation for parallel runs

## 🏗️ Framework Architecture

### Design Patterns Used

1. **Singleton Pattern**
   - `ConfigReader`: Single instance for configuration management
   - `ExtentReportManager`: Unified reporting across all test types
   - `DriverManager`: Thread-local driver instance per test

2. **Factory Pattern**
   - `DriverFactory`: Creates WebDriver instances (Chrome, Firefox, Edge)
   - `MobileDriverFactory`: Creates AppiumDriver instances (Android, iOS)

3. **Page Object Model (POM)**
   - `BasePage`: Common page operations and waits
   - Page classes: `LoginPage`, `ProductsPage`
   - Fluent interface for method chaining

4. **Observer Pattern**
   - TestNG Listeners integrated via `BaseTest`
   - Automatic screenshot capture on failure

## 📁 Project Structure

```
FrameworkDesign/
├── src/
│   ├── main/
│   │   ├── java/com/framework/
│   │   │   ├── driver/
│   │   │   │   ├── DriverManager.java          # Thread-safe driver management
│   │   │   │   ├── DriverFactory.java          # Web driver factory
│   │   │   │   └── MobileDriverFactory.java    # Appium driver factory
│   │   │   ├── pages/
│   │   │   │   ├── BasePage.java               # Base page with common methods
│   │   │   │   ├── LoginPage.java              # Login page object
│   │   │   │   └── ProductsPage.java           # Products page object
│   │   │   ├── api/
│   │   │   │   └── ApiClient.java              # RestAssured wrapper
│   │   │   ├── db/
│   │   │   │   └── DatabaseManager.java        # JDBC database operations
│   │   │   ├── utils/
│   │   │   │   ├── ConfigReader.java           # Configuration reader
│   │   │   │   └── ScreenshotUtils.java        # Screenshot utility
│   │   │   └── reporting/
│   │   │       └── ExtentReportManager.java    # Extent reports manager
│   │   └── resources/
│   │       └── config.properties               # Configuration file
│   └── test/
│       ├── java/com/tests/
│       │   ├── BaseTest.java                   # Base test class
│       │   ├── ui/
│       │   │   └── LoginTest.java              # UI test examples
│       │   ├── api/
│       │   │   └── UserApiTest.java            # API test examples
│       │   ├── db/
│       │   │   └── DatabaseTest.java           # Database test examples
│       │   └── mobile/
│       │       └── MobileLoginTest.java        # Mobile test stub
│       └── resources/
│           └── testng.xml                      # TestNG suite configuration
├── pom.xml                                     # Maven dependencies
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6+
- Chrome/Firefox/Edge browser
- (Optional) Appium Server for mobile tests

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd FrameworkDesign
```

2. Install dependencies:
```bash
mvn clean install -DskipTests
```

### Configuration

Edit `src/main/resources/config.properties` to customize:

```properties
# Browser Configuration
browser=chrome
headless=false

# Environment
base.url=https://www.saucedemo.com
api.base.url=https://jsonplaceholder.typicode.com

# Database
db.url=jdbc:sqlite:test.db

# Mobile (requires Appium server)
mobile.platform=android
mobile.device.name=emulator-5554
```

## ▶️ Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Suite
```bash
# UI Tests only
mvn test -Dtest=LoginTest

# API Tests only
mvn test -Dtest=UserApiTest

# Database Tests only
mvn test -Dtest=DatabaseTest

# Mobile Tests only
mvn test -Dtest=MobileLoginTest
```

### Run with Different Browser
```bash
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Run in Headless Mode
```bash
mvn test -Dheadless=true
```

## 📊 Reports

After test execution, reports are generated:

- **ExtentReport**: `test-output/extent-report.html`
- **Screenshots**: `test-output/screenshots/`
- **TestNG Report**: `test-output/index.html`

Open the ExtentReport in a browser for detailed test execution results with screenshots.

## 🧪 Test Examples

### UI Test (Page Object Model)
```java
LoginPage loginPage = new LoginPage();
loginPage.open()
    .enterUsername("standard_user")
    .enterPassword("secret_sauce")
    .clickLogin();
```

### API Test (RestAssured)
```java
ApiClient apiClient = new ApiClient();
Response response = apiClient.get("/users");
Assert.assertEquals(response.getStatusCode(), 200);
```

### Database Test (JDBC)
```java
DatabaseManager dbManager = new DatabaseManager();
dbManager.connect();
List<Map<String, Object>> results = dbManager.executeQuery("SELECT * FROM users");
Assert.assertTrue(results.size() > 0);
```

### Mobile Test (Appium - requires setup)
```java
// Note: Mobile tests require Appium server and device/emulator
AppiumDriver driver = MobileDriverFactory.createMobileDriver();
// Perform mobile-specific operations
```

## 🎨 Design Pattern Benefits

### Why These Patterns?

1. **Singleton (ConfigReader, ExtentReportManager)**
   - Single source of truth for configuration
   - Unified reporting across all test types
   - Resource optimization

2. **Factory (DriverFactory, MobileDriverFactory)**
   - Easy to add new browsers/platforms
   - Centralized driver configuration
   - Clean separation of concerns

3. **Page Object Model**
   - Improved maintainability
   - Reusable page components
   - Reduced code duplication
   - Better readability with fluent interface

4. **ThreadLocal in DriverManager**
   - Thread-safe parallel execution
   - Isolated driver instances per test
   - Prevents cross-test interference

## 🔧 Extending the Framework

### Adding a New Page Object
```java
public class NewPage extends BasePage {
    @FindBy(id = "element-id")
    private WebElement element;
    
    public NewPage performAction() {
        click(element);
        return this;
    }
}
```

### Adding a New Test Type
1. Create test class extending `BaseTest` (for UI) or standalone
2. Add to `testng.xml`
3. Use `ExtentReportManager` for logging

### Adding New Browser Support
Modify `DriverFactory.createDriver()` to add new browser case.

## 📝 Best Practices

- Use Page Objects for UI elements
- Add explicit waits in BasePage methods
- Log test steps using ExtentReports
- Capture screenshots on failures
- Use fluent interface for readable tests
- Keep configuration externalized

## 🤝 Contributing

1. Fork the repository
2. Create feature branch
3. Follow existing design patterns
4. Add tests for new features
5. Submit pull request

## 📄 License

This project is licensed under the MIT License.

## 👤 Author

**Saran Kumar** - Framework designed as a demonstration of multi-platform testing capabilities.

---

**Note**: Mobile test structure is verified and demonstrated in this framework. However, actual Appium server and device/emulator are required for real test execution.
