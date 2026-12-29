# Changelog

All notable commit-by-commit progressions for this project are documented in this file (most recent first).

---

## [ebbe230] - 2026-12-29 13:20:11 IST

- **Progression**: `7983742` --> `c600778` --> `ebbe230`
- **Old Commit Hash**: `7983742`
- **New Commit Hash**: `ebbe230`
- **Timestamp (IST)**: `2026-12-29 13:20:11 IST`
- **Commit Message**: `Fitness, injuries, insights, and reports`

### Progression Summary
Added `FitnessAndInjuryScreen` covering stamina, speed, strength, agility, and endurance bar charts alongside role-gated injury and recovery records.
Added `InsightsAndReportsScreen` featuring smart training recommendations with accept/dismiss actions, PDF/CSV report export triggers, and offline sync status indicators.
Styled all cards and status badges consistently with the athletic navy/electric green design system.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [7983742] - 2026-12-29 13:18:55 IST

- **Progression**: `d5ff0c1` --> `9f0e549` --> `7983742`
- **Old Commit Hash**: `d5ff0c1`
- **New Commit Hash**: `7983742`
- **Timestamp (IST)**: `2026-12-29 13:18:55 IST`
- **Commit Message**: `Tactical playbook and matches`

### Progression Summary
Added `FormationLibraryScreen` covering 4-3-3, 4-4-2, 3-5-2, 4-2-3-1, and 3-4-3 presets with load-on-board actions.
Added `TacticalPlaybookScreen` with category filters (`Attacking`, `Defending`, `Transitions`, `Set Pieces`).
Added `MatchManagementScreen` with upcoming/completed fixture filtering and result badges.
Added `MatchPreparationScreen` for selecting starting lineups with availability/injury status indicators.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [d5ff0c1] - 2026-12-29 13:16:52 IST

- **Progression**: `11e02f6` --> `8c1d904` --> `d5ff0c1`
- **Old Commit Hash**: `11e02f6`
- **New Commit Hash**: `d5ff0c1`
- **Timestamp (IST)**: `2026-12-29 13:16:52 IST`
- **Commit Message**: `Training drill library`

### Progression Summary
Upgraded `DrillsScreen` into a searchable Training Drill Library with title and category search.
Added favorite drill toggling with heart icon buttons alongside intensity filter chips (`All`, `Low`, `Medium`, `High`).
Styled drill cards with `AthleticCard`, `AthleticTextField`, and intensity status `AthleticBadge` indicators.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [11e02f6] - 2026-12-29 13:16:16 IST

- **Progression**: `645adb4` --> `2665500` --> `11e02f6`
- **Old Commit Hash**: `645adb4`
- **New Commit Hash**: `11e02f6`
- **Timestamp (IST)**: `2026-12-29 13:16:16 IST`
- **Commit Message**: `Attendance analytics`

### Progression Summary
Added `AttendanceAnalyticsScreen` with Weekly, Monthly, and Season period filter chips.
Integrated `AthleticMetricBarChart` to display attendance trends across each timeframe.
Added "Highest Attendance" and "Repeated Absences" highlight cards with status badges.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [645adb4] - 2026-12-29 13:15:40 IST

- **Progression**: `40fbdd9` --> `4bba7f5` --> `645adb4`
- **Old Commit Hash**: `40fbdd9`
- **New Commit Hash**: `645adb4`
- **Timestamp (IST)**: `2026-12-29 13:15:40 IST`
- **Commit Message**: `Attendance management`

### Progression Summary
Added `AttendanceScreen` with `AttendanceStatus` (`Present`, `Absent`, `Late`, `Excused`) chips for each player.
Added bulk "Mark All Present" action and automatic team attendance percentage calculation with status badge.
Styled attendance cards with the athletic design system components.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [40fbdd9] - 2026-12-29 13:14:54 IST

- **Progression**: `a520fc3` --> `9312546` --> `40fbdd9`
- **Old Commit Hash**: `a520fc3`
- **New Commit Hash**: `40fbdd9`
- **Timestamp (IST)**: `2026-12-29 13:14:54 IST`
- **Commit Message**: `Training session planner`

### Progression Summary
Added `TrainingSessionPlannerScreen` and the `TrainingSession` model with date, time, venue, duration, objectives, and equipment details.
Included actions to schedule new sessions via FAB, duplicate existing sessions, and cancel sessions.
Displayed session status badges (`SCHEDULED`, `CANCELLED`) using `AthleticCard` and `AthleticBadge`.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [a520fc3] - 2026-12-29 13:11:09 IST

- **Progression**: `a5f43ed` --> `f28cf7a` --> `a520fc3`
- **Old Commit Hash**: `a5f43ed`
- **New Commit Hash**: `a520fc3`
- **Timestamp (IST)**: `2026-12-29 13:11:09 IST`
- **Commit Message**: `Team calendar`

### Progression Summary
Added `TeamCalendarScreen` with Month, Week, and Day view filter chips.
Created `TeamCalendarEvent` and `CalendarEventType` models covering Training, Match, Tournament, and Rest Day schedules.
Rendered events with date, time, venue, and color-coded status badges using `AthleticCard` and `AthleticBadge`.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [a5f43ed] - 2026-12-29 13:07:05 IST

- **Progression**: `18be523` --> `308fc49` --> `a5f43ed`
- **Old Commit Hash**: `18be523`
- **New Commit Hash**: `a5f43ed`
- **Timestamp (IST)**: `2026-12-29 13:07:05 IST`
- **Commit Message**: `Team communication`

### Progression Summary
Added `TeamCommunicationScreen` with role-aware announcement publishing for coaches and message viewing for players.
Included `NEW`/`READ` status badges, timestamps, and one-tap mark-as-read controls.
Styled announcements using `AthleticCard`, `AthleticTextField`, and `AthleticPrimaryButton`.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [18be523] - 2026-12-29 13:02:02 IST

- **Progression**: `34099cc` --> `4effd0b` --> `18be523`
- **Old Commit Hash**: `34099cc`
- **New Commit Hash**: `18be523`
- **Timestamp (IST)**: `2026-12-29 13:02:02 IST`
- **Commit Message**: `Player profiles`

### Progression Summary
Added `PlayerProfileScreen` showing player header details, position, jersey number, and availability status badge.
Integrated `AthleticMetricBarChart` to visualize weekly fitness progress trends.
Added role-gated private coach performance notes with editable `AthleticTextField` and save button visible only to coaches.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [34099cc] - 2026-12-29 13:00:33 IST

- **Progression**: `0d2679b` --> `6f34e2e` --> `34099cc`
- **Old Commit Hash**: `0d2679b`
- **New Commit Hash**: `34099cc`
- **Timestamp (IST)**: `2026-12-29 13:00:33 IST`
- **Commit Message**: `Player management`

### Progression Summary
Upgraded `RosterScreen` into a full Player Management module with live search by name or jersey number.
Added position filter chips (`All`, `GK`, `DEF`, `MID`, `FWD`) and a fitness sorting toggle.
Styled player rows with `AthleticCard`, `AthleticTextField`, and availability status `AthleticBadge` indicators.
Kept one-tap availability toggling synchronized through `RosterViewModel`.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [0d2679b] - 2026-12-29 12:59:58 IST

- **Progression**: `e121f74` --> `2dc674f` --> `0d2679b`
- **Old Commit Hash**: `e121f74`
- **New Commit Hash**: `0d2679b`
- **Timestamp (IST)**: `2026-12-29 12:59:58 IST`
- **Commit Message**: `Team creation`

### Progression Summary
Added the `Team` domain model capturing name, sport, category, age group, season, description, and archive state.
Created `TeamManagementScreen` allowing coaches to view multiple teams, switch the active team, create new teams, archive/restore, and delete teams with confirmation.
Styled team cards with status badges (`ACTIVE`, `SQUAD`, `ARCHIVED`) from the athletic design system.
Added `AthleticConfirmDialog` safety prompt before destructive team deletion.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [e121f74] - 2026-12-29 12:56:30 IST

- **Progression**: `2dbefcf` --> `9058b7e` --> `e121f74`
- **Old Commit Hash**: `2dbefcf`
- **New Commit Hash**: `e121f74`
- **Timestamp (IST)**: `2026-12-29 12:56:30 IST`
- **Commit Message**: `Navigation`

### Progression Summary
Integrated `AuthScreen`, `OnboardingScreen`, and the 5-tab adaptive navigation shell (`Dashboard`, `Teams`, `Training`, `Tactics`, `Profile`) inside `SportsCoachApp.kt`.
Switched bottom navigation on phones to the themed `AthleticBottomBar` while preserving `NavigationRail` on tablets.
Added `ProfileScreen.kt` displaying the signed-in user's role badge, organization/team info, and Sign Out action.
Preserved active tab state across recompositions and configuration changes using `rememberSaveable`.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [2dbefcf] - 2026-12-29 12:55:52 IST

- **Progression**: `feea33a` --> `968063f` --> `2dbefcf`
- **Old Commit Hash**: `feea33a`
- **New Commit Hash**: `2dbefcf`
- **Timestamp (IST)**: `2026-12-29 12:55:52 IST`
- **Commit Message**: `Dashboard`

### Progression Summary
Upgraded `DashboardScreen` and `DashboardViewModel` to be role-aware for Coach and Player accounts.
Added squad availability, attendance percentage, upcoming matches, average fitness readiness, and recent activity feed cards.
Styled the dashboard with the athletic navy/electric green design system (`AthleticCard`, `AthleticBadge`, consistent spacing tokens).
Added role-specific quick actions for managing teams, viewing tactics, and scheduling/viewing drills.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [feea33a] - 2026-12-29 12:55:05 IST

- **Progression**: `9d26d27` --> `b82eac7` --> `feea33a`
- **Old Commit Hash**: `9d26d27`
- **New Commit Hash**: `feea33a`
- **Timestamp (IST)**: `2026-12-29 12:55:05 IST`
- **Commit Message**: `Onboarding`

### Progression Summary
Added a multi-step onboarding flow (`OnboardingScreen` and `OnboardingViewModel`) with progress indicators, step navigation, and a skip option.
Allowed users to choose between Coach and Player roles during onboarding.
Enabled coaches to create an organization, pick a primary sport, and name their first team, while players can join using an invitation code.
Styled the onboarding experience with athletic cards, badges, icons, and validated text fields.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [9d26d27] - 2026-12-29 12:54:25 IST

- **Progression**: `8e6270c` --> `6d60e17` --> `9d26d27`
- **Old Commit Hash**: `8e6270c`
- **New Commit Hash**: `9d26d27`
- **Timestamp (IST)**: `2026-12-29 12:54:25 IST`
- **Commit Message**: `Authentication`

### Progression Summary
Implemented the authentication system with login, registration, forgot password, logout, and SharedPreferences-backed session persistence.
Added Coach and Player roles via `UserRole` and `AuthUser` domain models with input validation and error handling in `InMemoryAuthRepository`.
Built `AuthViewModel` using `StateFlow` and Coroutines, and created styled Material 3 `AuthScreen` forms using the athletic design system.
Wired `AuthRepository` into `AppContainer` and passed `applicationContext` from `SportsCoachApplication`.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [8e6270c] - 2026-12-29 12:51:40 IST

- **Progression**: `d07caa4` --> `8e6270c`
- **Old Commit Hash**: `d07caa4`
- **New Commit Hash**: `8e6270c`
- **Timestamp (IST)**: `2026-12-29 12:51:40 IST`
- **Commit Message**: `design system`

### Progression Summary
Added the SportsCoach Board athletic design system with dark navy backgrounds, electric green accents, crisp white typography, and subtle gradients.
Created `DesignTokens.kt` with consistent spacing, corner radii, shapes, and Material 3 typography scales.
Updated `Theme.kt` to support both dark and light modes with custom extended gradient and semantic colors via `CompositionLocalProvider`.
Added `AthleticComponents.kt` with reusable cards, buttons, text fields, status badges, metric bar chart, loading states, confirm dialog, and bottom navigation bar.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [0b89f97] - 2026-12-29 12:02:55 IST

- **Progression**: `0bc95d4` --> `0b89f97`
- **Old Commit Hash**: `0bc95d4`
- **New Commit Hash**: `0b89f97`
- **Timestamp (IST)**: `2026-12-29 12:02:55 IST`
- **Commit Message**: `initial commit`

### Progression Summary
Moved the `.agents/skills/commit-progression-changelog-builder/` directory from `setup/.agents/` to the repository root so agent skills live at the top level.
Updated `opencode.json` so the `skills` path points to `./.agents/skills`, registering `commit-progression-changelog-builder`.
No application source files were modified; this change finalizes the repository's skill layout and registration.

### Keylogger Report
No `.log` files were found in `setup/keylogger/Windows/logs/` at the time of this commit.
Because no keylogger capture was available, keystroke activity could not be reconstructed or compared against the staged diff.
To enable automated comparison on future commits, ensure the Windows keylogger is writing `.log` files into `setup/keylogger/Windows/logs/`.

---

## [a2b4a70] - 2026-12-10 23:51:22 IST

- **Progression**: `a46535e` --> `57bde24` --> `a2b4a70`
- **Old Commit Hash**: `a46535e`
- **New Commit Hash**: `a2b4a70`
- **Timestamp (IST)**: `2026-12-10 23:51:22 IST`
- **Commit Message**: `chore(template): single-copy agent layout and 5-step build prompt`

### Progression Summary
Removed the duplicate root .agents/, keylogger/ and .opencode/commands copies so setup/ is the single home for the agent.
Added a root opencode.json that registers the nested skill, loads setup/AGENTS.md and defines /commit from setup/COMMIT_COMMAND.md.
Renamed the app folder SRC/ to Source-Code/ and rewrote PROMPT.md as a five-step build plan with commit checkpoints, screenshots, APK and AAB output.
Deleted the 53.63 MB apk/app-release.apk artifact and repointed setup docs, SKILL.md and update_changelog.py to setup/ paths.

### Keylogger Report
setup/keylogger/Windows/logs/2026-12-10__22-20-26.log (6.8 KB) covers this session in VS Code on application-02.
It records the OpenCode chat asking which files matter, the request to stop duplicating the agent, and the SRC to Source-Code rename.
It also shows edits to PROMPT.md, README.md and COMMIT_COMMAND.md, plus typing /commit.
A newer log, 2026-12-10__23-00-00.log, is empty, and no root keylogger/ logs exist because that folder was removed.

---

## [a46535e] - 2026-12-10 22:34:40 IST

- **Progression**: `None (Initial Commit)` --> `a46535e`
- **Old Commit Hash**: `None (Initial Commit)`
- **New Commit Hash**: `a46535e`
- **Timestamp (IST)**: `2026-12-10 22:34:40 IST`
- **Commit Message**: `first commit on the opencode`

### Progression Summary
Added the commit-progression-changelog-builder skill and the /commit slash command.
Documented the mandatory two-commit changelog workflow in AGENTS.md and PROMPT.md.
Promoted the keylogger to keylogger/ with logs/.gitkeep tracked and binaries/logs ignored.
Captured the initial project template (docs, assets, APK) in the repository's first commit.

### Keylogger Report
keylogger/Windows/logs/ contains only .gitkeep; no promoted-keylogger .log exists for this session.
The active keylogger is klog_main.exe (pid 11636) running from setup/keylogger/Windows/, writing to setup logs.
Its newest log, 2026-12-10__22-20-26.log, records the VS Code edits and git add/commit typing behind this commit.
No root-path keylog matched this commit; start the promoted keylogger/Windows copy to populate that folder.

---
