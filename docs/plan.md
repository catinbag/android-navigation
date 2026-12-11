# Plan: lecture 7 demos (Navigation between fragments)

## Goal

Rebuild the lecture 6 transition "movie list → details → Back" with Navigation Component.
One navigation task per example. The instructor switches examples from the run
configuration list without editing source files.

## Environment (classroom targets from `lecture7/code-brief.md`)

- Java source level **8** for all demo code; **JDK 17** runs Gradle (author machine: OpenJDK 17.0.17).
- `minSdk 26`, `compileSdk 34`, `targetSdk 34`. Kotlin DSL, version catalog.
- Versions copied from the `compat/agp-8.1.1` branch of `android-fragments`.

| Setting | Wizard created | Decision |
|---|---|---|
| AGP | 9.4.1 | **8.1.1** |
| Gradle wrapper | 9.6.0 | **8.0** (same as the lecture 6 compat branch; the room has installed Gradle 8.1 — check which one runs) |
| compileSdk / targetSdk | 37 | **34** |
| Java source | 11 | **8** |
| appcompat / material / fragment | 1.8.0 / 1.14.0 / (activity-ktx 1.13.0) | compat branch: 1.6.1 / 1.10.0 / 1.8.5 (also recyclerview 1.3.1, constraintlayout 2.1.4) |
| gradle.properties | configuration-cache on | removed, parity with lecture 6 |
| settings.gradle.kts | foojay resolver | removed |

Build check (reported OK): sync passed on JDK 17 with wrapper Gradle 8.0 + AGP 8.1.1;
Navigation 2.8.9 resolved; `:core:test` passed. Still pending: the first compile/run
of `nav-basic` (Navigation 2.8.9 AARs against compileSdk 34) and fragment 1.8.5 in the same run.

## Modules

| Module | Kind | Content |
|---|---|---|
| `app` | starter stub from the wizard | environment check only, no demo |
| `core` | Java library, copied from `android-fragments` | `Movies.sample()` (20 movies, ids 1..20), `Movies.find(long)`; works offline |
| `nav-basic` | application | main example; **stage 1 temporarily holds the first transition** |
| `nav-basic-first` | application, reserve | copy of the first transition, created when the main demo replaces `nav-basic` |
| `nav-basic-safeargs` | application, reserve | Safe Args variant |
| `nav-basic-cycle` | application, reserve | reviews loop with `popUpTo` (two shows: plain and fixed) |
| `nav-basic-crash` | application, reserve | wrong action id from details |
| `nav-bottom`, `nav-drawer`, `nav-tabs` | applications | reserve modules 7.R1–7.R4 |

Switching method: one application module per variant → one run configuration each,
own `applicationId` (`org.demo.fragments.navbasic.*`). Only the main `nav-basic`
handles the lecture URI `movies-demo://movie/{movieId}`.
`fr-transactions` runs separately from the lecture 6 project (frame 0.2).

## Examples

| Example | Frames | Module | Run configuration | Files to open |
|---|---|---|---|---|
| Manual transition (lecture 6) | 0.2 | `fr-transactions` (other project) | `fr-transactions` | `MainActivity.java`, `showDetails()` |
| First transition | 2.2–3.3 | `nav-basic` (moves to `nav-basic-first` later) | `nav-basic` | `res/navigation/movies_nav.xml`, `res/layout/activity_main.xml`, `MovieListFragment.java`, `MovieDetailsFragment.java` |
| Main demo (args + deep link) | 0.4, 4.1–6.4 | `nav-basic` | `nav-basic` | graph, manifest, both fragments |
| Safe Args | 4.R1.1–4.R1.2 | `nav-basic-safeargs` | `nav-basic-safeargs` | both fragments, generated `Directions`/`Args` |
| Reviews loop | 5.R1.1–5.R1.3 | `nav-basic-cycle` | `nav-basic-cycle` | graph (action from reviews) |
| Wrong action id | 8.2 | `nav-basic-crash` | `nav-basic-crash` | `MovieDetailsFragment.java`, Logcat |
| Bottom bar | 7.R1 | `nav-bottom` | `nav-bottom` | `MainActivity.java`, graphs |
| Drawer, Up vs Back | 7.R2–7.R3 | `nav-drawer` | `nav-drawer` | `MainActivity.java`, `activity_main.xml` |
| Tabs in details | 7.R4 | `nav-tabs` | `nav-tabs` | details fragment, `TabLayoutMediator` |

## Status

| Stage | Example | Written | Built and run |
|---|---|---|---|
| 1 | `nav-basic`: first transition (fixed heading) | yes | sync and `:core:test` OK (author); device checks pending |

## Docs

`docs/lecture7/` — source materials copied from `../lectures/lec7/`:
`level1-plan.md` (order, frames), `level2-slides.md` (XML and Java shown in class),
`code-brief.md` (requirements, checks). Device checks: `docs/checks.md`.
