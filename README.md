<div align="center">
  <img src="assets/icon.svg" alt="iTube app icon" width="160" height="160" />
  <h1>iTube</h1>
  <h3>A clean, custom YouTube client for Android</h3>
  <p>
    <a href="https://github.com/ssd-Ind/iTube/releases/latest"><img src="https://img.shields.io/badge/Release-v1.17.1-F5B041?style=for-the-badge&logo=android&logoColor=121216" alt="Latest release" /></a>
    <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-1E1A24?style=for-the-badge" alt="MIT License" /></a>
    <img src="https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 7.0+" />
  </p>
</div>

<br>

> [!WARNING]
> <details>
>   <summary>Disclaimer & Privacy</summary>
>   <p>iTube runs locally on your device. Sign-in tokens, watch history, cache, and preferences stay in local app storage and are never sent to third-party tracking servers. Optional SponsorBlock, DeArrow, and Return YouTube Dislike lookups contact their respective public APIs, and update checks query GitHub Releases. Accessing YouTube through third-party clients may violate YouTube's Terms of Service—use iTube at your own risk. See <a href="PRIVACY.md">PRIVACY.md</a> for details.</p>
> </details>

<div align="center">
  <h1>Features</h1>
</div>

- YouTube playback, search, subscriptions, playlists, and recommendations (signed in via Google device code or signed out — no microG, GmsCore, or root required)
- Clean phone interface with `[i]Tube` branding, adaptive icon, collapsible header, floating pill bottom navigation, full-bleed portrait cards, and light/dark themes
- **androidx Media3** player with up to 4K playback, chapters, subtitles, background audio, Picture-in-Picture, and draggable mini-player
- Offline downloads with selectable video quality or audio-only saving
- Built-in **SponsorBlock**, **DeArrow**, **Return YouTube Dislike** (optional), and no Shorts clutter
- Casting to **Chromecast** and **Android TV** remote pairing
- Vertical fullscreen/minimize and horizontal seek gestures enabled out of the box (volume/brightness swipe gestures disabled by default, configurable in Settings)
- Open-source under the [MIT License](LICENSE) with zero analytics, trackers, or ads

<br>

<div align="center">
  <h1>Download</h1>
  <p>
    <a href="https://github.com/ssd-Ind/iTube/releases/latest"><img src="https://img.shields.io/badge/Download_APK-Latest_Release-F5B041?style=for-the-badge&logo=github&logoColor=121216" alt="Download latest APK" /></a>
  </p>
</div>

<details>
  <summary>Installation & Build Notes</summary>

  - iTube uses application ID `com.itube.android`, so it installs cleanly alongside the official YouTube app without package conflicts.
  - Most modern phones should install `iTube_1.17.1_arm64-v8a.apk` (or `iTube_1.17.1_universal.apk` as a fallback).
  - Verify the release signing certificate SHA-256 (`e913476311d78df22d2ff0550b89fdac01ae96b049ca831d5392a38f063689a7`) with `apksigner verify --print-certs`.
  - To update an existing iTube installation while keeping your login and playlists:
    ```sh
    adb install -r iTube_1.17.1_arm64-v8a.apk
    ```
  - To build from source, see [docs/BUILDING.md](docs/BUILDING.md). Third-party license notices are in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

</details>
