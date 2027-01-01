# Nova Media

**Nova Media** is an open-source Android media discovery and playback app developed by **Yousef Alouri**.

## Features

- Compose dark/light UI with English and Arabic/RTL support
- Clearly labeled demo catalog that works without API keys
- Search, discovery, favorites, library, and playback-progress storage
- Media3 ExoPlayer for HLS, DASH, HTTP/HTTPS, and local playback
- HTTPS-only manifest source management
- Room, DataStore, Hilt, Navigation Compose, and Coroutines

## Screenshots

Place screenshots in `docs/screenshots/` after running the app.

## Requirements

- Android Studio Ladybug or newer
- JDK 17
- Android SDK 35
- Internet access for Gradle dependencies

## Build

```bash
./gradlew assembleDebug
./gradlew test
./gradlew lint
```

The debug APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## Data sources

The app includes a labeled demo catalog, so no API key is required for basic use. Real catalog APIs can be implemented behind `MediaRepository` in `data/remote` and configured locally.

Do not place API keys in source files or GitHub. Use local properties or environment configuration. Future providers must expose structured metadata, artwork, playback URLs, and subtitle data; never execute APK, DEX, or JavaScript downloaded from a source.

## Content and source policy

Only add media you are authorized to play. Nova Media does not bypass DRM or provide unauthorized extraction.

## License

Apache License 2.0. See `LICENSE`.