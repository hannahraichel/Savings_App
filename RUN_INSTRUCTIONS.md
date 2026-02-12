# How to Run the Savings Tracker App

## Using Android Studio (Recommended)

1. **Install Android Studio**
   - Download from https://developer.android.com/studio
   - Install with default settings

2. **Open the Project**
   - Launch Android Studio
   - Click "Open" or File → Open
   - Navigate to the project folder and select it
   - Wait for Gradle sync to complete (first time may take 5-10 minutes)

3. **Set Up a Device**
   
   **Option A: Physical Android Device**
   - Enable Developer Options on your phone:
     - Go to Settings → About Phone
     - Tap "Build Number" 7 times
   - Enable USB Debugging:
     - Settings → Developer Options → USB Debugging (ON)
   - Connect phone via USB
   - Allow USB debugging when prompted on phone

   **Option B: Android Emulator**
   - Tools → Device Manager → Create Device
   - Choose a device (e.g., Pixel 5)
   - Download a system image (API 24 or higher)
   - Click Finish

4. **Run the App**
   - Click the green ▶️ Run button in toolbar
   - Or press `Shift + F10` (Windows/Linux) or `Ctrl + R` (Mac)
   - Select your device from the list
   - Click OK

## Using Command Line

### Prerequisites
- Android SDK installed (via Android Studio)
- `adb` in your PATH

### Steps

1. **Build the APK:**
   ```bash
   ./gradlew assembleDebug
   ```

2. **Install on connected device:**
   ```bash
   ./gradlew installDebug
   ```

   Or manually:
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

3. **Run on emulator:**
   ```bash
   # Start emulator first
   emulator -avd <emulator_name>
   
   # Then install
   ./gradlew installDebug
   ```

## Troubleshooting

- **Gradle sync fails**: Check internet connection, try File → Invalidate Caches → Restart
- **Device not detected**: Check USB debugging is enabled, try different USB cable/port
- **Build errors**: Make sure you have Android SDK 34 installed (Tools → SDK Manager)
- **Emulator is slow**: Enable hardware acceleration in AVD settings

## Minimum Requirements

- Android 7.0 (API 24) or higher
- No internet connection required (fully offline)


