# Setup Java 21 for Android Development

## Java 21 Installation Found ✅
**Location:** `C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot`

## Step-by-Step Setup Instructions

### Step 1: Set JAVA_HOME Environment Variable

1. **Open Environment Variables:**
   - Press `Win + R`
   - Type: `sysdm.cpl` and press Enter
   - Click **"Advanced"** tab
   - Click **"Environment Variables"** button

2. **Set JAVA_HOME (User Variables):**
   - In the **"User variables for Hannah"** section
   - Find **`JAVA_HOME`** (if it exists) and click **"Edit..."**
   - OR click **"New..."** if it doesn't exist
   - **Variable name:** `JAVA_HOME`
   - **Variable value:** `C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot`
   - Click **"OK"**

3. **Add Java to PATH (System Variables):**
   - In the **"System variables"** section (bottom half)
   - Find **`Path`** variable and click **"Edit..."**
   - Click **"New"** button
   - Add this path: `C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin`
   - Click **"Move Up"** to move it near the top (optional but recommended)
   - Click **"OK"** on all dialog boxes

### Step 2: Verify Setup

**IMPORTANT:** Close and reopen PowerShell/Command Prompt for changes to take effect!

Then test:

```powershell
# Check Java version
java -version

# Should show: openjdk version "21.0.9.10" ...

# Check JAVA_HOME
echo $env:JAVA_HOME

# Should show: C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot
```

### Step 3: Update Project Configuration for Java 21

Since you're using Java 21, we can use more stable, well-tested versions:

- **Gradle:** 8.10 (stable, supports Java 21)
- **Android Gradle Plugin:** 8.7.3 (stable)
- **Kotlin:** 2.0.21 (stable)

### Step 4: Clean and Build

```powershell
# Navigate to project
cd D:\savingsapp

# Clean previous builds
.\gradlew.bat clean

# Build the app
.\gradlew.bat assembleDebug
```

## Quick PowerShell Commands (Alternative - Session Only)

If you want to test without changing system settings:

```powershell
# Set for current PowerShell session only
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot"
$env:Path = "C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin;$env:Path"

# Verify
java -version
```

## Summary of Environment Variables

### User Variables (JAVA_HOME):
```
JAVA_HOME = C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot
```

### System Variables (Path) - Add to existing:
```
C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin
```

## Next Steps

After setting up Java 21:
1. ✅ Restart PowerShell/Command Prompt
2. ✅ Verify `java -version` shows Java 21
3. ✅ Build your app: `.\gradlew.bat clean assembleDebug`
4. ✅ Install on phone: `.\gradlew.bat installDebug`

## Troubleshooting

**"Java not found" after setting PATH:**
- Make sure you closed and reopened PowerShell
- Verify the path is correct (check for typos)
- Try the session-only commands above to test

**"JAVA_HOME not recognized":**
- Make sure JAVA_HOME points to the JDK folder (not the bin folder)
- Restart PowerShell after changing environment variables

**Build still fails:**
- Clean build: `.\gradlew.bat clean`
- Delete `.gradle` folder: `Remove-Item -Recurse -Force .gradle`
- Try building again
