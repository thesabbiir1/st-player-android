# ST Player

A free, open-source Android media player project built with Kotlin, Jetpack Compose and the VideoLAN LibVLC playback engine.

## Current status

**Bootstrap stage — first Android app skeleton.** The initial version provides a dark Compose interface, a system file picker for local videos, and LibVLC-backed playback. More library, subtitle, audio and personalization features will be added incrementally.

## Requirements

- Android 7.0+ (API 24+) for the current baseline
- Android Studio / JDK 17 for local development
- Internet access for the first Gradle dependency download

## Build

Open this repository in Android Studio and run the `app` configuration, or trigger the **Build Android APK** workflow from the Actions tab. The workflow uploads a debug APK as an artifact.

## Playback engine

ST Player uses the official VideoLAN LibVLC Android artifact. LibVLC is LGPL-2.1; review and comply with the applicable license and notices when redistributing the app. See the [official VLC for Android project](https://github.com/videolan/vlc-android).

## Roadmap

- [x] Initial Android project and cloud APK workflow
- [x] Dark home screen and local video picker
- [x] LibVLC playback integration
- [ ] Media library scanning and folders
- [ ] Playback history and resume position
- [ ] Subtitle selection and audio track controls
- [ ] Audio player and equalizer
- [ ] Additional themes and accessibility settings

## License

Project source is licensed under the GNU GPL-3.0-or-later. Third-party components retain their own licenses; see their respective notices.
