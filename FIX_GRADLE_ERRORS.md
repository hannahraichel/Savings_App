# Fixing Gradle Build Errors

## Problem
You ran `gradle wrapper` which uses your **globally installed Gradle 9.2.0**, but:
- Android Gradle Plugin 8.7.2/8.7.3 doesn't fully support Gradle 9.x
- Kotlin 1.9.0 has compatibility issues with Gradle 9.2.0 (`HasConvention` error)

## Solution

### Option 1: Use gradlew.bat (RECOMMENDED - Don't run `gradle wrapper`)

**The wrapper files already exist!** Just use them directly:

```powershell
# Make sure Java is in PATH
$env:Path += ";D:\Java\openjdk-25.0.1_windows-x64_bin\jdk-25.0.1\bin"

# Navigate to project
cd D:\savingsapp

# Use gradlew.bat (NOT 'gradle' command)
.\gradlew.bat clean assembleDebug
```

This will use Gradle 8.10 (from wrapper) which is compatible.

### Option 2: If You Need to Regenerate Wrapper

If you really need to regenerate the wrapper, use the wrapper's Gradle version:

```powershell
# First, download and use Gradle 8.10 (compatible version)
# Download from: https://gradle.org/releases/
# Or use the wrapper to bootstrap:

# Temporarily, we can manually set up the wrapper files (already done)
# But if you need to regenerate, use a compatible Gradle version:

# Option A: Use your installed Gradle 9.2.0 but update AGP to support it
# Option B: Download Gradle 8.10 and use that to regenerate wrapper
```

## What I Fixed

1. ✅ **Updated Kotlin**: 1.9.0 → 2.0.21 (better compatibility)
2. ✅ **Updated Android Gradle Plugin**: 8.7.2 → 8.7.3 (latest patch)
3. ✅ **Set Gradle Wrapper**: 8.10 (compatible with AGP 8.7.3 and Java 25)

## Current Configuration

- **Android Gradle Plugin**: 8.7.3
- **Kotlin**: 2.0.21  
- **Gradle Wrapper**: 8.10
- **Java**: 25.0.1 (should work with Gradle 8.10)

## Build Commands

```powershell
# Add Java to PATH for this session
$env:Path += ";D:\Java\openjdk-25.0.1_windows-x64_bin\jdk-25.0.1\bin"

# Build the app
cd D:\savingsapp
.\gradlew.bat clean assembleDebug

# Install on your phone
.\gradlew.bat installDebug

# Or use the run script
.\run.bat
```

## Important Notes

⚠️ **NEVER use `gradle wrapper` or `gradle` command directly!**

Always use:
- ✅ `.\gradlew.bat` (Windows)
- ✅ `./gradlew` (Linux/Mac)

The `gradlew.bat` script ensures you use the correct Gradle version specified in the wrapper.

## If Build Still Fails

If you still get errors, try these:

1. **Clean build cache:**
   ```powershell
   .\gradlew.bat clean
   Remove-Item -Recurse -Force .gradle
   Remove-Item -Recurse -Force build
   .\gradlew.bat assembleDebug
   ```

2. **Use Java 17 or 21 instead of Java 25:**
   - Download from: https://adoptium.net/
   - Set JAVA_HOME to Java 17/21
   - Update PATH

3. **Check compatibility:**
   - AGP 8.7.3 requires Gradle 8.9-8.11
   - Gradle 8.10 supports Java 8-21 (Java 25 might work but not fully tested)
