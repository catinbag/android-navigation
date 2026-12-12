# Android navigation

One topic, shown in several small apps: navigation between fragments with the Navigation Component. The demo continues the movie catalog from the lecture 6 project (`android-fragments`). Each module is an app. The code is Java (source level 8), the build is Kotlin DSL with a version catalog. All scenarios work offline.

## Modules

| Module | What it shows |
|---|---|
| `core` | Pure Java library, copied from `android-fragments`. `Movies.sample()` (20 movies, ids 1..20), `Movies.find(long)`, JUnit tests |
| `fr-transactions` | Module 0: the old navigation from lecture 6 — `newInstance`, `replace`, `addToBackStack` in the Activity. Viewed first, no Navigation dependency |
| `nav-basic` | The main demo: the graph, `movieId` argument in a `Bundle`, deep link `movies-demo://movie/{movieId}` (frames 0.4, 4.1–6.4) |
| `nav-basic-first` | Reserve: the first transition — the graph with an action, the details show a fixed heading (frames 2.2–3.3) |
| `nav-basic-safeargs` | Reserve: the same transition through the Safe Args plugin and the generated `Directions`/`Args` classes (frames 4.R1.1–4.R1.2) |
| `nav-basic-cycle` | Reserve: the loop "list → details → reviews → list"; the `popUpTo` fix is typed live in class (frames 5.R1.1–5.R1.3) |
| `nav-basic-crash` | Reserve: the list action called from the details, `IllegalArgumentException` caught and logged (frame 8.2) |
| `nav-bottom` | Reserve: `BottomNavigationView`, sections «Фильмы», «Избранное», «Жанры», one back stack per section (frames 7.R1.1–7.R1.2) |
| `nav-drawer` | Reserve: `DrawerLayout`, `AppBarConfiguration`, the menu button vs "Up" (frames 7.R2.1–7.R3.1) |
| `nav-tabs` | Reserve: two pages «Описание» and «Отзывы» inside the details, `ViewPager2` + `TabLayoutMediator` (frame 7.R4.1) |
| `nav-stack` | Extra: the visible back stack — a panel with the destinations, top first, and `popBackStack()` from code |
| `nav-deeplink` | Extra: deep links as the whole demo — `movies-app://movies` on the list and `movies-app://movie/{movieId}` on the details, the programmatic entry `navigate(Uri)` from the list (frames 6.1–6.4, extended) |
| `app` | An empty module made by the IDE project wizard. The demos do not use it |

The reserve modules keep one navigation task per app: the instructor opens a ready variant from the run configuration list without editing source files.

## Find a demo

| Module | Run configuration | Frames | Files to open | Logcat tag |
|---|---|---|---|---|
| `fr-transactions` | `fr-transactions` | 0.1–0.3 | `MainActivity`, `showDetails()` | none |
| `nav-basic-first` | `nav-basic-first` | 2.2–3.3 | `movies_nav.xml`, `activity_main.xml`, both fragments | none |
| `nav-basic` | `nav-basic` | 0.4, 4.1–6.4 | the graph, the manifest, both fragments | none |
| `nav-basic-safeargs` | `nav-basic-safeargs` | 4.R1.1–4.R1.2 | both fragments, generated `Directions`/`Args` | none |
| `nav-basic-cycle` | `nav-basic-cycle` | 5.R1.1–5.R1.3 | the graph, `ReviewsFragment` | none |
| `nav-basic-crash` | `nav-basic-crash` | 8.2 | `MovieDetailsFragment`, the graph | `CrashDemo` |
| `nav-bottom` | `nav-bottom` | 7.R1 | `MainActivity`, `bottom_nav.xml` | none |
| `nav-drawer` | `nav-drawer` | 7.R2–7.R3 | `MainActivity`, `activity_main.xml` | none |
| `nav-tabs` | `nav-tabs` | 7.R4 | `MovieDetailsFragment`, `DetailsPagerAdapter` | none |
| `nav-stack` | `nav-stack` | extra (1.2, 5.1–5.3) | `MainActivity`, `renderStack()` | `StackDemo` |
| `nav-deeplink` | `nav-deeplink` | extra (6.1–6.4) | the graph, the manifest, `MovieListFragment` `openByUri()` | none |

Frame numbers refer to `docs/lecture7/level2-slides.md`. The order of the lecture and the minutes: `docs/lecture7/level1-plan.md`.

## Deep link

Only the main `nav-basic` handles the lecture URI. Remove the task from the recent apps list, then:

```
adb shell am start -a android.intent.action.VIEW -f 0x10000000 -d 'movies-demo://movie/1'
```

`1` opens the movie, `999` shows «Фильм не найден», `abc` does not open the details. The generated intent filter: VIEW + DEFAULT + BROWSABLE, scheme `movies-demo`, host `movie`.

The extra `nav-deeplink` owns its own scheme `movies-app`, so both apps can be installed together. Remove its task from the recent apps list, then:

```
adb shell am start -a android.intent.action.VIEW -f 0x10000000 -d 'movies-app://movies'
adb shell am start -a android.intent.action.VIEW -f 0x10000000 -d 'movies-app://movie/7'
```

The first command opens the list (a deep link to the start destination): "Back" closes the app. The second opens the details of film 7: Navigation puts the synthesized list below, "Back" returns to it. `999` shows «Фильм не найден», `abc` does not open the details. The buttons at the bottom of the list call `NavController.navigate(Uri)` with URIs from the same templates: the programmatic deep link without adb.

## Branches

| Branch | AGP / Gradle | When to use |
|---|---|---|
| `master` | 8.3.1 / 8.4 | the modern line, described by this file |
| `compat/agp-8.1.1` | 8.1.1 / 8.0 | the classroom config of the lecture |
| `compat/agp-7.4` | 7.4.2 / 7.5 | an old room: SDK 33, Navigation 2.5.3, no `nav-stack` |

Each compat branch carries its own note in the first lines of `docs/plan.md`. Library versions are in `gradle/libs.versions.toml`.

## Run

Needs JDK 17 (Gradle JDK in the IDE). Open the project folder in Android Studio and select a module in the run configuration. Or from the command line:

```
./gradlew :nav-basic:installDebug
```

Replace `nav-basic` with any module from the table. Use a phone or an emulator with rotation.

## Test

```
./gradlew :core:test
```

The screens have no UI tests. Device checks are tracked in `docs/checks.md`.

## Requirements

- JDK 17
- Android SDK 34
- The Gradle wrapper in this repository (Gradle 8.4 on `master`). Android Gradle plugin 8.3.1. Branch versions: see `docs/plan.md`.
