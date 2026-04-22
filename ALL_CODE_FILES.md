# SELENIUM JAVA ECOMMERCE TEST PROJECT - ALL CODE FILES

## 📁 PROJECT STRUCTURE
```
ecommerce-selenium-tests/
├── pom.xml
├── testng.xml
├── setup-dirs.bat
├── README.md
├── SETUP_GUIDE.md
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/
│   │   │   ├── driver/
│   │   │   │   └── DriverFactory.java
│   │   │   └── pages/
│   │   │       ├── LoginPage.java
│   │   │       ├── ProductPage.java
│   │   │       ├── CartPage.java
│   │   │       ├── CheckoutPage.java
│   │   │       └── OrderConfirmationPage.java
│   │   └── resources/
│   │       └── log4j2.xml
│   └── test/
│       └── java/com/ecommerce/
│           └── tests/
│               └── EcommerceWorkflowTest.java
└── logs/
    └── test-execution.log (generated)
```

---

## 🔧 SETUP INSTRUCTIONS

### Option A: Automatic Setup (Recommended)
1. Copy `setup-dirs.bat` to project root
2. Double-click `setup-dirs.bat` to create all directories
3. Copy all Java files to their respective locations
4. Copy XML config files to project root and resources folder

### Option B: Manual Setup
Create these folders manually:
```
mkdir src\main\java\com\ecommerce\driver
mkdir src\main\java\com\ecommerce\pages
mkdir src\test\java\com\ecommerce\tests
mkdir src\main\resources
mkdir logs
```

### Install Dependencies
```bash
mvn clean install
```

### Configure Test Data
Edit: `src/test/java/com/ecommerce/tests/EcommerceWorkflowTest.java`

Change these values to your test data:
```java
private static final String BASE_URL = "https://your-ecommerce-site.com";
private static final String TEST_EMAIL = "testuser@example.com";
private static final String TEST_PASSWORD = "TestPassword123";
private static final String TEST_PRODUCT = "Laptop";
```

### Update Page Locators
For each page class, inspect your website and update the By locators:

Example in LoginPage.java:
```java
// Find element in browser dev tools
// Update this with your site's actual IDs/classes
private By emailInput = By.id("email");  // <- Change to your site's ID
```

### Run Tests
```bash
mvn test
```

---

## 📋 TEST COVERAGE

### Complete Ecommerce Workflow Testing:

✅ User Authentication (Login)
✅ Product Search & Discovery
✅ Product Filtering & Sorting
✅ Add to Cart / Remove from Cart
✅ Cart Management (Quantity Updates)
✅ Checkout Process (Shipping Details)
✅ Payment Entry (Card Details)
✅ Order Placement
✅ Order Confirmation & Verification
✅ Order Tracking

---

## 🎯 KEY CLASSES & METHODS

### DriverFactory
- `initializeDriver(String browser)` - Initialize Chrome/Firefox
- `getDriver()` - Get current WebDriver instance
- `quitDriver()` - Close browser and cleanup

### LoginPage
- `login(email, password)` - Complete login flow
- `isLoginSuccessful()` - Verify login completed
- `getErrorMessage()` - Retrieve login error messages

### ProductPage
- `searchProduct(productName)` - Search for product
- `selectProduct(productName)` - Click product
- `filterByCategory(category)` - Filter products
- `sortProducts(sortType)` - Sort by price/name
- `getProductList()` - Get all displayed products

### CartPage
- `addProductToCart()` - Add item to cart
- `viewCart()` - Open cart page
- `removeItemFromCart(index)` - Delete item
- `updateItemQuantity(index, quantity)` - Change quantity
- `proceedToCheckout()` - Move to checkout

### CheckoutPage
- `enterShippingDetails(...)` - Fill shipping form
- `selectShippingOption(type)` - Choose delivery method
- `enterPaymentDetails(card, expiry, cvv)` - Add payment
- `placeOrder()` - Submit order
- `applyPromoCode(code)` - Apply discount code

### OrderConfirmationPage
- `getOrderNumber()` - Retrieve order ID
- `getConfirmationMessage()` - Get success message
- `getEstimatedDelivery()` - Get delivery date
- `downloadInvoice()` - Download order invoice
- `trackOrder()` - Open order tracking

### EcommerceWorkflowTest
- 10 comprehensive test methods
- Proper test dependencies
- Detailed logging
- Complete test data setup

---

## 🛠️ CUSTOMIZATION EXAMPLES

### Change Browser
In `EcommerceWorkflowTest.java`:
```java
@BeforeClass
public void setup() {
    driver = DriverFactory.initializeDriver("firefox");  // <- Change to firefox
}
```

### Add Custom Test
```java
@Test(priority = 11)
public void testCustomFeature() {
    logger.info("Starting: Custom feature test");
    ProductPage productPage = new ProductPage(driver);
    // Add your test steps
    logger.info("Passed: Custom feature works");
}
```

### Update Element Locator
In any Page class:
```java
// OLD
private By addToCartButton = By.id("addToCartBtn");

// NEW (match your site)
private By addToCartButton = By.xpath("//button[@class='add-to-cart']");
```

### Increase Wait Time
In any Page class:
```java
// OLD (10 seconds)
this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

// NEW (20 seconds for slow sites)
this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
```

---

## 📊 TEST REPORTS

After running tests:
```
target/surefire-reports/
├── EcommerceWorkflowTest.xml
├── emailable-report.html
└── index.html
```

View HTML report in browser:
```
Open: target/surefire-reports/index.html
```

View logs:
```
Open: logs/test-execution.log
```

---

## 🚀 COMMON ISSUES & SOLUTIONS

| Problem | Cause | Solution |
|---------|-------|----------|
| `NoSuchElementException` | Element not found | Update locators in page classes |
| `TimeoutException` | Element takes too long | Increase wait time (Duration.ofSeconds) |
| `StaleElementReferenceException` | Element became invalid | Use explicit waits instead of storing elements |
| `WebDriverException` | Browser download failed | Run `mvn clean install` |
| `Test hangs` | Page waiting forever | Check wait conditions and timeouts |

---

## 💡 BEST PRACTICES IMPLEMENTED

✅ Page Object Model (POM) for maintainability
✅ Explicit waits instead of Thread.sleep()
✅ Proper exception handling
✅ Comprehensive logging with Log4j
✅ Test dependencies with @Test annotations
✅ Clear assertion messages
✅ Resource cleanup in @AfterClass
✅ WebDriver auto-management

---

## 📝 FILE DESCRIPTIONS

| File | Purpose |
|------|---------|
| `pom.xml` | Maven configuration & dependencies |
| `testng.xml` | TestNG test suite configuration |
| `log4j2.xml` | Logging configuration |
| `DriverFactory.java` | WebDriver initialization logic |
| `LoginPage.java` | Login page object & methods |
| `ProductPage.java` | Product catalog & search logic |
| `CartPage.java` | Shopping cart operations |
| `CheckoutPage.java` | Order checkout & payment |
| `OrderConfirmationPage.java` | Order confirmation details |
| `EcommerceWorkflowTest.java` | Main test class with all test methods |

---

## 🔐 SECURITY NOTE

⚠️ This project uses test credentials. For production:
- Use environment variables for credentials
- Never commit real passwords
- Use secure credential management tools
- Example: `String password = System.getenv("TEST_PASSWORD");`

---

Ready to automate! 🎯 Follow the SETUP_GUIDE.md for complete installation.
