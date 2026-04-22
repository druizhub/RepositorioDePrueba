# Quick Maven Installation - Windows PowerShell

## FASTEST WAY (5 minutes)

### Step 1: Download Maven
```
1. Visit: https://maven.apache.org/download.cgi
2. Click: apache-maven-3.9.6-bin.zip (Binary archive)
3. Extract to: C:\Program Files\Maven\
```

### Step 2: Add to PATH (GUI - Easiest)
```
1. Press: Win + R
2. Type: sysdm.cpl
3. Click: Advanced tab
4. Click: Environment Variables
5. Under System variables, click New:
   - Name: MAVEN_HOME
   - Value: C:\Program Files\Maven\apache-maven-3.9.6
6. In Path, click Edit, click New, add:
   - %MAVEN_HOME%\bin
7. Click OK
8. Close PowerShell completely
```

### Step 3: Verify
```powershell
mvn --version
```

If it shows Maven version → ✅ SUCCESS!

---

## USING CHOCOLATEY (3 minutes)

If you have Chocolatey installed:

```powershell
choco install maven -y
```

Then restart PowerShell and run:
```powershell
mvn --version
```

---

## USING SCOOP (3 minutes)

If you have Scoop installed:

```powershell
scoop install maven
```

Then restart PowerShell and run:
```powershell
mvn --version
```

---

## AFTER INSTALLATION

Once `mvn --version` works:

```powershell
cd d:\Demo
mvn clean install
mvn test
```

---

**Pick ONE method above and follow it!** 🚀

For detailed help, see: MAVEN_INSTALL_GUIDE.md
