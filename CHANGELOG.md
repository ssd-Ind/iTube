# iTube Changelog

All notable changes to **iTube**.

## 1.17.1 — 2026-12-01

### Changed & Added
- **Custom iTube identity & signing:** Uses application ID `com.itube.android`, custom `[i]Tube` header branding, and adaptive launcher icon.
- **iOS-inspired browse layout:** Added collapsible top bar, capsule category pills, full-bleed portrait video cards, inline Watch Later quick-save, and floating translucent pill bottom navigation.
- **Default player gestures:** Vertical fullscreen/minimize and horizontal seek gestures remain active, while volume and brightness swipe gestures default to off.
- **Decoder fallback resilience:** Decoder initialization errors fall back only for the failing video without overwriting user quality preferences.
