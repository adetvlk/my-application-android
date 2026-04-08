# My Application

Android app project built with Kotlin and Gradle.

## Requirements

- Android Studio
- JDK 11 or newer

## Open locally

1. Open this folder in Android Studio.
2. Let Gradle sync complete.
3. Run the `app` configuration on an emulator or device.

## Build from terminal

If Java is not already configured in your shell on macOS, you can use Android Studio's bundled JDK:

```zsh
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

