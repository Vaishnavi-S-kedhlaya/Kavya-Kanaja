# Kavya-Kanaja

Kavya-Kanaja is a native Android Jetpack Compose MVP for discovering Kannada poetry. It follows the SOP brief with a maroon and gold visual system, poem of the day, library search, poet profiles, favorites, word meanings, sharing, and an explanation screen.

## Current Features

- Splash screen with Kavya-Kanaja branding
- Home screen with poem of the day
- Tappable Kannada words with meaning popup
- Romanized poem toggle
- Library with search and theme filters
- Poet list and poet detail pages
- Favorites tab with in-memory bookmarking
- Poem detail and explanation screens
- Sample `poems.json` and `poets.json` in `app/src/main/assets`

## Open In Android Studio

1. Open this folder: `C:\Users\vaish\Desktop\internship-project`
2. Let Android Studio sync Gradle dependencies.
3. Use JDK 17 in Android Studio settings if prompted.
4. Run the `app` configuration on an emulator or Android device.

## Next Implementation Steps

1. Add persistent favorites with Room.
2. Replace in-memory sample data with JSON parsing from assets.
3. Add real audio files and Media3 playback.
4. Connect the explanation screen to Gemini or another approved AI backend.
5. Add proper Noto Serif Kannada font files under `app/src/main/res/font`.
6. Add instrumentation tests for navigation and search.

## Project Structure

```text
app/src/main/java/com/kavyakanaja/app/MainActivity.kt
app/src/main/assets/poems.json
app/src/main/assets/poets.json
app/src/main/res/
gradle/libs.versions.toml
```

The first implementation intentionally keeps the Kotlin code compact so it is easy to present, debug, and evolve during the internship.
