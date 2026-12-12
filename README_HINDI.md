# RAJ AI — 10/10 Master Project Package (Foundation)

**Package status:** combined Android Java foundation + full master feature register. This is NOT a finished 10/10 app or a verified APK. Features are marked honestly in `MASTER_FEATURE_REGISTER_HINDI.md`.

## Project identity
- App: RAJ AI
- Application ID: `com.rajai.assistant`
- Language: Java
- Android project: Gradle / Android Gradle Plugin 8.7.3, compileSdk 35, minSdk 26
- Starting budget: free-first; no paid service should be enabled without explicit approval.

## Open/build
1. Extract this ZIP.
2. Open the extracted project folder in Android Studio with JDK 17.
3. Allow Gradle sync (internet required for first dependency/plugin download).
4. Build > Build APK(s). Install and test on a device only after reviewing permissions.

GitHub Actions workflow is included under `.github/workflows/` as a cloud-build starting point. CI success and APK generation still need to be verified in the user's repository.

## Current implemented foundation
See `FEATURE_MATRIX_HINDI.md`. It includes Java chat UI, Hindi voice input/output foundation, configurable OpenAI-compatible endpoint, local conversation history, settings shortcuts, notification-listener foundation and local command routing.

## Important truth
This package does not yet implement every requested feature. All requirements are tracked in `MASTER_FEATURE_REGISTER_HINDI.md`; unimplemented items are explicitly marked pending. No promise of production readiness, 10/10 quality, or a successful APK build is made until automated tests and real-device QA pass.

## Security
- Never commit API keys or passwords to GitHub.
- A production release should use a secure backend proxy for provider keys.
- Calls, messages, notifications, camera, microphone, contacts, screen capture and face enrollment must use explicit Android permissions/consent.
- No covert recording, silent messaging, or unrestricted phone control.
