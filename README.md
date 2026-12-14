<div align="center">


# Guardian Android

### A family safety and coordination app with Parent and Child modes.

[![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/compose)
[![Firebase](https://img.shields.io/badge/Backend-Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)](https://firebase.google.com/)

**[Repository](https://github.com/dipongkorray553-crypto/Guardian-Android)** · **[Report an Issue](https://github.com/dipongkorray553-crypto/Guardian-Android/issues)**

</div>

---

## Overview

**Guardian Android** is a planned Android family-safety application designed around two roles in one app: **Parent** and **Child**. The project direction includes secure family pairing, clear consent and permissions, and reliable communication between paired devices.

The project is being developed for private APK distribution. This README documents the agreed product direction and intended architecture. It does not claim that every listed feature is already implemented or production-ready.

## Product Goals

- One Android application with separate Parent and Child modes.
- Secure family pairing using a QR code and a 6-digit pairing code.
- Firebase-backed account and family data.
- Clear permission explanations and user-visible controls.
- Reliable behavior when connectivity is interrupted.
- Private APK distribution rather than public Play Store release as the current plan.

## Planned Technology Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM / Clean Architecture |
| Dependency injection | Hilt |
| Local storage | Room, DataStore |
| Background work | WorkManager |
| Backend | Firebase |
| Authentication | Firebase Authentication |
| Data | Cloud Firestore |
| Notifications | Firebase Cloud Messaging |
| Server-side operations | Cloud Functions |
| App integrity / diagnostics | App Check, Crashlytics |
| Build automation | GitHub Actions |

Confirm the actual dependencies and enabled Firebase products against the current source code before treating this table as an implementation inventory.

## Planned Core Modules

### Parent mode
- Family and paired-device overview.
- Pairing flow and connection status.
- Configurable safety and check-in features.
- Clear access to permission and notification status.

### Child mode
- Join a family through QR or 6-digit pairing.
- View pairing and permission status.
- Receive relevant family notifications.
- Access visible controls and information about enabled features.

### Shared platform
- Authentication and role handling.
- Secure pairing lifecycle.
- Local persistence and offline-aware synchronization.
- Notification delivery.
- Error handling and diagnostics.

## Privacy and Safety Principles

Guardian is intended to be transparent and consent-based.

- No hidden surveillance or stealth operation.
- Explain permissions before requesting them.
- Use Android permission prompts and platform APIs appropriately.
- Make pairing and account status visible to users.
- Apply least-privilege access to family data.
- Enforce authorization on trusted server-side code, not only in the UI.
- Provide a clear way to unpair or leave a family.
- Do not collect or retain more data than the feature requires.

Location, screen-time, battery, SOS, and check-in capabilities must be documented according to what is actually implemented and enabled. Do not imply that Android can bypass system permission or device restrictions.

## Architecture Overview

```text
Guardian Android App
|
+-- Parent Mode
|
+-- Child Mode
|
+-- Presentation (Jetpack Compose)
|
+-- Domain (use cases and business rules)
|
+-- Data
|   +-- Room / DataStore
|   +-- Firebase repositories
|
+-- Background work (WorkManager)
|
+-- Firebase services
    +-- Authentication
    +-- Cloud Firestore
    +-- Cloud Functions
    +-- Cloud Messaging
    +-- App Check / Crashlytics
```

This is the intended architecture outline. Update it to match the modules and packages in the current repository.

## Getting Started

### Requirements

- Android Studio compatible with the project's Gradle and Android Gradle Plugin versions.
- JDK version required by the Gradle configuration.
- Android SDK platform and build tools required by the project.
- A Firebase project configured for the Android application.

### Clone

```bash
git clone https://github.com/dipongkorray553-crypto/Guardian-Android.git
cd Guardian-Android
```

### Firebase configuration

1. Register the Android application in the Firebase project using the exact application ID from Gradle.
2. Download the matching `google-services.json`.
3. Place it in the Android app module directory specified by the project configuration.
4. Enable only the Firebase products actually used by the current build.
5. Configure Firestore security rules and any required Cloud Functions.
6. Never commit private service-account credentials or admin keys.

The exact module path and Firebase setup may vary. Follow the repository's Gradle configuration and setup files.

### Build

Use the Gradle wrapper included in the repository:

```bash
./gradlew assembleDebug
```

On Windows:

```bat
gradlew.bat assembleDebug
```

The debug APK is normally generated under the app module's `build/outputs/apk/debug/` directory. Confirm the actual module name and build variant.

## Firebase Security Checklist

- [ ] Firestore rules deny access by default.
- [ ] Every family record is scoped to authorized family members.
- [ ] Parent/Child role checks are enforced server-side where required.
- [ ] Pairing codes expire and cannot be reused after successful pairing.
- [ ] Pairing attempts are rate-limited.
- [ ] Sensitive actions are validated by trusted backend code.
- [ ] Firebase App Check is configured where supported.
- [ ] No service-account key or admin credential is shipped in the APK.
- [ ] Test rules with the Firebase Emulator Suite before production use.

## Build Automation

The project may use GitHub Actions to build a debug APK. Keep workflow configuration aligned with the Gradle wrapper, JDK, Android SDK requirements, and actual application module.

Do not publish signing keys, keystores, passwords, Firebase admin credentials, or other secrets in workflow files or build artifacts.

## Project Status

This repository is under active development. Planned features and architecture notes in this README are not a guarantee that a feature is already available. Update this section with tested milestones, supported Android versions, and release notes as implementation progresses.

## Contributing

For now, open an issue to discuss bugs or proposed changes. Do not include personal location data, private family information, access tokens, or production credentials in public issues.

## License

Check the repository for a `LICENSE` file. If no license has been selected, do not claim that the project is open source or grant reuse permissions through this README.

---

<div align="center">

**Built by [Dipongkor Roy](https://github.com/dipongkorray553-crypto)**

[GitHub](https://github.com/dipongkorray553-crypto) · [Instagram](https://instagram.com/dipongkor135)

*Code • Create • Innovate*

</div>

---

## Repository notes

- The Android source is packaged in `Guardian_Android_V1_Firebase_Configured.zip` (project root `guardian_v1/`).
- The archive includes a Firebase client configuration (`app/google-services.json`). It is a client identifier, not a server secret, but Firestore and Authentication rules must be locked down before any public release.
- This is an early V1 skeleton (Compose UI, Firebase Auth/Firestore/Messaging/Functions), not a feature-complete app.
