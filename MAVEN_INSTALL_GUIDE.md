# 📦 MAVEN INSTALLATION GUIDE FOR WINDOWS

## Step 1: Check Java Installation First

Before installing Maven, verify Java 11+ is installed:

```powershell
java --version
```

**Expected output:**
```
java version "11.0.x" or higher
```

If Java is not installed, download from: https://www.oracle.com/java/technologies/downloads/

---

## Step 2: Download Maven

### Option A: Direct Download (Recommended)
1. Go to: https://maven.apache.org/download.cgi
2. Download: **apache-maven-3.9.6-bin.zip** (Binary archive)
3. Extract to a location like: `C:\Program Files\Maven` or `C:\maven`

### Option B: Using Chocolatey (If installed)
```powershell
choco install maven
```

### Option C: Using Scoop (If installed)
```powershell
scoop install maven
```

---

## Step 3: Manual Setup (Recommended)

### A) Extract Maven Archive

1. Download: `apache-maven-3.9.6-bin.zip` from https://maven.apache.org/download.cgi
2. Extract to: `C:\Program Files\Maven`
   - Or: `C:\maven`
   - Or any folder you prefer

**Result:** You'll have a folder like:
```
C:\Program Files\Maven\apache-maven-3.9.6\
├── bin\
├── conf\
├── lib\
└── ...
```

---

## Step 4: Add Maven to System PATH

### Method 1: Using GUI (Easiest)

1. **Open Environment Variables:**
   - Press `Win + R`
   - Type: `sysdm.cpl`
   - Click OK

2. **Navigate to Environment Variables:**
   - Click "Advanced" tab
   - Click "Environment Variables" button

3. **Add Maven to PATH:**
   - Under "System variables" section
   - Click "New"
   - Variable name: `MAVEN_HOME`
   - Variable value: `C:\Program Files\Maven\apache-maven-3.9.6`
   - Click OK

4. **Edit PATH Variable:**
   - In "System variables" find: `Path`
   - Click "Edit"
   - Click "New"
   - Add: `%MAVEN_HOME%\bin`
   - Click OK repeatedly to close all windows

5. **Restart PowerShell/Command Prompt**

### Method 2: Using PowerShell (Advanced)

**Run PowerShell as Administrator**, then:

```powershell
# Set MAVEN_HOME
[Environment]::SetEnvironmentVariable("MAVEN_HOME", "C:\Program Files\Maven\apache-maven-3.9.6", "Machine")

# Add to PATH
$currentPath = [Environment]::GetEnvironmentVariable("Path", "Machine")
$newPath = $currentPath + ";C:\Program Files\Maven\apache-maven-3.9.6\bin"
[Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")

# Restart PowerShell to apply changes
```

---

## Step 5: Verify Installation

**Close and reopen PowerShell**, then run:

```powershell
mvn --version
```

**Expected output:**
```
Apache Maven 3.9.6 (main branch)
Maven home: C:\Program Files\Maven\apache-maven-3.9.6
Java version: 11.0.x
Java home: C:\Program Files\Java\jdk-11...
```

---

## Step 6: Now You Can Use Maven!

Navigate to your project and run:

```powershell
cd d:\Demo
mvn clean install
mvn test
```

---

## Common Issues & Fixes

### Issue: "mvn: command not found" after adding to PATH
**Solution:** 
- Restart PowerShell completely (close and reopen)
- Or restart your computer

### Issue: "JAVA_HOME not set"
**Solution:**
```powershell
# Find Java installation
where java

# Output example: C:\Program Files\Java\jdk-11.0.x\bin\java.exe
# Set JAVA_HOME to: C:\Program Files\Java\jdk-11.0.x

[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-11.0.x", "Machine")
```

### Issue: "Permission denied" when setting environment variables
**Solution:**
- Run PowerShell as Administrator
- Go to Settings → System → About → Advanced system settings
- Use GUI to edit environment variables

---

## Download Links

| Resource | URL |
|----------|-----|
| Maven | https://maven.apache.org/download.cgi |
| Java | https://www.oracle.com/java/technologies/downloads/ |
| Maven Documentation | https://maven.apache.org/guides/ |

---

## Quick Setup Script

If you're comfortable with PowerShell, save this as `install-maven.ps1`:

```powershell
# Run as Administrator!

# 1. Download Maven (requires $version to be set)
$version = "3.9.6"
$mavenZip = "C:\Temp\maven-$version.zip"
$mavenPath = "C:\Program Files\Maven"

# Create directory
New-Item -ItemType Directory -Force -Path $mavenPath

# 2. Set environment variables
[Environment]::SetEnvironmentVariable("MAVEN_HOME", "$mavenPath\apache-maven-$version", "Machine")

# 3. Add to PATH
$currentPath = [Environment]::GetEnvironmentVariable("Path", "Machine")
$newPath = $currentPath + ";$mavenPath\apache-maven-$version\bin"
[Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")

Write-Host "Maven installed! Please restart PowerShell to apply changes."
Write-Host "Then run: mvn --version"
```

---

## Next Steps

1. ✅ Download Maven from: https://maven.apache.org/download.cgi
2. ✅ Extract to: `C:\Program Files\Maven\`
3. ✅ Add `MAVEN_HOME` environment variable
4. ✅ Add `%MAVEN_HOME%\bin` to PATH
5. ✅ Restart PowerShell
6. ✅ Verify with: `mvn --version`
7. ✅ Run your project: `mvn clean install`

---

## Recommended Folder Structure

```
C:\
├── Program Files\
│   └── Maven\
│       └── apache-maven-3.9.6\
│           ├── bin\
│           ├── conf\
│           ├── lib\
│           └── ...
│
└── Java\
    └── jdk-11.0.x\
```

---

## After Installation

Once Maven is installed and PATH is configured:

```powershell
# Navigate to project
cd d:\Demo

# Clean and build
mvn clean install

# Run tests
mvn test

# Build with specific Java version
mvn clean install -DskipTests
```

---

**Follow these steps and you'll have Maven working! 🚀**

Need help with a specific step? Let me know!
