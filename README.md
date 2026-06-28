# Android TV WebView Hub

A modern, TV-optimized Android application built with **Jetpack Compose for TV** and **Material Design 3**. This app serves as a centralized hub for accessing web-based content through a streamlined, remote-friendly interface.

## 🚀 Features

- **TV-First User Interface**: A grid-based dashboard designed specifically for 10-foot viewing distances.
- **8-Button Main Menu**: Quick access to predefined websites with high-visibility icons and labels.
- **Dynamic Focus States**: Smooth focus animations including scaling (1.1x) and border highlighting, optimized for D-pad navigation.
- **Integrated WebView Experience**:
    - **D-pad Scrolling**: Custom logic to handle vertical scrolling using the TV remote.
    - **Smart History Navigation**: Back-button support that traverses WebView history before returning to the main menu.
    - **Full-Screen Interaction**: Immersive edge-to-edge display of web content.
- **Splash Screen**: Branded entry experience using the Android Splash Screen API.
- **Adaptive Visual Identity**: Modern adaptive app icon and TV banner for a professional look on the leanback launcher.

## 🛠️ Technology Stack

- **UI Framework**: [Jetpack Compose for TV](https://developer.android.com/training/tv/playback/compose/index) (Material 3).
- **Navigation**: [Jetpack Navigation 3](https://developer.android.com/guide/navigation/navigation-3) (State-driven).
- **Adaptive Layouts**: [Compose Material 3 Adaptive](https://developer.android.com/jetpack/androidx/releases/compose-material3-adaptive).
- **Language**: Kotlin.
- **Target SDK**: 37.

## 📁 Project Structure

- `com.blogspot.vadimaz.androidtvwebviewapp.MainActivity`: The entry point that sets up Navigation and the Splash Screen.
- `com.blogspot.vadimaz.androidtvwebviewapp.navigation`: Contains Route definitions and state-driven navigation logic.
- `com.blogspot.vadimaz.androidtvwebviewapp.ui.screens.MainMenuScreen`: Implementation of the 8-button grid menu.
- `com.blogspot.vadimaz.androidtvwebviewapp.ui.screens.WebViewScreen`: High-performance WebView implementation with custom key handling.
- `com.blogspot.vadimaz.androidtvwebviewapp.ui.theme`: Vibrant Material 3 theme configuration (Deep Orange & Teal).

## 🎮 Navigation & Interaction

- **DPAD_UP / DPAD_DOWN**: Move between menu rows or scroll web content.
- **DPAD_LEFT / DPAD_RIGHT**: Move between menu columns.
- **DPAD_CENTER (Select)**: Open a WebView for the selected item.
- **BACK**: Go back in web history or return to the main menu.

## 📦 Getting Started

### Prerequisites
- Android Studio Ladybug (2024.2.1) or newer.
- Android SDK 37.

### Installation
1. Clone the repository.
2. Open the project in Android Studio.
3. Sync Gradle and build the project.
4. Run on an Android TV emulator or physical device.

## 📄 License
This project is for educational and showcase purposes.
