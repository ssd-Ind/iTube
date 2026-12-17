# iTube Changelog

All notable changes to **iTube**.

## 1.17.2 — 2026-12-18

### Changed & Added
- **Shorts tab & vertical cards:** Added Shorts to the bottom navigation bar with a 2-column vertical card grid and dedicated Shorts navigation icons.
- **Shorts playback & swipe gestures:** Added vertical swipe navigation between Shorts, automatic fullscreen orientation for Shorts, and Shorts-aware next/autoplay progression.
- **You tab top bar:** Added the `Accounts` selector pill and Settings button to the You tab header.
- **Gaming tab fix:** Updated the Gaming feed browse ID so the Gaming category loads properly.

## 1.17.1 — 2026-12-01

### Changed & Added
- **Custom iTube identity & signing:** Uses application ID `com.itube.android`, custom `[i]Tube` header branding, and adaptive launcher icon.
- **iOS-inspired browse layout:** Added collapsible top bar, capsule category pills, full-bleed portrait video cards, inline Watch Later quick-save, and floating translucent pill bottom navigation.
- **Default player gestures:** Vertical fullscreen/minimize and horizontal seek gestures remain active, while volume and brightness swipe gestures default to off.
- **Decoder fallback resilience:** Decoder initialization errors fall back only for the failing video without overwriting user quality preferences.
