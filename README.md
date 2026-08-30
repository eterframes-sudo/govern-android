# Govern — Android

**Urban-tech phone health** by **Nation Soft-Solutions**.

Repo: [github.com/eterframes-sudo/govern-android](https://github.com/eterframes-sudo/govern-android)

Open this folder in **Android Studio**, press Run, or **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

Navy `#061A3A` · Teal `#12C4B8` · light and dark · city-grid HUD.

Application id: `com.nationsoftsolutions.govern`

## Dashboards

| Screen | What it does |
|---|---|
| **Home** | One phone health score + live tiles |
| **Clean** | Junk files and duplicates |
| **Battery** | Health, cycles, charging habits |
| **Data** | Monthly mobile usage by app |
| **Protect** | Scam calls and spam SMS |
| **VPN** | Connect / disconnect, city nodes, kill switch, split tunnel |
| **Focus** | Screen time and notification controls |
| **Connect** | Wi‑Fi, mobile data, hotspot, internet strength |
| **Freeze** | Freeze unwanted apps |
| **Weather** | Kampala forecast |
| **Settings** | Light / dark mood, reset demo |

## Open in Android Studio

1. Clone: `git clone https://github.com/eterframes-sudo/govern-android.git`
2. **File → Open** the cloned folder (the one with `settings.gradle.kts`).
3. Wait for Gradle sync. If the wrapper JAR is missing, Android Studio will offer to generate it (Gradle 8.9).
4. Pick a device or emulator and press **Run**.

## Build an APK

On GitHub: **Actions** → latest run → artifact **Govern-debug-apk**.

On your machine:

```bash
./gradlew assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

## Demo vs device radios

This APK is a **full working product demo**. VPN, Wi‑Fi scan, hotspot, and freeze are interactive in the UI.

On a real phone, a production VPN needs your own servers plus a complete `VpnService`. System freeze and silent radio toggles need extra Android APIs.

## Brand

- Navy `#061A3A`
- Teal `#12C4B8`
- Light: concrete / steel
- Dark: night-city navy + teal glow
- Mark: white phone, teal shield, **G**
