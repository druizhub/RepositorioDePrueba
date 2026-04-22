# ECommerce Selenium Automation Tests

This project contains automated test scripts for ecommerce workflows using Selenium WebDriver with Java and Maven.

## Project Structure

```
src/
├── main/
│   ├── java/com/ecommerce/
│   │   ├── driver/
│   │   │   └── DriverFactory.java         # WebDriver initialization
│   │   └── pages/
│   │       ├── LoginPage.java             # Login page object model
│   │       ├── ProductPage.java           # Product browsing page
│   │       ├── CartPage.java              # Shopping cart page
│   │       ├── CheckoutPage.java          # Checkout process page
│   │       └── OrderConfirmationPage.java # Order confirmation page
│   └── resources/
│       └── log4j2.xml                     # Logging configuration
└── test/
    └── java/com/ecommerce/
        └── tests/
            └── EcommerceWorkflowTest.java # Main test class
```

## Test Workflows Covered

1. **User Login** - Authenticate user with credentials
2. **Product Search** - Search and find products
3. **Add to Cart** - Add products to shopping cart
4. **Checkout Process** - Enter shipping information
5. **Payment Entry** - Add payment details
6. **Order Placement** - Complete and place order
7. **Order Confirmation** - Verify order confirmation
8. **Product Filtering** - Filter products by category
9. **Product Sorting** - Sort products by price/name
10. **Remove from Cart** - Remove items from cart

## Setup Instructions

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- Chrome or Firefox browser

### Installation

1. Navigate to project directory:
```bash
cd ecommerce-selenium-tests
```

2. Install dependencies:
```bash
mvn clean install
```

## Configuration

### Update Base URL and Test Data

Edit `src/test/java/com/ecommerce/tests/EcommerceWorkflowTest.java`:

```java
private static final String BASE_URL = "https://your-ecommerce-site.com";
private static final String TEST_EMAIL = "testuser@example.com";
private static final String TEST_PASSWORD = "TestPassword123";
private static final String TEST_PRODUCT = "Laptop";
```

### Update Page Locators

Update locators in page object classes to match your site's HTML structure:

- `LoginPage.java` - Login form locators
- `ProductPage.java` - Product list locators
- `CartPage.java` - Cart item locators
- `CheckoutPage.java` - Checkout form locators
- `OrderConfirmationPage.java` - Confirmation page locators

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run specific test:
```bash
mvn test -Dtest=EcommerceWorkflowTest#testUserLogin
```

### Run with custom test suite:
```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Test Reports

Test reports are generated in: `target/surefire-reports/`

## Logging

Logs are written to:
- Console output
- `logs/test-execution.log` file

## Page Object Model Pattern

This project uses the Page Object Model (POM) pattern which:
- Separates page logic from test logic
- Makes tests more maintainable
- Reduces code duplication
- Improves readability

## Dependencies

- **Selenium WebDriver 4.15.0** - Web automation framework
- **WebDriverManager 5.6.3** - Automatic driver management
- **TestNG 7.8.1** - Testing framework
- **Log4j 2.20.0** - Logging framework

## Best Practices

1. Use explicit waits instead of implicit waits
2. Follow Page Object Model pattern
3. Use meaningful test names
4. Add proper logging for debugging
5. Handle test dependencies with `@Test(dependsOnMethods)`
6. Update locators when page structure changes
7. Use data-driven testing for multiple scenarios

## Troubleshooting

### Browser not starting
- Update WebDriver: `mvn clean install`
- Check browser version compatibility
- Verify browser is installed

### Element not found
- Update locators to match current page structure
- Increase wait times if elements load slowly
- Check for dynamic element IDs/classes

### Test failures
- Check log files in `logs/` directory
- Verify test data (email, password, URLs)
- Take screenshots on failure (add screenshot capability)

## Contributing

When adding new tests:
1. Create corresponding page object class
2. Add locators as class variables
3. Add methods for user interactions
4. Write tests with clear naming and logging
5. Update this README with new test descriptions

## License

This project is private and for testing purposes only.
