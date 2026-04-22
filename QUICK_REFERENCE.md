# SELENIUM JAVA ECOMMERCE - QUICK REFERENCE

## 🚀 GET STARTED IN 5 MINUTES

### Step 1: Run Setup
```bash
cd d:\Demo
setup-dirs.bat
```

### Step 2: Create Java Files
Copy all Java source code files from this folder to their respective src/ directories:
- DriverFactory.java → src/main/java/com/ecommerce/driver/
- LoginPage.java → src/main/java/com/ecommerce/pages/
- ProductPage.java → src/main/java/com/ecommerce/pages/
- CartPage.java → src/main/java/com/ecommerce/pages/
- CheckoutPage.java → src/main/java/com/ecommerce/pages/
- OrderConfirmationPage.java → src/main/java/com/ecommerce/pages/
- EcommerceWorkflowTest.java → src/test/java/com/ecommerce/tests/

### Step 3: Create Config Files
- log4j2.xml → src/main/resources/

### Step 4: Update Config
Edit EcommerceWorkflowTest.java - update these 4 lines:
```java
private static final String BASE_URL = "YOUR_URL";
private static final String TEST_EMAIL = "YOUR_EMAIL";
private static final String TEST_PASSWORD = "YOUR_PASSWORD";
private static final String TEST_PRODUCT = "YOUR_PRODUCT";
```

### Step 5: Update Locators
For each Page class, inspect your website and update the By.id() values

### Step 6: Run Tests
```bash
mvn clean install
mvn test
```

---

## 🔍 INSPECT ELEMENT GUIDE

To find correct locators for your site:

1. Open website in Chrome
2. Right-click on element → Inspect
3. Find the `id`, `class`, or other attribute
4. Update in corresponding Page class

### Example:
```html
<!-- Website HTML -->
<input id="user-email" class="form-input" type="text" />

<!-- Update in LoginPage.java -->
private By emailInput = By.id("user-email");
```

### Locator Types:
```java
By.id("elementId")                    // By ID
By.className("className")              // By class name
By.xpath("//button[@class='btn']")    // By XPath
By.cssSelector(".btn.submit")         // By CSS
By.linkText("Click here")             // By link text
By.name("fieldName")                  // By name attribute
```

---

## 📝 ALL JAVA FILES CONTENT

### 1️⃣ DriverFactory.java
```java
package com.ecommerce.driver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static WebDriver driver;
    
    public static WebDriver initializeDriver(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        return driver;
    }
    
    public static void quitDriver() {
        if (driver != null) driver.quit();
    }
}
```

### 2️⃣ LoginPage.java
```java
package com.ecommerce.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    private By emailInput = By.id("email");      // UPDATE THIS
    private By passwordInput = By.id("password"); // UPDATE THIS
    private By loginButton = By.id("loginBtn");  // UPDATE THIS
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput))
            .sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }
    
    public boolean isLoginSuccessful() {
        try {
            wait.until(ExpectedConditions.urlContains("dashboard"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
```

### 3️⃣ ProductPage.java
```java
package com.ecommerce.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    private By searchBox = By.id("searchInput");      // UPDATE
    private By searchButton = By.id("searchBtn");     // UPDATE
    private By productList = By.className("product-item"); // UPDATE
    
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public void searchProduct(String product) {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        search.sendKeys(product);
        driver.findElement(searchButton).click();
    }
    
    public List<WebElement> getProductList() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productList));
    }
}
```

### 4️⃣ CartPage.java
```java
package com.ecommerce.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    private By addToCartButton = By.id("addToCartBtn");      // UPDATE
    private By cartIcon = By.className("cart-icon");         // UPDATE
    private By removeButton = By.className("remove-btn");    // UPDATE
    
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public void addProductToCart() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        btn.click();
    }
    
    public void viewCart() {
        driver.findElement(cartIcon).click();
    }
    
    public void removeItemFromCart(int index) {
        List<WebElement> buttons = driver.findElements(removeButton);
        if (index < buttons.size()) buttons.get(index).click();
    }
}
```

### 5️⃣ CheckoutPage.java
```java
package com.ecommerce.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    private By firstNameInput = By.id("firstName");    // UPDATE
    private By cardNumberInput = By.id("cardNumber");  // UPDATE
    private By placeOrderButton = By.id("placeOrderBtn"); // UPDATE
    
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public void enterShippingDetails(String first, String last, String addr, 
                                     String city, String postal, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(first);
        // Add more fields similarly
    }
    
    public void placeOrder() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
        btn.click();
    }
}
```

### 6️⃣ OrderConfirmationPage.java
```java
package com.ecommerce.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class OrderConfirmationPage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    private By orderNumber = By.id("orderNumber");  // UPDATE
    private By confirmationMessage = By.className("confirmation-message"); // UPDATE
    
    public OrderConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public String getOrderNumber() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(orderNumber));
        return element.getText();
    }
    
    public boolean isConfirmationPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(orderNumber));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
```

### 7️⃣ EcommerceWorkflowTest.java (Test Class)
```java
package com.ecommerce.tests;
import com.ecommerce.driver.DriverFactory;
import com.ecommerce.pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EcommerceWorkflowTest {
    private WebDriver driver;
    private static final Logger logger = LogManager.getLogger(EcommerceWorkflowTest.class);
    
    private static final String BASE_URL = "https://your-site.com";           // UPDATE
    private static final String TEST_EMAIL = "testuser@example.com";          // UPDATE
    private static final String TEST_PASSWORD = "TestPassword123";            // UPDATE
    private static final String TEST_PRODUCT = "Laptop";                      // UPDATE
    
    @BeforeClass
    public void setup() {
        driver = DriverFactory.initializeDriver("chrome");
        logger.info("Browser initialized");
    }
    
    @Test(priority = 1)
    public void testUserLogin() {
        logger.info("Testing user login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage(BASE_URL + "/login");
        loginPage.login(TEST_EMAIL, TEST_PASSWORD);
        assert loginPage.isLoginSuccessful() : "Login failed";
        logger.info("Login successful");
    }
    
    @Test(priority = 2, dependsOnMethods = {"testUserLogin"})
    public void testProductSearch() {
        logger.info("Testing product search");
        ProductPage productPage = new ProductPage(driver);
        productPage.navigateToProducts(BASE_URL + "/products");
        productPage.searchProduct(TEST_PRODUCT);
        logger.info("Product search complete");
    }
    
    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
        logger.info("Browser closed");
    }
}
```

---

## 🎯 COMMANDS

```bash
# Install all dependencies
mvn clean install

# Run all tests
mvn test

# Run single test
mvn test -Dtest=EcommerceWorkflowTest#testUserLogin

# View test reports
start target/surefire-reports/index.html

# View logs
type logs/test-execution.log
```

---

## ⚡ COMMON UPDATES NEEDED

| Item | File | Change |
|------|------|--------|
| Website URL | EcommerceWorkflowTest.java | Line 15: `BASE_URL` |
| Test Email | EcommerceWorkflowTest.java | Line 16: `TEST_EMAIL` |
| Test Password | EcommerceWorkflowTest.java | Line 17: `TEST_PASSWORD` |
| Product Name | EcommerceWorkflowTest.java | Line 18: `TEST_PRODUCT` |
| Login Email Field | LoginPage.java | Line 13: `emailInput` |
| Login Pass Field | LoginPage.java | Line 14: `passwordInput` |
| Login Button | LoginPage.java | Line 15: `loginButton` |
| Search Box | ProductPage.java | Line 13: `searchBox` |
| Cart Icon | CartPage.java | Line 15: `cartIcon` |
| Checkout Button | CheckoutPage.java | Line 13: `placeOrderButton` |

---

## 📞 SUPPORT

For WebDriver issues: Run `mvn clean install`
For locator issues: Inspect element on your website
For test failures: Check logs in `logs/test-execution.log`

---

Happy Testing! 🚀
