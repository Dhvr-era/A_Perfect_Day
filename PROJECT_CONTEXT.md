# Project Context: Daily Tasks (Gamified MVP)
**Date**: January 20, 2026  
**Status**: v1 Build Complete & Local Git Initialized

## 1. Project Overview
A gamified task/checklist app built for Android using **Kotlin**, **Jetpack Compose (Material 3)**, and **Room Database**. It identifies as "Daily Tasks" (internally `TheNotes`).

### Key Features (v1):
- **Task List**: Scrollable list of tasks with titles and notes.
- **Checkboxes**: Direct completion toggle on the main screen with ~strikethrough~ feedback.
- **Gamification**: 
  - Each task has a "Points" value (default 10).
  - **Points Banner**: Displays total points earned and completion progress.
- **Editor**: Add/Edit tasks with custom descriptions and point values.
- **Persistence**: All data stored locally on-device in a Room SQLite database.
- **Theming**: Dark/Light mode support via Material 3.

## 2. Technical Stack
- **Language**: Kotlin 1.9.22
- **UI**: Jetpack Compose (BOM 2024.12.01)
- **Architecture**: MVVM (ViewModel + Repository + Flow)
- **Database**: Room 2.6.1 (Migrations enabled, current version: 2)
- **Build System**: Gradle 8.2+ with KSP (Kotlin Symbol Processing)

## 3. Directory Structure
- `app/src/main/kotlin/com/example/thenotes/`
  - `data/`: Entity, DAO, Database, and Repository.
  - `ui/`: Screens (List, Editor), Components (NoteCard), and Theme.
  - `viewmodel/`: `NoteViewModel` managing state/logic.
  - `MainActivity.kt`: Entry point.
  - `AppNavigation.kt`: Navigation routes.

## 4. Current Progress & Next Steps
- [x] **Phase 1**: Initial Note-taker build (Completed).
- [x] **Phase 2**: Gamification Hybrid update (Completed - Tasks + Points + Checkboxes).
- [x] **Phase 3**: Git Initialization (Completed - Local repo ready at `v1`).
- [/] **Phase 4**: GitHub Sync (Pending - Waiting for user Repository URL).
- [/] **Phase 5**: Play Store Review (Pending - In progress by user).

## 5. Quick Commands for User
- **Run App**: Open the folder in Android Studio and click the Green Play button (▶️).
- **Clean Build**: `./gradlew clean build`
- **Release Bundle**: `./gradlew bundleRelease` (Found in `app/build/outputs/bundle/release/`)

## 6. Git Sync Instructions
Once the GitHub URL is ready, run:
```bash
git remote add origin <YOUR_GITHUB_URL>
git push -u origin master
```
