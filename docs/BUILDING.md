# Building iTube

## Requirements
- **JDK 17+** and **Android SDK 37** (app targets Android 7.0+ / API 24)
- `local.properties` pointing to your SDK (`sdk.dir=...`)

## Clone & Build

```sh
git clone --recurse-submodules https://github.com/ssd-Ind/iTube.git
cd iTube

# Debug APK
./gradlew :smarttubetv:assembleStmobileDebug

# Signed release APKs (uses keystore/itube-release.jks or keystore.properties)
./gradlew :smarttubetv:assembleStmobileRelease
```

Exported release APKs are written to `smarttubetv/build/outputs/renamed_apks/stmobileRelease/`:
- `iTube_<version>_arm64-v8a.apk`
- `iTube_<version>_armeabi-v7a.apk`
- `iTube_<version>_universal.apk`
- `iTube_<version>_x86.apk`

## Install & Test

```sh
adb install -r smarttubetv/build/outputs/renamed_apks/stmobileRelease/iTube_1.17.1_arm64-v8a.apk
```

Debug builds append `.debug` to `com.itube.android`, so they can be installed side by side with a release build. On `x86_64` emulators, add `-PemulatorAbi`.

## Key Directories
- `smarttubetv/src/stmobile/`: Touch UI, iOS-inspired browse layout, adaptive icon, and Media3 player
- `common/`: Shared presenters, settings, and account logic
- `MediaServiceCore/` & `SharedModules/`: Forked SmartTube core submodules
