# LEVEL UP

A small Android foundation app built with Kotlin, Jetpack Compose, Material 3, and MVVM.

## What is included

- System-aware light and dark application themes.
- Bottom navigation for Home, Tasks, and Profile.
- A dashboard with a sample player card, XP progress, and today's sample tasks.
- A task list whose checkboxes update in memory and remain in sync between Home and Tasks.
- A basic sample player profile.

The player details, XP, streak, totals, and tasks are sample data. Task completion is kept only in the current app process; no persistence or XP rewards are implemented.

## Project structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/levelup/app/
│       │   │   ├── MainActivity.kt
│       │   │   ├── data/model/TodayTask.kt
│       │   │   └── ui/
│       │   │       ├── LevelUpApp.kt
│       │   │       ├── components/
│       │   │       ├── dashboard/
│       │   │       ├── navigation/
│       │   │       ├── profile/
│       │   │       ├── tasks/
│       │   │       └── theme/
│       │   └── res/values/
│       └── test/java/com/levelup/app/ui/dashboard/
├── gradle/libs.versions.toml
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── gradlew
├── gradlew.bat
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Open, build, and run

1. Install Android Studio, a JDK 17 runtime (Android Studio's bundled runtime is suitable), and Android SDK Platform 36 with Build Tools from SDK Manager.
2. In Android Studio, choose **Open** and select this project folder. Accept the Gradle sync and dependency-download prompts.
3. Create or select an emulator (API 26 or newer), or connect an Android device with USB debugging enabled.
4. Select the `app` run configuration and press **Run**.

From a terminal with JDK 17 and Android SDK configured, build with `.\gradlew.bat :app:assembleDebug` and run unit tests with `.\gradlew.bat :app:testDebugUnitTest`. Android Studio's bundled JDK can be selected in **Settings > Build, Execution, Deployment > Build Tools > Gradle**.
