# Checks by running

Each check needs an emulator or a device. The instructor runs the commands and
reports the result; it is recorded in the last column. Until then a check is
**pending**. Note the device or emulator version and the run configuration with
each reported result.

| № | Stage | Check | How | Result |
|---|---|---|---|---|
| 1 | 1 | Environment | Android Studio syncs on JDK 17 with wrapper Gradle 8.0 and AGP 8.1.1. Run configuration `app`: installs and shows "Hello World" | OK (reported): sync passed on JDK 17 (Gradle JVM set in Android Studio), Navigation 2.8.9 resolved. App run not reported yet |
| 2 | 1 | Core tests | `./gradlew :core:test` passes (copied library) | OK (reported) |
| 3 | 1 | First transition | Run configuration `nav-basic-first` (reserve copy from stage 2): the list of 20 movies opens at start; a tap opens details with the fixed heading "Movie details"; "Back" returns to the list in one press | pending |
| 4 | 1 | Same heading for any movie | In `nav-basic-first` open movie 1, back, open movie 2: the heading does not change (no `movieId` argument) | pending |
| 5 | 2 | Side-by-side install | Build and install `nav-basic` and `nav-basic-first`: two icons in the launcher, each opens its own variant | pending |
| 6 | 2 | Title depends on the film (frame 4.4) | `nav-basic`: open film 1, Back, open film 2 — the titles differ and match the list | pending |
| 7 | 2 | Rotation and Back (frame 5.3) | In details rotate the device — the same film stays; one "Back" press — the list | pending |
| 8 | 2 | Deep link, id 1 (frame 6.3) | Remove the `nav-basic` task from recents, then the adb command with `movies-demo://movie/1` — details of film 1; "Back" — the start list | pending |
| 9 | 2 | Deep link, id 999 (frame 6.4) | The same command with `999` — details show «Фильм не найден» | pending |
| 10 | 2 | Deep link, abc (frame 6.4) | Return to the list first, then the command with `abc` — the details do not open | pending |
| 11 | 2 | Merged manifest | In Android Studio open `nav-basic/AndroidManifest.xml` → "Merged Manifest" tab: the activity filter has VIEW + DEFAULT + BROWSABLE, scheme `movies-demo`, host `movie` | pending |
| 12 | 0 | Manual transition, module 0 | Run configuration `fr-transactions`: a tap opens the details of the same movie as in `nav-basic`; "Back" returns to the list; rotate in details — the same movie, no duplicate list | pending |
| 13 | 2R | Safe Args | Run configuration `nav-basic-safeargs`: a tap opens the movie with the correct title; the same films 1 and 2 as in `nav-basic`; "Back" returns to the list | pending |
| 14 | 2C | Loop, plain action (frame 5.R1.1) | Run configuration `nav-basic-cycle`: list → details → "Reviews" → "To the list"; "Back" from the new list returns to reviews (the stack holds a second list) | pending |
| 15 | 2C | Loop, popUpTo fix (frame 5.R1.2) | Add `app:popUpTo="@id/movie_list"` and `app:popUpToInclusive="true"` to `action_reviews_to_list` in `nav-basic-cycle/src/main/res/navigation/movies_nav.xml`, run again: pass the circle, "Back" from the new list no longer returns to reviews | pending |
| 16 | 8.2 | Wrong action id | Run configuration `nav-basic-crash`: open details, tap "Call the list action". Logcat filter `tag:CrashDemo` shows the class and the message; the screen stays on the details; "Back" returns to the list. Record the exact message text | pending |
| 17 | 7.R1 | Bottom bar, stacks | Run configuration `nav-bottom`: open a movie, switch to «Избранное», back to «Фильмы» — the same movie details are restored; the bar highlights the current section | pending |
| 18 | 7.R2–7.R3 | Drawer, Up and Back | Run configuration `nav-drawer`: the menu opens and closes; a menu item switches the section; in sections the toolbar shows the menu button, in details — "Up". From details both "Up" and system "Back" return to the list (normal entry) | pending |
| 19 | 7.R4 | Tabs in details | Run configuration `nav-tabs`: open a movie — tabs «Описание» and «Отзывы»; a tap and a swipe change the page; "Back" returns to the list; rotate on the tabs — the same movie and page stay | pending |
| 20 | extra | Visible stack | Run configuration `nav-stack`: the panel shows "Stack (top first): movie_list · depth 1"; open a movie — "movie_details ▸ movie_list · depth 2"; rotate — the same; system "Back" — depth 1; open a movie, tap "popBackStack()" — the list, depth 1; Logcat filter `tag:StackDemo` shows the destination on every change. Names are destination ids | OK (reported): depths correct after the `getCurrentBackStack()` fix |
| 21 | extra | Deep links side by side | Install `nav-basic` and `nav-deeplink` together. Remove both tasks from recents. The adb command with `movies-demo://movie/1` opens `nav-basic`; with `movies-app://movie/7` opens `nav-deeplink` | pending |
| 22 | extra | Deep link to the list | Remove the `nav-deeplink` task from recents, then the adb command with `movies-app://movies` — the list opens; system "Back" closes the app (the start destination has no parents to synthesize) | pending |
| 23 | extra | Deep link to the details (frame 6.3) | The adb command with `movies-app://movie/7` — details of film 7; "Back" — the synthesized start list | pending |
| 24 | extra | Deep link, 999 and abc (frame 6.4) | The same command with `999` — details show «Фильм не найден»; return to the list first, then the command with `abc` — the details do not open | pending |
| 25 | extra | Programmatic deep link | In `nav-deeplink` tap "Open movie 1 by URI" — details of film 1, "Back" — the list; tap "Open movie 999 by URI" — «Фильм не найден» on the details screen | pending |
| 26 | extra | Merged manifest | In Android Studio open `nav-deeplink/AndroidManifest.xml` → "Merged Manifest" tab: two activity filters with VIEW + DEFAULT + BROWSABLE, scheme `movies-app`, hosts `movies` (path `/`) and `movie` (pathPrefix `/`) | pending |
