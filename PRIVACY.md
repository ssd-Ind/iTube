# Privacy Policy for iTube

**Last updated:** December 1, 2026

This Privacy Policy applies to **iTube**, an open-source YouTube client for Android
(package ID `com.itube.android`). iTube is an independent project and is not
affiliated with Google or YouTube.

## 1. Summary

iTube has **no backend of its own** and collects **no personal data**. The app
communicates only with YouTube/Google, optional public community APIs you can
disable in Settings, and GitHub Releases for update checks. There are no
analytics, trackers, advertising SDKs, or crash reporting services.

## 2. Data Collected

**None.** iTube has no developer-controlled server, no separate account system,
and no telemetry or analytics frameworks. No usage or personal data is sent to
the app maintainer.

## 3. YouTube / Google

- **Sign-in is optional.** You can use iTube fully signed out. If you choose to
  sign in, iTube uses Google's official OAuth 2.0 device-code flow directly on
  Google's own authorization page; your password is never entered into iTube.
- **Tokens stay on your device.** Authentication tokens remain in local app
  storage on your device and are excluded from app backups.
- **Direct connection.** Video streams, search, and account data are fetched
  directly between your device and Google/YouTube servers, subject to Google's
  and YouTube's own terms and privacy policies.

## 4. Optional Community Services

When enabled, iTube sends **only the video ID** to retrieve crowd-sourced
metadata (read-only, without account tokens or personal identifiers):

- **SponsorBlock** (`sponsor.ajay.app`) — sponsor-segment timestamps
- **DeArrow** (`sponsor.ajay.app`, `dearrow-thumb.ajay.app`) — de-clickbait
  titles and thumbnails
- **Return YouTube Dislike** (`returnyoutubedislikeapi.com`) — estimated dislike
  counts (off by default)

Each option can be disabled in Settings.

## 5. Update Checks

iTube checks **GitHub Releases** (`ssd-Ind/iTube`) for newer versions. This
performs a standard HTTPS request to GitHub without sending account data or
personal identifiers.

## 6. Contact

For questions about iTube's privacy behavior, open an issue at
`https://github.com/ssd-Ind/iTube`.
