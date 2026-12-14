<div align="center">

# Guardian Android

**A family-safety and coordination app concept with Parent and Child modes.**

![Developer](https://img.shields.io/badge/Developer-DIPONGKOR-2F6BFF?style=for-the-badge)
![Role](https://img.shields.io/badge/App%20Developer%20%7C%20Web%20Developer%20%7C%20AI%20Enthusiast-3DE0FF?style=flat-square&color=3DE0FF)
![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)

</div>

---

## Overview

Guardian Android is an **early V1 skeleton** for a family-safety application with two roles in one app: Parent and Child. The project direction is secure family pairing, clear consent/permissions and reliable communication, with private APK distribution as the current plan. The source is packaged as a ZIP (`guardian_v1/`) rather than a browsable tree.

## Product goals (planned)

- One app with separate Parent and Child modes.
- Pairing with a QR code and a 6-digit code.
- Firebase-backed accounts and family data.
- Clear permission explanations and user controls.
- Reliable behaviour when connectivity is interrupted.

## Technology stack

| Layer | Technology |
|---|---|
| Language | Kotlin 2.0.21 |
| UI | Jetpack Compose, Material 3, Navigation Compose, Icons Extended |
| Backend | Firebase Auth, Firestore, Messaging, Functions |
| Async | Kotlin Coroutines / Play Services |
| Build | Gradle Kotlin DSL, GitHub Actions (`android.yml`) |

- Application ID: `com.dipongkor.guardian`
- Min SDK 26 · Compile SDK 36
- Manifest permissions found: `INTERNET`, `POST_NOTIFICATIONS`
- Source size: a small V1 skeleton (2 Kotlin files plus Firebase configuration)

## Repository structure

```
Guardian_Android_V1_Firebase_Configured.zip
  guardian_v1/
    app/                 Kotlin/Compose skeleton + google-services.json
    functions/           Firebase Functions (Node.js)
    .github/workflows/   build workflow (runs after extraction)
    BUILD_FIX_NOTES.md, GITHUB_UPLOAD.md, V1_STATUS.md, README.md
```

## Installation

1. Extract the ZIP; GitHub does not execute workflows while they are inside an archive.
2. Open `guardian_v1/` in Android Studio (JDK 17, SDK 36) or push the extracted files to the repository root and run the build workflow.
3. Install the debug APK on a device for local testing.

## Configuration

The archive contains a Firebase client configuration (`app/google-services.json`). Replace it with the configuration for your own Firebase project before distribution. Firebase Functions live under `functions/` with their own `package.json`.

## Usage

At this V1 stage the project is a skeleton for the Parent/Child experience, not a feature-complete app. Check `V1_STATUS.md` and `BUILD_FIX_NOTES.md` in the archive for the actual implementation state.

## Security notes

- `google-services.json` contains a Firebase **client** API key. It is not a server secret, but Firestore/Auth rules must be locked down.
- No server credentials or private keys are committed.
- A family-tracking app requires informed consent from all participants, especially the Child role.

## Build and deployment

Use the included workflow after extraction, or `./gradlew assembleDebug` locally. Private APK distribution is the stated plan; no Play Store release is configured.

## Roadmap

The Parent/Child pairing, consent flows and reliability features are product goals listed above — not verified as implemented in V1.

## Contributing

Open issues with the specific V1 gap you want addressed; keep changes small and verifiable.

## Developer

**DIPONGKOR** · App Developer | Web Developer | AI Enthusiast
[GitHub](https://github.com/dipongkorray553-crypto)
