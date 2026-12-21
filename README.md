# Otter (Otter-extended)

### Video/Audio Downloader for Android

**Otter** is a maintained fork / next version of [Seal](https://github.com/JunkFood02/Seal) — a free and open-source video/audio downloader for Android powered by [yt-dlp](https://github.com/yt-dlp/yt-dlp).

**Repository:** https://github.com/Argonstone-dev/Otter-extended  
**Package:** `com.argons.otter`

## Changes from Seal

- Package renamed to `com.argons.otter`
- App name: **Otter**
- Updated `youtubedl-android` to **0.18.1** (latest available — newer yt-dlp, FFmpeg, Python, 16 KB page size support)
- Version: **2.1.0-alpha.1**
- Theme and internal identifiers updated from Seal → Otter
- GitHub links and auto-update target: `Argonstone-dev/Otter-extended`

## Features

- Download videos and audio from hundreds of sites supported by yt-dlp
- Format selection, playlist support, custom commands
- Built-in yt-dlp updater
- Material You / dynamic color
- Multi-language support

## Build

```bash
./gradlew assembleRelease
# or
./gradlew assembleDebug
```

Requires Android SDK (compileSdk 35) and JDK 17+.

## License

GNU General Public License v3.0 — same as original Seal.

Original project: https://github.com/JunkFood02/Seal  
youtubedl-android: https://github.com/yausername/youtubedl-android
