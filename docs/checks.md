# Checks by running

Each check needs an emulator or a device. The instructor runs the commands and
reports the result; it is recorded in the last column. Until then a check is
**pending**. Note the device or emulator version and the run configuration with
each reported result.

| № | Stage | Check | How | Result |
|---|---|---|---|---|
| 1 | 1 | Environment | Android Studio syncs on JDK 17 with wrapper Gradle 8.0 and AGP 8.1.1. Run configuration `app`: installs and shows "Hello World" | OK (reported): sync passed on JDK 17 (Gradle JVM set in Android Studio), Navigation 2.8.9 resolved. App run not reported yet |
| 2 | 1 | Core tests | `./gradlew :core:test` passes (copied library) | OK (reported) |
| 3 | 1 | First transition | Run configuration `nav-basic`: the list of 20 movies opens at start; a tap opens details with the fixed heading "Movie details"; "Back" returns to the list in one press | pending |
| 4 | 1 | Same heading for any movie | Open movie 1, back, open movie 2: the heading does not change (no `movieId` argument yet) | pending |
