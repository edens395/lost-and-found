# Review log

Things the agent got wrong, how we noticed, and how we fixed them. At least 3.

<div dir="rtl">

## 1 · אפשר להקליד אותיות בשדה הטלפון

- **במה הסוכן טעה:** בשדה הטלפון ב-`ui/ItemFormScreen.kt` הסוכן שם רק `KeyboardType.Phone`. זה בוחר איזו מקלדת תיפתח, אבל לא בודק מה נכנס לשדה. בהדבקה או במקלדת פיזית אפשר היה להכניס אותיות, ופריט נשמר עם "טלפון" כמו `abc`.
- **איך שמתי לב:** הרצתי את האפליקציה באמולטור, ובמסך New Item הצלחתי להקליד אותיות בשדה phone.
- **מה עשיתי כדי לתקן:** הוספתי את הפונקציה `isPhoneText`. היא מחזירה `true` רק לספרות, ל-`-` ול-`+` בתחילת המספר. ב-`onValueChange` של שדה הטלפון הטקסט משתנה רק אם `isPhoneText` מחזירה `true`, אז תו לא חוקי פשוט לא נכנס. הוספתי גם בדיקת יחידה `PhoneTextTest`.
- **כלל:** ב-`CLAUDE.md`, תחת UI and state rules: שדה הטלפון מקבל רק ספרות, `-` ו-`+` בהתחלה, ו-`KeyboardType.Phone` לבד לא מספיק.

</div>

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
