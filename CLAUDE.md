# iTube — Development Context

iTube is an Android phone YouTube client with application ID `com.itube.android`, single product flavor `stmobile`, touch UI in `smarttubetv/src/stmobile/`, and playback on **androidx.media3 1.10.1** (Cronet media path).

## Repositories & Branches
- Main: `origin` = `https://github.com/ssd-Ind/iTube.git`, branch `custom-itube`.
- Submodules `MediaServiceCore` and `SharedModules` have repo-local `core.autocrlf=false`.

## Build
```sh
ANDROID_HOME=<sdk> ./gradlew :smarttubetv:assembleStmobileDebug
ANDROID_HOME=<sdk> ./gradlew :smarttubetv:assembleStmobileRelease
# -> smarttubetv/build/outputs/renamed_apks/stmobileRelease/iTube_<ver>_<abi>.apk
```
On an `x86_64` emulator, add `-PemulatorAbi`. `minifyEnabled` stays off because reflection over Media3 and pref plumbing requires preserved signatures.

## Key Engineering Rules
- **logcat dumps contain NUL bytes** — use `grep -a`.
- **Always pin the adb serial** (`adb -s <serial>`).
- **Never edit `VIDEO_INFO_TYPE_LIST`** (MediaServiceCore `VideoInfoService`). Phone `/player` ordering comes from `PhoneSourcePlanner` (`videoinfo/V2/sources/`).
- The second `/player` call on playable videos is the **deferred WEB subtitle-enrichment fetch**; do not deduplicate it.
- `GOOGLEVIDEO_RANGE_QUERY` (`Media3SourceFactory`) **stays false**.
- Edge-to-edge is enforced from targetSdk 35/36+: `MobileActivity.installContentInsets()` and `shouldInsetContentFor*` handle safe insets cleanly (`MobileAppDialogActivity` opts out so its dim covers the status bar).
- Bottom sheets derive their background from `bottomSheetDialogTheme` -> `bottomSheetStyle` (`elevationOverlayEnabled=false`), never from code `setBackground`.
- Media fetches outside the player use `MediaHttpClient` and route 403 recovery through `ErrorFixerController`.
- InnerTube runs over HTTP/2 (`PreferHttp2` initialized early in `MobileMainApplication`).
