# RouteXL.ai Test Task - KMP Route Editor

A Kotlin Multiplatform (KMP) mobile application for Android and iOS that allows users to manage route waypoints with an interactive map interface.

## Features

- **Interactive Map**: View and manage route waypoints on Google Maps (Android) and MapKit (iOS)
- **Origin & Stop Management**: Set origin point and add multiple stops with coordinate validation
- **Database Persistence**: Store waypoint history using Room database
- **History Management**: View, select, and delete previously saved coordinates
- **Cross-Platform**: Shared business logic with native UI on both platforms
- **Clean Architecture**: MVVM pattern with Koin dependency injection

## Tech Stack

### Core Technologies
- **Kotlin Multiplatform**: 2.2.0
- **Compose Multiplatform**: 1.9.3
- **Kotlin Coroutines**: For asynchronous operations

### Architecture & DI
- **MVVM Architecture**: Separation of concerns with ViewModels
- **Koin**: 4.0.0 - Dependency injection
- **Voyager**: 1.1.0-beta03 - Navigation

### Database
- **Room**: 2.7.2 - Local database for multiplatform
- **SQLite**: 2.6.2 - Database driver

### Maps
- **Google Maps Compose**: 6.2.1 (Android)
- **MapKit**: Native iOS integration
- **Play Services Maps**: 19.0.0 (Android)

### Build Tools
- **Gradle**: 8.14.3
- **Android Gradle Plugin**: 8.11.2
- **KSP**: 2.2.0-2.0.2 - Kotlin Symbol Processing

## Project Structure

```
RouteXLaiTestTask/
├── composeApp/           # Main application module
│   ├── src/
│   │   ├── androidMain/  # Android-specific code
│   │   ├── iosMain/      # iOS-specific code
│   │   └── commonMain/   # Shared code
│   └── di/               # Dependency injection modules
│
├── core/                 # Core UI components and base classes
│   └── src/commonMain/
│       ├── base/viewModel/
│       └── ui/components/
│
├── domain/               # Business logic and database
│   └── src/commonMain/
│       ├── database/     # Room database, DAOs, entities
│       ├── model/        # Domain models
│       ├── repository/   # Repository interfaces
│       └── usecase/      # Use cases
│
├── data/                 # Data layer implementations
│   └── src/commonMain/
│       └── repository/   # Repository implementations
│
└── feature/map/          # Map feature module
    └── src/
        ├── androidMain/  # Android MapView (Google Maps)
        ├── iosMain/      # iOS MapView (MapKit)
        └── commonMain/
            ├── di/       # Feature DI module
            ├── ui/       # UI components
            └── viewmodel/# Feature ViewModels
```

## Requirements

### Android
- Android Studio Ladybug or later
- Android SDK 36
- Minimum SDK 24 (Android 7.0)
- JDK 11

### iOS
- Xcode 15 or later
- iOS 15.0+
- macOS with Apple Silicon or Intel

### API Keys
- **Google Maps API Key** (for Android)

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd RouteXLaiTestTask
```

### 2. Configure API Keys

Create a `local.properties` file in the project root:

```properties
GOOGLE_MAPS_API_KEY=your_google_maps_api_key_here

# Optional: Signing configuration
KEYSTORE_FILE=keystore/keystore.jks
KEYSTORE_PASSWORD=your_keystore_password
KEY_ALIAS=your_key_alias
KEY_PASSWORD=your_key_password
```

**Get Google Maps API Key:**
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing one
3. Enable "Maps SDK for Android"
4. Create credentials → API Key
5. Restrict the key to Android apps with your package name

### 3. Build the Project

#### Android
```bash
./gradlew composeApp:assembleDebug
```

Or open the project in Android Studio and run the app.

#### iOS
1. Open `iosApp/iosApp.xcodeproj` in Xcode
2. Select a simulator or device
3. Click Run (⌘R)

**Note**: iOS build requires the Gradle task to complete first. Xcode runs this automatically via build phases.

## Key Features Explained

### Route Management
- **Set Origin**: Enter latitude/longitude to set starting point
- **Add Stops**: Add multiple waypoints to the route
- **Real-time Validation**: Coordinates validated (lat: -90 to 90, lon: -180 to 180)
- **Visual Feedback**: See markers on the map immediately

### History
- All stops are automatically saved to local database
- Tap history icon (⏱️) to view saved coordinates
- Click `+` to add a coordinate from history to current route
- Click 🗑️ to delete from history

### Database
- **Room Database**: Multiplatform local storage
- **Auto-increment IDs**: Each coordinate gets unique identifier
- **Flow-based Updates**: UI automatically updates when data changes

## Development

### Adding New Features
1. Create feature module in `feature/` directory
2. Define domain models in `domain/src/commonMain/`
3. Implement repository in `data/src/commonMain/`
4. Create ViewModels and UI in feature module
5. Add DI module and register in `AppModule.kt`

### Running Tests
```bash
# Android tests
./gradlew test

# iOS tests (from iosApp directory)
xcodebuild test -scheme iosApp -destination 'platform=iOS Simulator,name=iPhone 15'
```

## Common Issues & Solutions

### Issue: "Room cannot verify data integrity"
**Solution**: Uninstall and reinstall the app. This happens when database schema changes.

### Issue: iOS build fails with KLIB errors
**Solution**:
1. Ensure Kotlin version is 2.2.0
2. Clean build: `./gradlew clean`
3. Rebuild from Xcode

### Issue: Google Maps not showing on Android
**Solution**:
1. Verify `GOOGLE_MAPS_API_KEY` in `local.properties`
2. Enable "Maps SDK for Android" in Google Cloud Console
3. Add package name restriction to the API key

## License

This project was created as a test task for RouteXL.ai.

## Contact

For questions or issues, please contact the development team.

---

**Built with ❤️ using Kotlin Multiplatform**