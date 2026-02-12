# Building Without Android Studio

This guide will help you build and install the Savings Tracker app using only command-line tools, without installing Android Studio.

## Prerequisites Check

You mentioned you have:
- ✅ Android SDK installed
- ✅ Java SDK installed  
- ✅ Phone connected for USB debugging (Device ID: 2717db3293f7)

## Step 1: Verify Java Installation

Make sure Java JDK 17 or higher is installed and accessible:

```powershell
# Check if Java is in PATH
java -version

# If not found, you may need to:
# 1. Find where Java is installed
# 2. Add it to PATH or set JAVA_HOME environment variable
```

**If Java is not found:**
- Download JDK 17+ from: https://adoptium.net/
- Install it
- Add Java's `bin` directory to your PATH environment variable
- Or set `JAVA_HOME` to the JDK installation directory (e.g., `C:\Program Files\Java\jdk-17`)

## Step 2: Set Up Android SDK Path

The `local.properties` file should already point to your Android SDK. If your SDK is in a different location, edit `local.properties`:

```
sdk.dir=C:\\Path\\To\\Your\\Android\\Sdk
```

**Current setting:** `C:\Users\Hannah\AppData\Local\Android\Sdk`

## Step 3: Download Gradle Wrapper JAR (If Needed)

If the `gradle-wrapper.jar` is missing or corrupted:

1. **Option A: Download manually**
   - Visit: https://github.com/gradle/gradle/releases/tag/v8.0.0
   - Download `gradle-wrapper.jar` from the release
   - Place it in `gradle/wrapper/gradle-wrapper.jar`

2. **Option B: Use Gradle to generate wrapper** (if you have Gradle installed)
   ```powershell
   gradle wrapper --gradle-version 8.0
   ```

## Step 4: Build the APK

Navigate to the project directory and run:

```powershell
cd D:\savingsapp
.\gradlew.bat assembleDebug
```

**First build will:**
- Download Gradle 8.0 automatically (if not cached)
- Download all project dependencies
- Take 5-10 minutes depending on internet speed
- Build the APK at: `app\build\outputs\apk\debug\app-debug.apk`

## Step 5: Install on Your Phone

Since your phone is already connected and authorized:

```powershell
# Option 1: Using Gradle (recommended)
.\gradlew.bat installDebug

# Option 2: Using ADB directly
$env:Path += ";$env:USERPROFILE\AppData\Local\Android\Sdk\platform-tools"
adb install app\build\outputs\apk\debug\app-debug.apk
```

## Step 6: Launch the App

```powershell
adb shell am start -n com.savingstracker.app/.MainActivity
```

## Quick Build Script

You can also use the provided script:

```powershell
.\run.bat
```

This will build, install, and launch the app automatically.

## Troubleshooting

### "JAVA_HOME not set" or "Java not found"
- Install JDK 17+ from https://adoptium.net/
- Set JAVA_HOME environment variable to JDK installation directory
- Or add Java's `bin` directory to PATH

### "ANDROID_HOME not set" or "SDK not found"
- Edit `local.properties` file and set `sdk.dir` to your Android SDK path
- Or set ANDROID_HOME environment variable

### "Gradle wrapper not found"
- Download `gradle-wrapper.jar` manually (see Step 3)
- Or install Gradle and run: `gradle wrapper --gradle-version 8.0`

### "Device not found"
- Make sure USB debugging is enabled on your phone
- Check connection: `adb devices`
- Try a different USB cable/port
- Restart ADB server: `adb kill-server` then `adb start-server`

### Build fails with dependency errors
- Check internet connection (first build downloads dependencies)
- Clear Gradle cache: Delete `C:\Users\YourName\.gradle\caches`
- Try again: `.\gradlew.bat clean assembleDebug`

### "Out of memory" errors during build
- Increase Gradle memory in `gradle.properties`:
  ```
  org.gradle.jvmargs=-Xmx4096m -Dfile.encoding=UTF-8
  ```

## Alternative: Use Android Studio Command Line Tools Only

If you want a minimal setup without the full IDE:

1. Download Android Studio Command Line Tools:
   - https://developer.android.com/studio#command-tools
   - Extract to a folder (e.g., `C:\Android\cmdline-tools`)

2. Accept SDK licenses:
   ```powershell
   sdkmanager --licenses
   ```

3. Install required SDK components:
   ```powershell
   sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0"
   ```

4. Continue with Step 3 above

## Need Help?

If you encounter any issues:
1. Check the error message carefully
2. Verify all prerequisites are installed
3. Make sure environment variables are set correctly
4. Try cleaning and rebuilding: `.\gradlew.bat clean assembleDebug`

