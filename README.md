# Lost & Found (Assignment 2)

Mobile Application Development (681180), Colman College, 2026-27 Fall. A simple lost and found board in Kotlin and
Jetpack Compose: a list of items, a screen to report a new item, a details screen and an edit screen. See
`SPEC.md` for what it does and `CLAUDE.md` for the rules the agent follows.

**Screen recording (1-3 minutes):** [Watch on Google Drive](https://drive.google.com/file/d/1qIseg54ctDkvioWLdIFqaFT8fm9z9SGh/view?usp=drive_link)

## Run it

1. Android Studio (current stable), **File › Open**, choose this folder, and let Gradle sync.
2. Pick an emulator or a phone with Android 13 (API 33) or newer.
3. Press **Run ▶**. The app opens on the items list, with four sample items.

From a terminal:

```
./gradlew assembleDebug   # builds app/build/outputs/apk/debug/app-debug.apk
./gradlew test            # unit tests for the Model
```

## How it is built

| File | What it is |
| --- | --- |
| `ItemsListActivity.kt` | Screen 1: the `LazyColumn` of items, with the "returned" checkbox. The launcher Activity. |
| `NewItemActivity.kt` | Screen 2: report a new item. |
| `ItemDetailsActivity.kt` | Screen 3: one item, read only. |
| `EditItemActivity.kt` | Screen 4: edit every field (the id too) or delete the item. |
| `ui/ItemFormScreen.kt` | The form New item and Edit item share. |
| `model/Item.kt`, `model/Model.kt` | The item and the in-memory "database" (a singleton `object`). |
| `res/values`, `res/values-he` | English and Hebrew strings. |

Each screen is its own Activity, opened with an explicit `Intent` that carries the item's id. The data lives
in memory only, so it is gone when the app closes.
