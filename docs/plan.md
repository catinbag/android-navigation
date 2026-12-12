# Plan: lecture 7 demos (Navigation between fragments)

## Goal

Rebuild the lecture 6 transition "movie list → details → Back" with Navigation Component.
One navigation task per example. The instructor switches examples from the run
configuration list without editing source files.

## Branches

| Branch | AGP | Gradle wrapper | SDK | Navigation | Notes |
|---|---|---|---|---|---|
| `master` | 8.3.1 | 8.4 | 34 | 2.8.9 | the modern line, described by this document |
| `compat/agp-8.1.1` | 8.1.1 | 8.0 | 34 | 2.8.9 | the classroom config of the lecture; snapshot of the build-verified state |
| `compat/agp-7.4` | 7.4.2 | 7.5 | 33 | 2.5.3 | old room; fragment 1.6.2, material 1.9.0, viewpager2 1.0.0, kotlin-stdlib pin; `nav-stack` excluded (needs the Navigation 2.8 API) |

The classroom runs `compat/agp-8.1.1`. Each compat branch carries its own note in
the first lines of this file.

## Environment

- Java source level **8** for all demo code; **JDK 17** runs Gradle (author machine: OpenJDK 17.0.17).
- `minSdk 26`, `compileSdk 34`, `targetSdk 34`. Kotlin DSL, version catalog.

| Setting | Wizard created | Decision |
|---|---|---|
| AGP | 9.4.1 | **8.3.1** on master (8.1.1 on the classroom branch) |
| Gradle wrapper | 9.6.0 | **8.4** on master (8.0 on the classroom branch) |
| compileSdk / targetSdk | 37 | **34** |
| Java source | 11 | **8** |
| appcompat / material / fragment | 1.8.0 / 1.14.0 / (activity-ktx 1.13.0) | 1.6.1 / 1.10.0 / 1.8.5 (also recyclerview 1.3.1, constraintlayout 2.1.4) |
| gradle.properties | configuration-cache on | removed, parity with lecture 6 |
| settings.gradle.kts | foojay resolver | removed |

Build check (author, `compat/agp-8.1.1` state): sync passed on JDK 17 with wrapper
Gradle 8.0 + AGP 8.1.1; Navigation 2.8.9 resolved; `:core:test` passed. `assembleDebug`
of `nav-basic` and `nav-basic-first` passed: Navigation 2.8.9 and fragment 1.8.5
compile on compileSdk 34. Verified in the APKs: package names differ
(`org.demo.fragments.navbasic`, `org.demo.fragments.navbasic.first`); only `nav-basic`
carries the VIEW filter with scheme `movies-demo`, host `movie`. Branch build checks:
`compat/agp-7.4` assembled after the viewpager2 downgrade (reported); `master` on
8.3.1/8.4 assembled (author run). Device checks: `docs/checks.md`.

## Modules

| Module | Kind | Content |
|---|---|---|
| `app` | starter stub from the wizard | environment check only, no demo |
| `core` | Java library, copied from `android-fragments` | `Movies.sample()` (20 movies, ids 1..20), `Movies.find(long)`; works offline |
| `fr-transactions` | application | module 0: the old navigation from lecture 6 — manual transactions, no Navigation dependency; viewed first |
| `nav-basic` | application | main example: `movieId` argument, deep link (frames 0.4, 4.1–6.4) |
| `nav-basic-first` | application, reserve | copy of the first transition with the fixed heading (frames 2.2–3.3), created in stage 2 |
| `nav-basic-safeargs` | application, reserve | Safe Args variant: plugin, generated `Directions`/`Args`, no deep link (frames 4.R1.1–4.R1.2) |
| `nav-basic-cycle` | application, reserve | reviews loop; ships with the plain `action_reviews_to_list`, the `popUpTo` fix is typed live in class (frames 5.R1.1–5.R1.3) |
| `nav-basic-crash` | application, reserve | wrong action id: the list action called from details, `IllegalArgumentException` caught and logged (frame 8.2) |
| `nav-bottom` | application, reserve | bottom bar, sections «Фильмы», «Избранное», «Жанры»; nested graphs, one stack per section (frames 7.R1.1–7.R1.2) |
| `nav-drawer` | application, reserve | drawer «Фильмы», «Избранное», «Настройки»; `AppBarConfiguration`, menu button vs «Up» (frames 7.R2.1–7.R3.1) |
| `nav-tabs` | application, reserve | tabs «Описание»/«Отзывы» inside the details; `ViewPager2`, `FragmentStateAdapter`, `TabLayoutMediator.detach()` on view destroy (frame 7.R4.1) |
| `nav-stack` | application, extra | visible back stack: a panel with the host fragments, top first; `popBackStack()` from code; `addOnDestinationChangedListener` log (serves frames 1.2, 5.1–5.3) |
| `nav-deeplink` | application, extra | deep links on their own scheme `movies-app`: `movies-app://movies` on the list, `movies-app://movie/{movieId}` on the details; the buttons on the list call `navigate(Uri)` (extends stage 6) |

Switching method: one application module per variant → one run configuration each,
own `applicationId` (`org.demo.fragments.navbasic.*`). Only the main `nav-basic`
handles the lecture URI `movies-demo://movie/{movieId}`; the extra `nav-deeplink`
uses its own scheme `movies-app` with hosts `movies` and `movie`.
`fr-transactions` runs separately from the lecture 6 project (frame 0.2).

## Examples

| Example | Frames | Module | Run configuration | Files to open |
|---|---|---|---|---|
| Manual transition (module 0) | 0.1–0.3 | `fr-transactions` | `fr-transactions` | `MainActivity.java` `showDetails()`, `MovieDetailsFragment.newInstance()` |
| First transition | 2.2–3.3 | `nav-basic-first` | `nav-basic-first` | `res/navigation/movies_nav.xml`, `res/layout/activity_main.xml`, `MovieListFragment.java`, `MovieDetailsFragment.java` |
| Main demo (args + deep link) | 0.4, 4.1–6.4 | `nav-basic` | `nav-basic` | graph, manifest, both fragments |
| Safe Args | 4.R1.1–4.R1.2 | `nav-basic-safeargs` | `nav-basic-safeargs` | both fragments, generated `Directions`/`Args` |
| Reviews loop | 5.R1.1–5.R1.3 | `nav-basic-cycle` | `nav-basic-cycle` | graph (action from reviews), `ReviewsFragment.java` |
| Wrong action id | 8.2 | `nav-basic-crash` | `nav-basic-crash` | `MovieDetailsFragment.java`, graph, Logcat |
| Bottom bar | 7.R1 | `nav-bottom` | `nav-bottom` | `MainActivity.java` `setupWithNavController()`, `bottom_nav.xml`, `bottom_nav_menu.xml` |
| Drawer, Up vs Back | 7.R2–7.R3 | `nav-drawer` | `nav-drawer` | `MainActivity.java`, `activity_main.xml`, `drawer_nav.xml` |
| Tabs in details | 7.R4 | `nav-tabs` | `nav-tabs` | `MovieDetailsFragment.java`, `DetailsPagerAdapter.java`, `TabLayoutMediator` |
| Visible stack | extra (1.2, 5.1–5.3) | `nav-stack` | `nav-stack` | `MainActivity.java` `renderStack()`, `MovieDetailsFragment.java` `popBackStack()` |
| Deep link variants | extra (6.1–6.4) | `nav-deeplink` | `nav-deeplink` | the graph, the manifest, `MovieListFragment.java` `openByUri()` |

## Status

| Stage | Example | Written | Built and run |
|---|---|---|---|
| 0 | `fr-transactions`: manual transition | yes | `assembleDebug` OK; device checks pending |
| 1 | `nav-basic-first`: first transition (fixed heading) | yes | sync and `:core:test` OK (author); device checks pending |
| 2 | `nav-basic`: main demo (args + deep link) | yes | `assembleDebug` OK; device checks pending |
| 2R | `nav-basic-safeargs`: Safe Args | yes | `assembleDebug` OK, Java classes generated; device checks pending |
| 2C | `nav-basic-cycle`: reviews loop | yes | `assembleDebug` OK; device checks pending |
| 8 | `nav-basic-crash`: wrong action id | yes | `assembleDebug` OK; device checks pending |
| 7R1 | `nav-bottom`: bottom bar sections | yes | `assembleDebug` OK; device checks pending |
| 7R2 | `nav-drawer`: drawer, Up vs Back | yes | `assembleDebug` OK; device checks pending |
| 7R4 | `nav-tabs`: tabs in details | yes | `assembleDebug` OK; device checks pending |
| extra | `nav-stack`: visible stack | yes | `assembleDebug` OK; device checks pending |
| extra | `nav-deeplink`: deep link variants | yes | `assembleDebug` OK; merged manifest checked (two VIEW+DEFAULT+BROWSABLE filters, scheme `movies-app`, hosts `movies` and `movie`); device checks pending |

## Docs

`docs/lecture7/` — source materials copied from `../lectures/lec7/`:
`level1-plan.md` (order, frames), `level2-slides.md` (XML and Java shown in class),
`code-brief.md` (requirements, checks). Device checks: `docs/checks.md`.
`README.md` — the project overview for the instructor and the students.
