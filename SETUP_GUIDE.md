# Complete Selenium Java Ecommerce Test Project

## Quick Start

### Step 1: Setup Project Structure
Run this batch file to create all necessary directories:

```batch
setup-dirs.bat
```

Or manually create these folders:
```
src/main/java/com/ecommerce/driver/
src/main/java/com/ecommerce/pages/
src/test/java/com/ecommerce/tests/
src/main/resources/
logs/
```

### Step 2: Install Maven Dependencies
```bash
mvn clean install
```

### Step 3: Update Configuration
Edit `src/test/java/com/ecommerce/tests/EcommerceWorkflowTest.java` and update:
- `BASE_URL` - Your ecommerce website URL
- `TEST_EMAIL` - Test user email
- `TEST_PASSWORD` - Test user password
- `TEST_PRODUCT` - Product name to test

### Step 4: Update Page Locators
For each page class, update the locators (By.id, By.className, etc.) to match your website's HTML elements.

### Step 5: Run Tests
```bash
mvn test
```

---

## Project Files Overview

### 1. **pom.xml** (Already created)
Maven configuration with all dependencies including:
- Selenium WebDriver 4.15.0
- WebDriverManager 5.6.3 (auto driver management)
- TestNG 7.8.1
- Log4j 2.20.0

### 2. **testng.xml** (Already created)
TestNG test suite configuration file

### 3. **Core Files to Create**

#### DriverFactory.java
**Location:** `src/main/java/com/ecommerce/driver/DriverFactory.java`
- Manages WebDriver initialization
- Supports Chrome and Firefox browsers
- Automatic WebDriver download via WebDriverManager

#### Page Object Classes
**Locations:** `src/main/java/com/ecommerce/pages/`

**LoginPage.java**
- Email/password input handling
- Login button click
- Login success verification
- Error message retrieval

**ProductPage.java**
- Product search functionality
- Product listing and selection
- Filter by category
- Sort products
- Get product prices

**CartPage.java**
- Add products to cart
- View cart
- Get cart item count
- Remove items
- Update quantities
- Proceed to checkout

**CheckoutPage.java**
- Enter shipping details (name, address, city, postal code, phone)
- Select shipping method
- Enter payment details (card number, expiry, CVV)
- Apply promo codes
- Place order

**OrderConfirmationPage.java**
- Get order number
- Retrieve confirmation message
- Get order date and estimated delivery
- Download invoice
- Track order

#### Test Class
**Location:** `src/test/java/com/ecommerce/tests/EcommerceWorkflowTest.java`

**Test Methods:**
1. `testUserLogin()` - Login with credentials
2. `testProductSearch()` - Search for products
3. `testAddToCart()` - Add products to cart
4. `testCheckoutProcess()` - Enter shipping info
5. `testPaymentEntry()` - Enter payment details
6. `testOrderPlacement()` - Complete order
7. `testOrderConfirmation()` - Verify order confirmation
8. `testProductFiltering()` - Filter products
9. `testProductSorting()` - Sort products
10. `testRemoveFromCart()` - Remove items from cart

#### Logger Configuration
**Location:** `src/main/resources/log4j2.xml`
- Console logging
- File logging to `logs/test-execution.log`

---

## Key Features

✅ **Page Object Model (POM)** - Clean separation of page elements and test logic
✅ **Explicit Waits** - Proper synchronization with WebDriverWait
✅ **Logging** - Detailed logging for debugging
✅ **WebDriver Management** - Automatic driver download and management
✅ **Test Dependencies** - Tests run in correct order
✅ **Comprehensive Workflows** - Full ecommerce user journey testing
✅ **Maven Build** - Easy project setup and execution
✅ **Multiple Browsers** - Support for Chrome and Firefox

---

## Customization Guide

### Updating Locators for Your Site

1. **Open your ecommerce site in browser**
2. **Right-click** on an element → Inspect
3. **Copy the ID, class name, or CSS selector**
4. **Update the locators** in page classes

Example - LoginPage.java:
```java
// BEFORE (generic locators)
private By emailInput = By.id("email");

// AFTER (your site's locators)
private By emailInput = By.id("user-email-field");
```

### Adding More Tests

1. Create new test method in `EcommerceWorkflowTest.java`
2. Add `@Test` annotation with priority
3. Use existing page objects or create new ones
4. Add logging statements

Example:
```java
@Test(priority = 11)
public void testWishlistFeature() {
    logger.info("Starting: Wishlist test");
    ProductPage productPage = new ProductPage(driver);
    productPage.navigateToProducts(BASE_URL + "/products");
    productPage.addToWishlist("ProductName");
    logger.info("Passed: Product added to wishlist");
}
```

---

## Troubleshooting

| Issue | Solution |
|-------|----------|
| `ElementNotFoundException` | Update locators in page classes to match your site |
| `TimeoutException` | Increase wait duration in page classes (Duration.ofSeconds) |
| `Browser doesn't launch` | Run `mvn clean install` to update WebDriver |
| `Tests failing on your site` | Verify test data (email, password, product names) is correct |

---

## Running Specific Tests

```bash
# Run single test
mvn test -Dtest=EcommerceWorkflowTest#testUserLogin

# Run tests matching pattern
mvn test -Dtest=EcommerceWorkflowTest#test*

# Run with specific browser (modify test code)
# Change: DriverFactory.initializeDriver("chrome") to "firefox"
```

---

## Dependencies Included

- **Selenium WebDriver** - Web automation framework
- **WebDriverManager** - Automatic ChromeDriver/FirefoxDriver management
- **TestNG** - Testing framework
- **Log4j** - Logging library
- **Maven Surefire** - Test execution plugin

---

## Next Steps

1. ✅ Run `setup-dirs.bat` to create folder structure
2. ✅ Copy all Java files to their respective locations
3. ✅ Copy XML configuration files
4. ✅ Update BASE_URL and credentials in test class
5. ✅ Inspect your site and update all locators
6. ✅ Run `mvn clean install`
7. ✅ Run `mvn test` to execute tests

Happy testing! 🚀
