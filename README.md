# MonoNoir — OLED Black & White Theme Suite

A Kotlin + Jetpack Compose starter app based on the supplied torn-paper monochrome phone reference.

## Open and build
1. Open this folder in Android Studio (Ladybug or newer).
2. Allow Gradle sync and install Android SDK Platform 35.
3. Run the `app` configuration on an Android device (API 23+).
4. Build > Build APK(s). The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

A Gradle wrapper is not included; Android Studio can use its configured Gradle installation.

## Included
- OLED black Material 3 color system and Compose gallery/preview screens.
- Two bundled vector wallpaper designs: pure black and torn-paper split monochrome.
- Home, lock, or both wallpaper application through `WallpaperManager`.
- Runtime wallpaper permission guidance (no special permission is needed for `WallpaperManager`).
- Installed-app listing and monochrome icon PNG export to app-specific external storage.
- Clear launcher limitations and shortcut guidance.

## Android limitations
Android does not expose a public API for silently replacing every installed app icon system-wide.
This app exports monochrome PNG icon assets. Users can apply them through a compatible launcher,
or create shortcuts where the launcher supports custom shortcut icons. Android 13+ themed icons
also depend on launcher support and the target app providing a monochrome adaptive icon layer.

## Notes
- Temperature is shown as a preview placeholder because reliable ambient/device temperature
  access is hardware-specific and often unavailable to ordinary apps.
- Battery percentage in the preview is illustrative; it is not a persistent lock-screen widget.
- The wallpaper action uses Android's system wallpaper service and may show a system confirmation UI.
