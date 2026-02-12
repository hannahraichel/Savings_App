# Savings Tracker

An offline, single-user Android application for personal savings tracking built with Kotlin and Room (SQLite).

## Features

- **Main Savings Balance**: Track your primary savings account
- **Category Support**: Create custom categories for different savings goals
- **Transaction Management**: Add or withdraw money with full transaction history
- **Balance Calculation**: Automatic balance calculation from transaction history
- **Edit & Delete**: Modify or remove transactions with automatic balance recalculation
- **Offline First**: Fully functional without internet connection

## Architecture

- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room (SQLite)
- **UI**: Material Design Components

## Building the Project

1. Open the project in Android Studio
2. Sync Gradle files
3. Build and run on an Android device or emulator (API 24+)

## Usage

1. **Home Screen**: View your total savings balance and main savings balance
2. **Add Money**: Tap "Add Money" to record a deposit
3. **Withdraw Money**: Tap "Withdraw Money" to record a withdrawal (with balance warning if exceeded)
4. **Transaction History**: View all transactions in reverse chronological order
5. **Categories**: Create and manage custom savings categories

## Requirements

- Android API 24 (Android 7.0) or higher
- No internet connection required
- No authentication needed


