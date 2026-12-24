# Developers Shelf

An Android app for reading developer articles from [DEV Community](https://dev.to), with local caching and saved articles for offline reading. Built with Kotlin and Jetpack Compose.

## Features

- **Paginated article feed** powered by Paging 3 and a `RemoteMediator`
- **Offline cache** of the feed using Room
- **Save for later**: keep articles, including their content, on the device
- **Offline mode** with a banner when there is no connection
- **Daily update check** with WorkManager and a notification for new articles
- **Adaptive layout**: bottom navigation on phones, navigation rail on wide screens

## Tech stack

| Area | Library |
|---|---|
| Language | Kotlin, Coroutines, Flow |
| UI | Jetpack Compose, Material 3 |
| State management | Orbit MVI, ViewModel |
| Dependency injection | Koin |
| Networking | Ktor, kotlinx.serialization |
| Local storage | Room, SharedPreferences |
| Pagination | Paging 3 |
| Background work | WorkManager |
| Images | Coil |
| Testing | JUnit 4, MockK, coroutines-test, paging-testing |

## Architecture

The app is a single module split into layers. The UI talks to ViewModels, ViewModels call use cases, and use cases depend on a repository interface implemented in the data layer. Room is the source of truth for the feed.

```
com.maged_nan.devshelf
├── common/          # Shared utilities and network status
├── data/            # Room, Ktor API, DTOs, mappers, repository implementation
├── domain/          # Entities, repository interface, use cases
├── paging/          # RemoteMediator
├── presentation/    # Compose screens, ViewModels, UI models, theme
├── worker/          # Daily update check
├── notifications/   # Notification channel and content
└── di/              # Koin modules
```

## Getting started

### Requirements

- A recent version of Android Studio that supports Android Gradle Plugin 9.5
- Android SDK 37.1
- A device or emulator running Android 7.0 (API 24) or later

The Gradle wrapper (9.6.0) is included. No API key is needed.

### Run

1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/<your-repo>.git
   ```
2. Open the project folder in Android Studio.
3. Wait for Gradle sync to finish.
4. Select a device and click **Run**.

## Testing

```bash
./gradlew testDebugUnitTest          # Unit tests
./gradlew connectedDebugAndroidTest  # Room DAO tests (needs a device or emulator)
```

## Permissions

| Permission | Why |
|---|---|
| `INTERNET` | Fetch articles |
| `ACCESS_NETWORK_STATE` | Detect offline mode |
| `POST_NOTIFICATIONS` | Notify about new articles (Android 13+) |

## Acknowledgements

Article data comes from the [Forem API](https://developers.forem.com/api/v1). This project is not affiliated with DEV or Forem.
