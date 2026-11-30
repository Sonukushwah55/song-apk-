# CYBERDECK_OS — Android APK Project

Is folder me aapke Dark Blue Hacker Music & Video Player ka poora native Android Studio project hai:
- **Auto-Scan Phone Storage (`MainActivity.kt`)**: App open hote hi permission leke phone ke saare MP3 songs (unke album art ke sath) aur Videos automatically load kar leta hai.
- **Background Playback + Cute Dark-Blue Notification Bar (`MediaPlaybackService.kt`)**: App minimize ya close karne ke baad bhi foreground service background me chalti rehti hai aur notification bar me Play/Pause/Prev/Next controls dikhte hain.

## APK Kaise Banayein (2 Aasan Tarike)

### Tarika 1: Android Studio (PC par — 1 Click)
1. Is ZIP ko unzip karein aur **Android Studio** me `Open` karke is folder ko select karein.
2. Gradle sync complete hone dein.
3. Top menu me **Build → Build Bundle(s) / APK(s) → Build APK(s)** click karein.
4. Tayar APK yahan milega: `app/build/outputs/apk/debug/app-debug.apk` — isko phone me copy karke install kar lein.

### Tarika 2: Bina PC ke (Free GitHub Actions se)
1. GitHub par ek naya repository banayein aur is folder ki saari files upload karein.
2. **Actions** tab me **Build Cyberdeck APK** workflow automatically chalega aur 2–3 minute me downloadable `CYBERDECK-Player-APK` (`.apk` file) bana dega.
