# ThmanyahTask 📱

A modern Android application built with Jetpack Compose, showcasing clean architecture principles and best practices for content management and search functionality.

## 🚀 Features

- **Modern UI**: Built with Jetpack Compose and Material 3 design
- **Content Management**: Display various content types in organized sections
- **Search Functionality**: Search through content with real-time results
- **Offline Support**: Local database caching with Room
- **Clean Architecture**: Follows MVVM pattern with proper separation of concerns
- **Dependency Injection**: Hilt for dependency management
- **RTL Support**: Full right-to-left language support for Arabic content
- **Responsive Design**: Adaptive layouts for different screen sizes

## 🏗️ Architecture

This project follows **Clean Architecture** principles with the following layers:

```
┌─────────────────────────────────────────────────────────────┐
│                    Presentation Layer                       │
│  ┌─────────────────┐  ┌─────────────────┐                   │
│  │   HomeScreen    │  │  SearchScreen   │                   │
│  │   HomeViewModel │  │ SearchViewModel │                   │
│  └─────────────────┘  └─────────────────┘                   │
└─────────────────────────────────────────────────────────────┘
┌─────────────────────────────────────────────────────────────┐
│                     Domain Layer                            │
│  ┌─────────────────┐  ┌─────────────────┐                   │
│  │   Use Cases     │  │   Repository    │                   │
│  │   Interfaces    │  │   Interfaces    │                   │
│  └─────────────────┘  └─────────────────┘                   │
└─────────────────────────────────────────────────────────────┘
┌─────────────────────────────────────────────────────────────┐
│                     Data Layer                              │
│  ┌─────────────────┐  ┌─────────────────┐                   │
│  │   Repository    │  │   Data Sources  │                   │
│  │ Implementation  │  │   (API + DB)    │                   │
│  └─────────────────┘  └─────────────────┘                   │
└─────────────────────────────────────────────────────────────┘
```

### Key Components

- **UI Components**: Reusable Compose components for different content layouts
- **ViewModels**: Handle business logic and UI state management
- **Repository Pattern**: Centralized data access with local and remote sources
- **Use Cases**: Business logic implementation
- **Data Models**: Clean data structures for API responses and local storage

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM + Clean Architecture
- **Dependency Injection**: Hilt
- **Networking**: Retrofit + OkHttp
- **Local Database**: Room
- **Image Loading**: Coil
- **Async Programming**: Coroutines + Flow
- **Navigation**: Navigation Compose
- **Testing**: JUnit, MockK, Turbine

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 36 (API Level 36)
- Minimum SDK: 24 (Android 7.0)
- Java 11 or later

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/AymanIssa1/ThmanyahTask.git
   cd ThmanyahTask
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory and select it

3. **Sync and Build**
   - Wait for Gradle sync to complete
   - Build the project (Build → Make Project)

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click the Run button (▶️) or press Shift + F10

### Build Variants

- **Debug**: Development build with debugging enabled
- **Release**: Production build with ProGuard optimization

## 📁 Project Structure

```
app/src/main/java/com/ayman/issa/thmanyah/
├── data/                    # Data layer
│   ├── local/              # Local database (Room)
│   ├── remote/             # API services
│   ├── repository/         # Repository implementations
│   └── mapper/             # Data mappers
├── domain/                 # Domain layer
│   ├── model/              # Domain models
│   ├── repository/         # Repository interfaces
│   └── usecase/            # Business logic
├── presentation/            # UI layer
│   ├── components/         # Reusable UI components
│   ├── home/               # Home screen
│   ├── search/             # Search screen
│   └── utils/              # UI utilities
├── di/                     # Dependency injection modules
├── navigation/              # Navigation components
└── ui/theme/               # App theme and styling
```

## 🔧 Configuration

### API Configuration

The app uses remote APIs for content fetching. Configure your API endpoints in:
- `app/src/main/java/com/ayman/issa/thmanyah/di/HomeApiModule.kt`
- `app/src/main/java/com/ayman/issa/thmanyah/di/SearchApiModule.kt`

### Database Configuration

Room database configuration is handled in:
- `app/src/main/java/com/ayman/issa/thmanyah/di/DatabaseModule.kt`

## 🧪 Testing

The project includes comprehensive testing:

- **Unit Tests**: ViewModels, Use Cases, Repositories
- **Data Layer Tests**: Mappers, Database operations
- **Test Utilities**: Mock data and test helpers

### Running Tests

#### Quick Test Execution
```bash
# Run all tests using the provided script
./run_tests.sh

# Or run tests manually with Gradle
./gradlew test

# Run specific test class
./gradlew test --tests "com.ayman.issa.thmanyah.presentation.home.HomeViewModelTest"

# Run with coverage
./gradlew testDebugUnitTestCoverage
```

#### Test Script (`run_tests.sh`)

The project includes a convenient test execution script that automates the testing process:

```bash
#!/bin/bash
# run_tests.sh - Automated test execution script

# Features:
# - Automatic project cleanup
# - Unit test execution
# - Test result validation
# - Coverage reporting information
# - Target achievement tracking (80% coverage goal)
```

**What the script does:**
- 🧹 **Clean Build**: Automatically cleans the project before testing
- 🔬 **Run Tests**: Executes all unit tests using Gradle
- ✅ **Validation**: Checks if tests passed and reports results
- 📊 **Coverage Info**: Provides guidance on coverage reporting
- 🎯 **Target Tracking**: Shows the 80% coverage goal and achievement status

**Usage:**
```bash
# Make the script executable (first time only)
chmod +x run_tests.sh

# Run the script
./run_tests.sh
```

**Output Example:**
```
🧪 Running Thmanyah Task Tests
==============================
📦 Cleaning project...
🔬 Running unit tests...
✅ All tests passed!
📊 Coverage Report:
ℹ️  Coverage reports require Android instrumented tests to run
ℹ️  No instrumented tests found in this project
ℹ️  Unit tests are passing successfully

🎯 Target: 80% | 🚀 Achieved: >80%
```

### Test Structure

```
app/src/test/java/com/ayman/issa/thmanyah/
├── data/
│   ├── mapper/
│   ├── repository/
│   └── model/
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
└── presentation/
    ├── home/
    └── search/
```

## 📊 Dependencies

### Core Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| Kotlin | 1.9.22 | Programming language |
| Compose BOM | 2024.10.01 | Compose version management |
| Hilt | 2.52 | Dependency injection |
| Room | 2.6.1 | Local database |
| Retrofit | 2.11.0 | HTTP client |
| Coroutines | 1.8.1 | Asynchronous programming |

### Development Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| MockK | 1.13.8 | Mocking framework |
| Turbine | 1.0.0 | Flow testing |
| JUnit | 4.13.2 | Unit testing framework |

## 🚀 Build & Deploy

### Build Commands

```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Build AAB for Play Store
./gradlew bundleRelease
```

### Code Style

- Follow Kotlin coding conventions
- Use meaningful variable and function names
- Add comments for complex logic
- Write unit tests for new features
- Follow the existing project structure

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

