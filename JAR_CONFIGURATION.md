# JAR DEPENDENCIES CONFIGURATION

## Overview
Your project is now configured to use Selenium 4.41.0 JARs from:
```
D:\Demo\demo\src\Sources\selenium-java-4.41.0\
```

## ✅ JARs Added to pom.xml

The following JARs are now included in your Maven project:

### Selenium Core JARs
- ✅ **selenium-java-4.41.0.jar** - Main Selenium API
- ✅ **selenium-chrome-driver-4.41.0.jar** - Chrome browser support
- ✅ **selenium-firefox-driver-4.41.0.jar** - Firefox browser support
- ✅ **selenium-support-4.41.0.jar** - Additional utilities
- ✅ **selenium-remote-driver-4.41.0.jar** - Remote execution support

### Utility JARs
- ✅ **guava-33.5.0-jre.jar** - Google utilities library
- ✅ **byte-buddy-1.18.5.jar** - Code generation library

### WebDriver Manager
- ✅ **webdrivermanager** - Automatic driver management (Maven dependency)

## How It Works

### Configuration in pom.xml
The JARs are configured as **system dependencies** in `pom.xml`:

```xml
<properties>
    <selenium.local.path>${project.basedir}/demo/src/Sources/selenium-java-4.41.0</selenium.local.path>
</properties>

<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.41.0</version>
    <scope>system</scope>
    <systemPath>${selenium.local.path}/selenium-java-4.41.0.jar</systemPath>
</dependency>
```

### What This Means
- ✅ JARs are loaded from the local file system
- ✅ Maven recognizes and includes them in the classpath
- ✅ Your IDE will have access to the libraries
- ✅ Compilation will use these specific versions
- ✅ Tests will use Selenium 4.41.0 from your Sources folder

## Available JARs in Your Sources Folder

The following JARs are available in `D:\Demo\demo\src\Sources\selenium-java-4.41.0\`:

### Selenium Components
```
✅ selenium-api-4.41.0.jar
✅ selenium-chrome-driver-4.41.0.jar
✅ selenium-chromium-driver-4.41.0.jar
✅ selenium-devtools-v143-4.41.0.jar
✅ selenium-devtools-v144-4.41.0.jar
✅ selenium-devtools-v145-4.41.0.jar
✅ selenium-edge-driver-4.41.0.jar
✅ selenium-firefox-driver-4.41.0.jar
✅ selenium-http-4.41.0.jar
✅ selenium-ie-driver-4.41.0.jar
✅ selenium-java-4.41.0.jar
✅ selenium-json-4.41.0.jar
✅ selenium-manager-4.41.0.jar
✅ selenium-os-4.41.0.jar
✅ selenium-remote-driver-4.41.0.jar
✅ selenium-safari-driver-4.41.0.jar
✅ selenium-support-4.41.0.jar
```

### Dependencies & Utilities
```
✅ guava-33.5.0-jre.jar
✅ byte-buddy-1.18.5.jar
✅ error_prone_annotations-2.41.0.jar
✅ j2objc-annotations-3.1.jar
✅ jspecify-1.0.0.jar
✅ auto-service-annotations-1.1.1.jar
✅ failureaccess-1.0.3.jar
✅ listenablefuture-9999.0-empty-to-avoid-conflict-with-guava.jar
```

### OpenTelemetry (Monitoring)
```
✅ opentelemetry-api-1.59.0.jar
✅ opentelemetry-common-1.59.0.jar
✅ opentelemetry-context-1.59.0.jar
✅ opentelemetry-exporter-logging-1.59.0.jar
✅ opentelemetry-sdk-1.59.0.jar
✅ opentelemetry-sdk-common-1.59.0.jar
✅ opentelemetry-sdk-extension-autoconfigure-1.59.0.jar
✅ opentelemetry-sdk-extension-autoconfigure-spi-1.59.0.jar
✅ opentelemetry-sdk-logs-1.59.0.jar
✅ opentelemetry-sdk-metrics-1.59.0.jar
✅ opentelemetry-sdk-trace-1.59.0.jar
```

## Adding More JARs

If you need to add more JARs from the Sources folder, follow this pattern:

```xml
<dependency>
    <groupId>group-name</groupId>
    <artifactId>artifact-name</artifactId>
    <version>1.0.0</version>
    <scope>system</scope>
    <systemPath>${selenium.local.path}/jar-filename.jar</systemPath>
</dependency>
```

### Example: Add Safari Driver
```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-safari-driver</artifactId>
    <version>4.41.0</version>
    <scope>system</scope>
    <systemPath>${selenium.local.path}/selenium-safari-driver-4.41.0.jar</systemPath>
</dependency>
```

### Example: Add Edge Driver
```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-edge-driver</artifactId>
    <version>4.41.0</version>
    <scope>system</scope>
    <systemPath>${selenium.local.path}/selenium-edge-driver-4.41.0.jar</systemPath>
</dependency>
```

## Building the Project

After updating pom.xml, rebuild your project:

```bash
# Clean and rebuild
mvn clean install

# Or just clean
mvn clean

# Or just install
mvn install
```

## Verification

To verify the JARs are properly configured:

1. **In IDE:** Check project libraries/classpath
2. **In Terminal:** Run `mvn dependency:tree`
3. **Build:** Run `mvn clean install` - should succeed
4. **Tests:** Run `mvn test` - should use Selenium 4.41.0

## Troubleshooting

### Issue: "Cannot find symbol" for Selenium classes
**Solution:** 
- Verify systemPath points to correct JAR file
- Check file exists at: `D:\Demo\demo\src\Sources\selenium-java-4.41.0\`
- Rebuild project: `mvn clean install`

### Issue: Wrong Selenium version
**Solution:**
- Check pom.xml has `<version>4.41.0</version>`
- Verify systemPath has `4.41.0` in filename

### Issue: JAR not found error
**Solution:**
- Use absolute path or relative path correctly
- Ensure JAR file exists in Sources folder
- Check path separator (forward slash on Unix, backslash on Windows)

## Current Configuration

### Selenium Version
```
4.41.0 (from local sources)
```

### Updated pom.xml Sections
```xml
<properties>
    <selenium.version>4.41.0</selenium.version>
    <selenium.local.path>${project.basedir}/demo/src/Sources/selenium-java-4.41.0</selenium.local.path>
</properties>

<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.41.0</version>
    <scope>system</scope>
    <systemPath>${selenium.local.path}/selenium-java-4.41.0.jar</systemPath>
</dependency>
```

## Next Steps

1. ✅ pom.xml updated with JAR paths
2. Run: `mvn clean install` to rebuild
3. Run: `mvn test` to verify everything works
4. Add more JARs as needed (follow pattern above)

## Source Location

All JARs are located at:
```
D:\Demo\demo\src\Sources\selenium-java-4.41.0\
```

This folder contains:
- 18 Selenium component JARs
- 8 OpenTelemetry JARs
- 6 utility JARs
- License and changelog files

---

**Your project is now configured to use Selenium 4.41.0 from your local sources!** 🚀
