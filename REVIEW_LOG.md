# Review log

Things the agent got wrong, how we noticed, and how we fixed them. At least 3.

## 1 · Icon tint that needs AppCompat

- **Generated:** `ic_add.xml` and `ic_arrow_back.xml` copied from the class project with `android:tint="?attr/colorControlNormal"`.
- **Why wrong:** `?attr/colorControlNormal` comes from AppCompat or Material Components, and this project has neither. The build broke.
- **Found by:** `./gradlew assembleDebug` failed in `processDebugResources`: "resource attr/colorControlNormal not found".
- **Fix:** `?android:attr/colorControlNormal`, the platform attribute. In Compose the `Icon` tints it anyway.
- **Rule:** `CLAUDE.md`, UI rules: vector drawables use only `?android:attr/...`; we have no AppCompat.

## 2 · TODO

- **Generated:**
- **Why wrong:**
- **Found by:**
- **Fix:**
- **Rule:**

## 3 · TODO

- **Generated:**
- **Why wrong:**
- **Found by:**
- **Fix:**
- **Rule:**
