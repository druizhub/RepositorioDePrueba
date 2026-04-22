# 🎯 SELENIUM JAVA ECOMMERCE - VISUAL QUICK START

## 📍 YOU ARE HERE

```
d:\Demo\
├─ ✅ Configuration files created (pom.xml, testng.xml, setup-dirs.bat)
├─ ✅ Documentation files created (5 markdown guides)
├─ ✅ Source code files created (7 Java files)
└─ ⏳ Next: Follow 3 simple steps below
```

---

## 3️⃣ SIMPLE STEPS TO RUN TESTS

### STEP 1️⃣: SETUP FOLDERS (Copy & Paste)

```bash
cd d:\Demo
setup-dirs.bat
```

This creates:
```
src/main/java/com/ecommerce/driver/
src/main/java/com/ecommerce/pages/
src/test/java/com/ecommerce/tests/
src/main/resources/
logs/
```

---

### STEP 2️⃣: COPY JAVA FILES

Copy these 7 files to their folders:

```
FROM d:\Demo\                           TO src\ folder
────────────────────────────────────────────────────────────────
DriverFactory.java              →   src/main/java/com/ecommerce/driver/
LoginPage.java                  →   src/main/java/com/ecommerce/pages/
ProductPage.java                →   src/main/java/com/ecommerce/pages/
CartPage.java                   →   src/main/java/com/ecommerce/pages/
CheckoutPage.java               →   src/main/java/com/ecommerce/pages/
OrderConfirmationPage.java       →   src/main/java/com/ecommerce/pages/
EcommerceWorkflowTest.java       →   src/test/java/com/ecommerce/tests/
log4j2.xml                       →   src/main/resources/
```

---

### STEP 3️⃣: CONFIGURE & RUN

#### 3a) Update Test Configuration
Edit: `src/test/java/com/ecommerce/tests/EcommerceWorkflowTest.java`

Find these 4 lines and update with YOUR DATA:
```java
Line 15: private static final String BASE_URL = "https://your-site.com";
Line 16: private static final String TEST_EMAIL = "testuser@example.com";
Line 17: private static final String TEST_PASSWORD = "password123";
Line 18: private static final String TEST_PRODUCT = "Laptop";
```

#### 3b) Update Page Locators
For each page class:
1. Open your ecommerce website in browser
2. Right-click element → Inspect
3. Find the ID or class name
4. Update in page class

Example:
```html
<!-- Your website's HTML -->
<input id="user-email-address" type="email" />

<!-- Update LoginPage.java -->
private By emailInput = By.id("user-email-address");
```

#### 3c) Run Tests
```bash
mvn clean install
mvn test
```

---

## 🎯 BEFORE & AFTER

### BEFORE Running Setup
```
d:\Demo\
├── pom.xml
├── testng.xml
├── setup-dirs.bat
├── README.md
├── QUICK_REFERENCE.md
└── [7 Java files]
```

### AFTER Running Setup
```
d:\Demo\
├── pom.xml
├── testng.xml
├── setup-dirs.bat
├── README.md
├── QUICK_REFERENCE.md
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/driver/DriverFactory.java
│   │   ├── java/com/ecommerce/pages/[5 Page files]
│   │   └── resources/log4j2.xml
│   └── test/java/com/ecommerce/tests/EcommerceWorkflowTest.java
└── logs/test-execution.log
```

---

## 📋 QUICK CONFIGURATION CHECKLIST

- [ ] Step 1: Run setup-dirs.bat
- [ ] Step 2: Copy Java files to src/ folders
- [ ] Step 3: Update BASE_URL in EcommerceWorkflowTest.java
- [ ] Step 4: Update TEST_EMAIL in EcommerceWorkflowTest.java
- [ ] Step 5: Update TEST_PASSWORD in EcommerceWorkflowTest.java
- [ ] Step 6: Update TEST_PRODUCT in EcommerceWorkflowTest.java
- [ ] Step 7: Update all page locators (inspect website)
- [ ] Step 8: Run mvn clean install
- [ ] Step 9: Run mvn test
- [ ] Step 10: Check target/surefire-reports/index.html

---

## 🔍 HOW TO FIND LOCATORS

### For Chrome/Edge Browser:

1. **Open website**
   ```
   https://your-ecommerce-site.com
   ```

2. **Right-click on element**
   ```
   (e.g., Email input field)
   Select: "Inspect" or "Inspect Element"
   ```

3. **Find the ID or class**
   ```html
   <!-- Example: -->
   <input id="email-field" class="form-control" type="text" />
               ^^^^^^^^^^^^^ Use this
   ```

4. **Update Page Class**
   ```java
   // In LoginPage.java
   private By emailInput = By.id("email-field");
   ```

### Common Locator Types:
```java
By.id("elementId")                          // ← Most reliable
By.className("className")
By.cssSelector(".class-name")
By.xpath("//button[@class='submit']")       // ← Most flexible
By.linkText("Click Here")
By.name("fieldName")
```

---

## 💻 FULL COMMAND REFERENCE

```bash
# Navigate to project
cd d:\Demo

# Install all dependencies
mvn clean install

# Run all tests
mvn test

# Run one test
mvn test -Dtest=EcommerceWorkflowTest#testUserLogin

# Run tests by pattern
mvn test -Dtest=EcommerceWorkflowTest#test*

# Skip tests during build
mvn clean install -DskipTests

# View HTML report (after tests run)
start target/surefire-reports/index.html

# View test logs
type logs/test-execution.log

# Clean project
mvn clean

# Rebuild project
mvn rebuild
```

---

## 🧪 TEST METHODS AVAILABLE

After setup, you'll have these 10+ tests:

```
1. testUserLogin              - Login authentication
2. testProductSearch          - Product search
3. testAddToCart              - Add items to cart
4. testCheckoutProcess        - Checkout workflow
5. testPaymentEntry           - Payment details
6. testOrderPlacement         - Place order
7. testOrderConfirmation      - Verify order
8. testProductFiltering       - Filter products
9. testProductSorting         - Sort products
10. testRemoveFromCart        - Remove from cart
```

Run individual test:
```bash
mvn test -Dtest=EcommerceWorkflowTest#testUserLogin
```

---

## 🎓 PAGE OBJECTS EXPLAINED

Each page has its own class with:

```java
// LoginPage.java example

public class LoginPage {
    // Store page elements
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("loginBtn");
    
    // Methods for user interactions
    public void enterEmail(String email) { ... }
    public void enterPassword(String password) { ... }
    public void clickLogin() { ... }
    
    // Methods for assertions
    public boolean isLoginSuccessful() { ... }
    public String getErrorMessage() { ... }
}
```

---

## 📊 EXPECTED OUTPUT

### When you run: `mvn test`

```
-----------------------------------------------------------
 T E S T S
-----------------------------------------------------------
Running com.ecommerce.tests.EcommerceWorkflowTest
Starting: User login test
Passed: User successfully logged in
Starting: Product search test
Passed: Product found successfully
Starting: Add to cart test
Passed: Product added to cart successfully
...
Results :
Tests run: 10, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
-----------------------------------------------------------

Generated Reports:
target/surefire-reports/index.html
logs/test-execution.log
```

---

## 🚨 COMMON ERRORS & FIXES

### ❌ Error: `NoSuchElementException`
**Cause:** Locator doesn't match your website
**Fix:** Inspect element and update By.id() or By.className()

### ❌ Error: `TimeoutException`
**Cause:** Element takes too long to load
**Fix:** Increase wait time - change Duration.ofSeconds(10) to (20)

### ❌ Error: `WebDriverException`
**Cause:** Browser driver not found
**Fix:** Run mvn clean install to download driver

### ❌ Error: `mvn: command not found`
**Cause:** Maven not installed
**Fix:** Install Maven from maven.apache.org

### ❌ Error: `JAVA_HOME not set`
**Cause:** Java not in system PATH
**Fix:** Install Java 11+ and add to PATH

---

## ✅ SUCCESS INDICATORS

You'll know it's working when you see:

```bash
✓ BUILD SUCCESS
✓ Tests run: 10
✓ Failures: 0
✓ target/surefire-reports/index.html exists
✓ logs/test-execution.log has entries
✓ Browser opened and closed automatically
```

---

## 📚 DOCUMENTATION GUIDE

Read in this order:

1. **This file (VISUAL_QUICK_START.md)** ← You are here!
2. **INDEX.md** - Overview
3. **QUICK_REFERENCE.md** - Code snippets
4. **SETUP_GUIDE.md** - Detailed setup
5. **README.md** - Full documentation

---

## 🎉 YOU'RE READY!

Everything you need is created. Just:

```bash
✓ Step 1: Run setup-dirs.bat
✓ Step 2: Copy Java files
✓ Step 3: Update configuration
✓ Step 4: mvn clean install
✓ Step 5: mvn test
```

**That's it! Happy testing! 🚀**

---

## 💡 TIPS & TRICKS

### Tip 1: Update Multiple Locators Faster
- Use Find & Replace in your IDE
- Replace "By.id" with your new locators

### Tip 2: Debug Test Failures
- Check logs/test-execution.log first
- Use browser DevTools to verify selectors
- Add logger.info() statements in page classes

### Tip 3: Run Tests in Parallel
- Modify pom.xml surefire plugin
- Add parallel=true parameter

### Tip 4: Take Screenshots on Failure
- Add screenshot capability to DriverFactory
- Helps with debugging visual issues

### Tip 5: Use Different Test Browsers
- Change: DriverFactory.initializeDriver("firefox")
- Or create test parameter for browser selection

---

**Questions? Open QUICK_REFERENCE.md or INDEX.md**

**Ready to test? Run: `mvn clean install && mvn test`**

Happy Testing! 🎯✨
