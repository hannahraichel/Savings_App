# How to Add Java to PATH (Quick Guide)

## Current Status
✅ **JAVA_HOME is already set:** `D:\Java\openjdk-25.0.1_windows-x64_bin\jdk-25.0.1`  
✅ **Gradle is in PATH:** `D:\gradle\gradle-9.2.0-bin\gradle-9.2.0\bin`  
✅ **Android SDK platform-tools is in PATH:** `C:\Users\Hannah\AppData\Local\Android\Sdk\platform-tools`  
❌ **Java bin directory is NOT in PATH** (needs to be added)

## Steps to Add Java to PATH

Based on your Environment Variables window:

### Option 1: Add to System PATH (Recommended for all users)

1. In the **Edit environment variable** window (which you already have open for System Path)
2. Click **"New"** button
3. Enter this path:
   ```
   D:\Java\openjdk-25.0.1_windows-x64_bin\jdk-25.0.1\bin
   ```
4. Click **"OK"** on all dialog boxes
5. **Restart your PowerShell/Command Prompt** for changes to take effect

### Option 2: Add to User PATH (Only for your account)

1. In the **Environment Variables** window
2. Under **"User variables for Hannah"**
3. Select **"Path"** variable
4. Click **"Edit..."**
5. Click **"New"**
6. Enter:
   ```
   D:\Java\openjdk-25.0.1_windows-x64_bin\jdk-25.0.1\bin
   ```
7. Click **"OK"** on all dialog boxes
8. **Restart your PowerShell/Command Prompt**

## Verify Java is Working

After adding to PATH and restarting PowerShell, test:

```powershell
java -version
```

You should see output like:
```
openjdk version "25.0.1" ...
```

## Quick Alternative: Set for Current Session Only

If you just want to test without changing system settings:

```powershell
$env:Path += ";D:\Java\openjdk-25.0.1_windows-x64_bin\jdk-25.0.1\bin"
java -version
```

This only works for the current PowerShell session.

## Then Build Your App

Once Java is in PATH:

```powershell
cd D:\savingsapp
.\gradlew.bat assembleDebug
```

Or use the provided script:
```powershell
.\run.bat
```

## Your Current Setup Summary

- ✅ **Java 25.0.1** installed (even newer than required JDK 17!)
- ✅ **Gradle 9.2.0** in PATH
- ✅ **Android SDK** in PATH
- ✅ **JAVA_HOME** environment variable set
- ⚠️ **Java bin needs to be added to PATH**

After adding Java to PATH, you'll be all set to build! 🚀

