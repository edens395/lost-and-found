# Review log

Things the agent got wrong, how we noticed, and how we fixed them. At least 3.

## 1 · Icon tint that needs AppCompat

- **Generated:** `ic_add.xml` and `ic_arrow_back.xml` copied from the class project with `android:tint="?attr/colorControlNormal"`.
- **Why wrong:** `?attr/colorControlNormal` comes from AppCompat or Material Components, and this project has neither. The build broke.
- **Found by:** `./gradlew assembleDebug` failed in `processDebugResources`: "resource attr/colorControlNormal not found".
- **Fix:** `?android:attr/colorControlNormal`, the platform attribute. In Compose the `Icon` tints it anyway.
- **Rule:** `CLAUDE.md`, UI rules: vector drawables use only `?android:attr/...`; we have no AppCompat.

## 2 · אפשר להקליד אותיות בשדה הטלפון

- **במה הסוכן טעה:** בשדה הטלפון ב-`ui/ItemFormScreen.kt` הסוכן שם רק `KeyboardType.Phone`. זה בוחר איזו מקלדת תיפתח, אבל לא בודק מה נכנס לשדה. בהדבקה או במקלדת פיזית אפשר היה להכניס אותיות, ופריט נשמר עם "טלפון" כמו `abc`.
- **איך שמתי לב:** הרצתי את האפליקציה באמולטור, ובמסך New Item הצלחתי להקליד אותיות בשדה phone.
- **מה עשיתי כדי לתקן:** הוספתי את הפונקציה `isPhoneText`. היא מחזירה `true` רק לספרות, ל-`-` ול-`+` בתחילת המספר. ב-`onValueChange` של שדה הטלפון הטקסט משתנה רק אם `isPhoneText` מחזירה `true`, אז תו לא חוקי פשוט לא נכנס. הוספתי גם בדיקת יחידה `PhoneTextTest`.
- **כלל:** ב-`CLAUDE.md`, תחת UI and state rules: שדה הטלפון מקבל רק ספרות, `-` ו-`+` בהתחלה, ו-`KeyboardType.Phone` לבד לא מספיק.

## 3 · TODO

- **Generated:**
- **Why wrong:**
- **Found by:**
- **Fix:**
- **Rule:**
