# Lost & Found (Assignment 2): rules for the agent

Mobile Application Development (681180), Colman College. Read `SPEC.md` before you write code. The assignment
brief is the reference: if you and the brief disagree, the brief wins.

## Stack

- Kotlin, Jetpack Compose, Material 3. Package `dev.eden.lostfound`. minSdk 33, targetSdk 37.
- Four screens, **each its own Activity** (`ComponentActivity` + `setContent`), opened with an explicit
  `Intent`. Pass only an item's id with `putExtra`, never the item.
- The "database" is `model/Model.kt`: one `object` with a `mutableStateListOf<Item>`. In memory only.
- One static picture (`res/drawable/item_picture.xml`) for every item.
- Dependencies go through `gradle/libs.versions.toml` only.

## Do not

- No Room, SQLite, DataStore, Firebase, Retrofit or any network.
- No Navigation Compose, ViewModel, Hilt or Koin, Flow or LiveData: they come in later lectures.
- No XML layouts, no Fragments, no `androidx.compose.material` (only `material3`).
- No new libraries or Gradle plugins unless I ask.
- No `startActivityForResult` or other deprecated APIs.
- Never commit `local.properties`, keystores, `google-services.json` or API keys.
- Change only the files the task needs.

## Data rules

- Edit updates by the **original id** that came in the Intent, not by the id in the form.
- Ids are unique: `Model` refuses an id that another item already has.
- `Item` is an immutable `data class`. Change an item with `copy(...)` and put it back in the list.

## UI and state rules

- Every user-facing string is in `res/values/strings.xml`, with its Hebrew in `res/values-he/strings.xml`.
- Colours, type and shapes from `MaterialTheme`; spacing from `MaterialTheme.spacing`. No `Color(0x…)` and no
  invented dp values for padding.
- `start` and `end`, never `left` and `right`.
- Vector drawables use only platform attributes (`?android:attr/...`): there is no AppCompat in this project.
- The phone field accepts only digits, `-` and a leading `+`. `KeyboardType.Phone` alone is not enough: check
  the text in `onValueChange`.
- What the user types uses `rememberSaveable`, so it survives rotation.
- `LazyColumn` items always have `key = { it.id }`.
- Screens are small composables that take their data and callbacks as parameters (hoisted state), with a
  `@Preview`.

## Code style

- Short and readable. I must be able to explain every line without you.
- Clear names, no clever tricks, comments only where something is not obvious.

## Before you say "done"

- `./gradlew assembleDebug` and `./gradlew test` pass.
- Tell me in a few lines what you changed and why.
