@echo off
REM Script to build and run the Android app from command line (Windows)

echo Building the app...
call gradlew.bat assembleDebug

if %errorlevel% equ 0 (
    echo Build successful!
    echo Installing on connected device...
    call gradlew.bat installDebug
    
    if %errorlevel% equ 0 (
        echo App installed successfully!
        echo Launching app...
        adb shell am start -n com.savingstracker.app/.MainActivity
    ) else (
        echo Installation failed. Make sure a device is connected.
        echo Check with: adb devices
    )
) else (
    echo Build failed. Check the error messages above.
)


