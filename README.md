# NammaVastra

A modern, cross-platform textile marketplace application built with Kotlin Multiplatform and Jetpack Compose. NammaVastra connects weavers and artisans directly with customers, showcasing traditional craftsmanship with modern technology.

## 🏗️ Architecture

- **Kotlin Multiplatform**: Shared business logic across Android and Desktop platforms
- **Jetpack Compose**: Modern, declarative UI framework
- **Material Design 3**: Beautiful and consistent user interface
- **Coil**: Efficient image loading library

## 📱 Platform Support

- ✅ Android (API 24+)
- ✅ Desktop (Windows, macOS, Linux)

## 🚀 Getting Started

### Prerequisites

- **Android Studio** Hedgehog | 2023.1.1 or later
- **JDK 17** or later
- **Android SDK** with API 34
- For desktop: Java runtime environment

### Android Setup

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd NammaVastraApp
   ```

2. Open Android Studio and click "Open Project"
3. Select the `NammaVastraApp` folder
4. Wait for Gradle synchronization to complete
5. Connect an Android device with USB debugging enabled or start an emulator
6. Click the Run button ▶ to build and install the app

### Desktop Setup

1. Navigate to the project root directory
2. Run the desktop application:
   ```bash
   ./gradlew :app:runDesktop
   ```

## 🛠️ Build Configuration

- **Kotlin Version**: 1.9.22
- **Compose Version**: 1.6.1
- **Compile SDK**: 34
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **JVM Target**: 17

## 📦 Dependencies

### Core
- `compose.runtime`: Core Compose runtime
- `compose.foundation`: Foundation components
- `compose.material3`: Material Design 3 components
- `compose.ui`: UI components and utilities

### Image Loading
- `coil-compose`: Image loading for Compose
- `coil-network-okhttp`: Network engine for Coil

### Platform Specific
- **Android**: `activity-compose`, `core-ktx`
- **Desktop**: `compose.desktop.currentOs`

## ✨ Features

- **Trend Board**: Discover latest textile trends and designs
- **Loom Gallery**: Browse curated collection of traditional and modern textiles
- **WhatsApp Inquiry**: Direct communication with weavers via WhatsApp integration
- **Material Cost Calculator**: Calculate costs for custom textile orders
- **Weaver Stories**: Learn about the artisans behind the crafts

## 🌐 Network Requirements

This application requires an active internet connection as:
- Product images are loaded from remote servers
- Real-time pricing and availability data
- WhatsApp integration for customer inquiries

## 📁 Project Structure

```
app/
├── src/
│   ├── commonMain/          # Shared code across platforms
│   ├── androidMain/         # Android-specific code
│   ├── jvmMain/            # Desktop-specific code
│   └── main/               # Android resources and manifest
├── build.gradle.kts        # App-level build configuration
└── ...
├── build.gradle.kts        # Project-level build configuration
└── README.md
```

## 🔧 Development

### Code Style

- Follow Kotlin coding conventions
- Use Compose best practices
- Implement responsive design for different screen sizes

### Testing

Run tests using:
```bash
./gradlew test
```

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📞 Support

For support and inquiries, please reach out through our WhatsApp integration or contact the development team.