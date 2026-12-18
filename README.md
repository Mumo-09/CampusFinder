# CampusFinder 🗺️

**CampusFinder** is a native Android application built with Java that displays campus locations and provides mapping features using **OpenStreetMap (osmdroid)** and **Google Play Services Location**.

## 📌 Features

- 🗺️ **OpenStreetMap Integration**: Interactive map rendering using `osmdroid` (MAPNIK tile source) with multi-touch zoom and pan controls.
- 📍 **Campus Markers**: Custom marker overlays displaying campus points and location info.
- 📡 **Location Services Ready**: Integrated with Google Play Services Location (`FusedLocationProviderClient`) for acquiring device coordinates.
- 🛡️ **OSM Policy Compliant**: Configured custom HTTP `User-Agent` header to adhere to OpenStreetMap tile server usage policies.

## 🛠️ Tech Stack & Dependencies

- **Language**: Java
- **Build System**: Gradle with Kotlin DSL (`build.gradle.kts`) & Version Catalog (`libs.versions.toml`)
- **Min SDK**: 26 (Android 8.0 Oreo)
- **Compile SDK**: 36
- **Target SDK**: 35
- **Core Libraries**:
  - OpenStreetMap: `org.osmdroid:osmdroid-android:6.1.20`
  - Location Services: `com.google.android.gms:play-services-location:21.4.0`
  - UI Components: AndroidX AppCompat, Material Components, ConstraintLayout

## 📁 Project Structure

```
CampusFinder/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/campusfinder/
│   │   │   └── MainActivity.java          # Main Activity & Map setup
│   │   ├── res/layout/
│   │   │   └── activity_main.xml         # Layout with MapView & Status Text
│   │   └── AndroidManifest.xml           # Manifest & Permissions
│   └── build.gradle.kts                   # App build script
├── gradle/libs.versions.toml              # Version Catalog
└── README.md
```

## ⚙️ Setup & Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/Mumo-09/CampusFinder.git
   cd CampusFinder
   ```
2. **Open in Android Studio**:
   - Open Android Studio.
   - Select **Open** and choose the `CampusFinder` project directory.
   - Sync Gradle files.
3. **Run the App**:
   - Connect an Android device or start an emulator (Android 8.0 / API 26+).
   - Ensure an active internet connection to download map tiles.
   - Click **Run** (`Shift + F10`).

## 🔐 Permissions Configured

- `android.permission.INTERNET`: Required to download map tiles from OpenStreetMap.
- `android.permission.ACCESS_FINE_LOCATION`: Required for precise location tracking.
- `android.permission.ACCESS_COARSE_LOCATION`: Required for approximate location tracking.
