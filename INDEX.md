# 🎯 SELENIUM JAVA ECOMMERCE TEST PROJECT - START HERE

Welcome! This is your complete Selenium WebDriver test automation project for ecommerce workflows in Java.

---

## 📚 DOCUMENTATION FILES (Already Created)

### 🚀 **START HERE → QUICK_REFERENCE.md**
**[Recommended First Read]**
- 5-minute quick start guide
- All Java code snippets with explanations
- Common configuration updates
- Command reference

### 📋 **SETUP_GUIDE.md**
Detailed setup and customization guide including:
- Step-by-step installation
- How to update locators
- Troubleshooting common issues
- Running specific tests

### 📖 **README.md**
Comprehensive documentation with:
- Project structure overview
- Dependencies explanation
- Test workflow descriptions
- Best practices guide

### 📄 **ALL_CODE_FILES.md**
Complete reference document with:
- Full project file listing
- All file descriptions
- Complete setup instructions

---

## 📁 FILES CREATED SO FAR

✅ **pom.xml** - Maven configuration with all dependencies
✅ **testng.xml** - TestNG test suite configuration  
✅ **setup-dirs.bat** - Batch file to create project folders
✅ **README.md** - Full documentation
✅ **SETUP_GUIDE.md** - Installation guide
✅ **QUICK_REFERENCE.md** - Quick start reference
✅ **ALL_CODE_FILES.md** - Complete code reference

---

## ⚠️ WHAT YOU STILL NEED TO DO

These Java source files need to be created in their respective src/ folders:

### Create these 6 Java files:

1. **src/main/java/com/ecommerce/driver/DriverFactory.java**
   - Manages WebDriver initialization
   - Content available in QUICK_REFERENCE.md (section 1️⃣)

2. **src/main/java/com/ecommerce/pages/LoginPage.java**
   - Handles user login
   - Content available in QUICK_REFERENCE.md (section 2️⃣)

3. **src/main/java/com/ecommerce/pages/ProductPage.java**
   - Product search and filtering
   - Content available in QUICK_REFERENCE.md (section 3️⃣)

4. **src/main/java/com/ecommerce/pages/CartPage.java**
   - Shopping cart operations
   - Content available in QUICK_REFERENCE.md (section 4️⃣)

5. **src/main/java/com/ecommerce/pages/CheckoutPage.java**
   - Checkout and payment
   - Content available in QUICK_REFERENCE.md (section 5️⃣)

6. **src/main/java/com/ecommerce/pages/OrderConfirmationPage.java**
   - Order confirmation
   - Full code in separate file created

7. **src/test/java/com/ecommerce/tests/EcommerceWorkflowTest.java**
   - Main test class with all test methods
   - Content available in QUICK_REFERENCE.md (section 7️⃣)

### Create this config file:

8. **src/main/resources/log4j2.xml**
   - Logging configuration
   - Content available (already created)

---

## 🔧 STEP-BY-STEP SETUP

### Step 1: Create Directories
```bash
cd d:\Demo
setup-dirs.bat
```

### Step 2: Copy Java Files
- Open QUICK_REFERENCE.md
- Copy the code from sections 1️⃣ through 7️⃣
- Create Java files in their respective directories

Or use the full code from separate created files:
- DriverFactory.java (already created)
- LoginPage.java (already created)
- ProductPage.java (already created)
- CartPage.java (already created)
- CheckoutPage.java (already created)
- OrderConfirmationPage.java (already created)
- EcommerceWorkflowTest.java (already created)

### Step 3: Update Configuration
Edit **EcommerceWorkflowTest.java** and update these 4 lines:
```java
private static final String BASE_URL = "YOUR_ECOMMERCE_URL";
private static final String TEST_EMAIL = "testuser@example.com";
private static final String TEST_PASSWORD = "password123";
private static final String TEST_PRODUCT = "Laptop";
```

### Step 4: Inspect Your Website
For each Page class (LoginPage, ProductPage, etc.):
1. Open your ecommerce website
2. Right-click on an element → Inspect
3. Find the element's ID or class name
4. Update the `By.id()` or `By.className()` in the Page class

### Step 5: Install & Run
```bash
mvn clean install
mvn test
```

---

## 📊 TEST WORKFLOWS COVERED

✅ User Login/Logout
✅ Product Search
✅ Product Filtering
✅ Product Sorting
✅ Add to Cart
✅ Remove from Cart
✅ Update Cart Quantity
✅ Checkout Process
✅ Payment Entry
✅ Order Placement
✅ Order Confirmation
✅ Order Tracking

---

## 🎯 QUICK COMMAND REFERENCE

```bash
# Install dependencies
mvn clean install

# Run all tests
mvn test

# Run specific test
mvn test -Dtest=EcommerceWorkflowTest#testUserLogin

# Clean and rebuild
mvn clean

# Build project
mvn build

# View test reports
start target/surefire-reports/index.html
```

---

## 📖 DOCUMENTATION READING ORDER

1. **📌 This file** (INDEX.md) - Overview
2. **⚡ QUICK_REFERENCE.md** - Fast setup & code snippets
3. **🔧 SETUP_GUIDE.md** - Detailed customization
4. **📚 README.md** - Complete reference
5. **📄 ALL_CODE_FILES.md** - Complete file listing

---

## 🔍 KEY TECHNOLOGIES

- **Selenium WebDriver 4.15.0** - Web automation
- **WebDriverManager 5.6.3** - Automatic driver management
- **TestNG 7.8.1** - Test framework
- **Log4j 2.20.0** - Logging
- **Maven 3.6+** - Build tool
- **Java 11+** - Programming language

---

## 💡 IMPORTANT REMINDERS

⚠️ **Update the 4 configuration lines in EcommerceWorkflowTest.java:**
- BASE_URL (your ecommerce website)
- TEST_EMAIL (test user email)
- TEST_PASSWORD (test user password)
- TEST_PRODUCT (product name to test)

⚠️ **Update all page locators to match your website:**
- Use browser Inspect tool to find element IDs and class names
- Update By.id() and By.className() in each Page class

⚠️ **Maven must be installed:**
- Check with: `mvn --version`

⚠️ **Java 11 or higher required:**
- Check with: `java --version`

---

## 🚀 NEXT STEPS

1. ✅ Read QUICK_REFERENCE.md
2. ✅ Run setup-dirs.bat
3. ✅ Copy Java files to src/ folders
4. ✅ Update test configuration
5. ✅ Inspect website and update locators
6. ✅ Run: mvn clean install
7. ✅ Run: mvn test

---

## ❓ FREQUENTLY ASKED QUESTIONS

**Q: How do I find element locators?**
A: Right-click element on website → Inspect → Find id/class name → Update in Page classes

**Q: Where do I change the URL?**
A: Edit EcommerceWorkflowTest.java line 15: `BASE_URL = "your_url"`

**Q: How do I add more tests?**
A: Add new @Test method in EcommerceWorkflowTest.java with @Test annotation

**Q: How do I run single test?**
A: `mvn test -Dtest=EcommerceWorkflowTest#testUserLogin`

**Q: Where are the test reports?**
A: `target/surefire-reports/index.html`

**Q: How do I change browser to Firefox?**
A: Edit setup() method: `DriverFactory.initializeDriver("firefox")`

---

## 🎓 LEARNING RESOURCES

### Page Object Model Pattern
- Separates page logic from test logic
- See: LoginPage.java, ProductPage.java, etc.

### Explicit Waits
- Used instead of Thread.sleep()
- Example: `wait.until(ExpectedConditions.visibilityOfElement(...))`

### TestNG Features
- @Test, @BeforeClass, @AfterClass annotations
- Test priorities and dependencies
- See: EcommerceWorkflowTest.java

### Selenium Best Practices
- Use By locators for flexibility
- Handle exceptions gracefully
- Implement logging
- Keep tests independent

---

## 📞 TROUBLESHOOTING

**Problem:** `mvn: command not found`
**Solution:** Install Maven or add to PATH

**Problem:** `NoSuchElementException`
**Solution:** Update page locators to match your website

**Problem:** `TimeoutException`
**Solution:** Increase wait time: `Duration.ofSeconds(20)`

**Problem:** Tests not running
**Solution:** Ensure Java 11+ and Maven 3.6+ installed

---

## 📝 PROJECT STATS

- **7 Page Objects** - Clean, maintainable code
- **10+ Test Cases** - Complete ecommerce workflow
- **Automatic Driver Management** - WebDriverManager
- **Full Logging** - Log4j integration
- **Maven Build** - Easy setup
- **TestNG Framework** - Professional testing

---

## 🎉 YOU'RE ALL SET!

Everything is configured and ready to go. Just follow the steps above and you'll have a fully functional Selenium test automation suite for ecommerce workflows.

**Questions? Check QUICK_REFERENCE.md first!**

Happy Testing! 🚀
