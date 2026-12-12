# Implementation notes

## 2026-09-20

- Continued the existing Slimefun Legacy Kotlin port without modifying `utils/HubItemGroup.kt` or its hub head texture.
- Verified Kotlin compilation, resource processing, shaded packaging, and Bukkit plugin descriptor generation.
- Standardized the custom Elements Manipulation and Junctions menus to six rows, matching the normal Slimefun guide layout.
- Added the normal guide border slots to the Junctions list and recipe views.
- Changed Junctions home navigation to reopen the Elements Manipulation hub and preserved the hub icon/block and texture.
- Applied the same guide frame controls to the Elements Manipulation hub and Drugs list/recipe windows.

### Verification

- `./gradlew.bat build --stacktrace` — blocked by the inherited Java environment setting.
- `$env:JAVA_HOME = $null; .\\gradlew.bat build --stacktrace` — passed with Gradle's Kotlin fallback compiler; no tests are defined.
- `$env:JAVA_HOME = $null; .\\gradlew.bat build --stacktrace` — passed after the Junctions border and hub-navigation fix.
- `$env:JAVA_HOME = $null; .\\gradlew.bat build --stacktrace` — passed after applying the shared guide frame controls.

### Risks and follow-up

- The build reports compatibility deprecation warnings from the Slimefun Legacy/Bukkit APIs, but no compilation failures.
- The Kotlin daemon may be unable to create its temporary marker under the local user cache; Gradle fallback compilation remains successful.
