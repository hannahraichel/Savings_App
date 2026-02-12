#!/bin/bash

# Script to build and run the Android app from command line

echo "Building the app..."
./gradlew assembleDebug

if [ $? -eq 0 ]; then
    echo "Build successful!"
    echo "Installing on connected device..."
    ./gradlew installDebug
    
    if [ $? -eq 0 ]; then
        echo "App installed successfully!"
        echo "Launching app..."
        adb shell am start -n com.savingstracker.app/.MainActivity
    else
        echo "Installation failed. Make sure a device is connected."
        echo "Check with: adb devices"
    fi
else
    echo "Build failed. Check the error messages above."
fi


