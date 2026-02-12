# Alternative Ways to Run the Android App

## Option 1: Command Line with Gradle (No IDE Required)

### Prerequisites
- Java JDK 17 or higher installed
- Android SDK installed (you can install just the SDK without Android Studio)
- `ANDROID_HOME` environment variable set
- `adb` in your PATH

### Quick Commands

**Build the app:**
```bash
# Linux/Mac
./gradlew assembleDebug

# Windows
gradlew.bat assembleDebug
```

**Install on connected device:**
```bash
# Linux/Mac
./gradlew installDebug

# Windows
gradlew.bat installDebug
```

**Build and install in one command:**
```bash
# Linux/Mac
./gradlew installDebug

# Windows
gradlew.bat installDebug
```

**Launch the app after installation:**
```bash
adb shell am start -n com.savingstracker.app/.MainActivity
```

**Or use the provided scripts:**
```bash
# Linux/Mac
chmod +x run.sh
./run.sh

# Windows
run.bat
```

### Setting Up Android SDK Without Android Studio

1. Download Command Line Tools:
   - https://developer.android.com/studio#command-tools
   - Extract to a folder (e.g., `~/android-sdk`)

2. Set environment variables:
   ```bash
   # Linux/Mac - Add to ~/.bashrc or ~/.zshrc
   export ANDROID_HOME=~/android-sdk
   export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools
   
   # Windows - Add to System Environment Variables
   ANDROID_HOME=C:\Users\YourName\android-sdk
   PATH=%PATH%;%ANDROID_HOME%\tools;%ANDROID_HOME%\platform-tools
   ```

3. Install SDK components:
   ```bash
   sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0"
   ```

## Option 2: Build APK and Install Manually

### Build APK
```bash
./gradlew assembleDebug
```

The APK will be at: `app/build/outputs/apk/debug/app-debug.apk`

### Install APK Manually

**Using ADB:**
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

**On Device:**
1. Transfer APK to your phone
2. Enable "Install from Unknown Sources" in Settings
3. Open the APK file and install

## Option 3: Using IntelliJ IDEA (Community Edition)

1. Install IntelliJ IDEA (free Community Edition)
2. Install Android plugin:
   - File → Settings → Plugins
   - Search "Android" and install
3. Open the project
4. Configure Android SDK in Project Structure
5. Run like Android Studio

## Option 4: Using VS Code with Extensions

1. Install VS Code
2. Install extensions:
   - "Android iOS Emulator" by DiemasMichiels
   - "Kotlin Language" by fwcd
3. Install Android SDK separately
4. Use terminal in VS Code to run Gradle commands

## Option 5: Online Android Emulators (Limited)

**Scrcpy (Screen Mirroring):**
- Run emulator on another machine
- Mirror to your screen via scrcpy
- Not for building, just for viewing

**Genymotion Cloud:**
- Online Android emulator
- Still need to build APK locally
- Upload and test

## Option 6: Docker (Advanced)

Create a Docker container with Android SDK:
```dockerfile
FROM openjdk:17-jdk-slim

# Install Android SDK
RUN apt-get update && apt-get install -y wget unzip
# ... setup Android SDK in container

WORKDIR /app
COPY . .
RUN ./gradlew assembleDebug
```

## Quick Reference Commands

```bash
# Check connected devices
adb devices

# View logs
adb logcat

# Uninstall app
adb uninstall com.savingstracker.app

# Clear app data
adb shell pm clear com.savingstracker.app

# List installed packages
adb shell pm list packages | grep savingstracker
```

## Troubleshooting Command Line

**"gradlew: command not found" (Linux/Mac):**
```bash
chmod +x gradlew
```

**"ANDROID_HOME not set":**
- Set the environment variable (see above)
- Or create `local.properties` in project root:
  ```
  sdk.dir=/path/to/android/sdk
  ```

**"No connected devices":**
```bash
# Check devices
adb devices

# Start emulator
emulator -avd <avd_name>

# Or list available AVDs
emulator -list-avds
```

## Recommended: Minimal Setup

If you want to avoid Android Studio entirely:

1. **Install Android SDK Command Line Tools only**
2. **Set up environment variables**
3. **Use Gradle wrapper** (already included in project)
4. **Run via command line scripts**

This gives you a lightweight development environment without the full IDE.


