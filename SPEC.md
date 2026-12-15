# Lost & Found: spec (Assignment 2)

## Goal

A simple lost and found board. People report items that were lost or found, see every report in a list,
and mark an item as returned when it gets back to its owner.

## Item

| Field | Type | Notes |
| --- | --- | --- |
| `id` | String | typed by the user, must be unique and not empty, can be changed in Edit |
| `title` | String | e.g. "Black wallet", must not be empty |
| `phone` | String | contact phone, must not be empty |
| `location` | String | where it was lost or found, must not be empty |
| `isReturned` | Boolean | returned to its owner or not |

Every item shows the same static picture from `res/drawable`. No camera and no gallery.

## Screens

Each screen is its own Activity, opened with an explicit `Intent`. Screens get an item's **id** in the Intent,
never the item.

1. **Items list** (`ItemsListActivity`, the launcher): a `LazyColumn` of all items, `key = { it.id }`. A row
   shows the picture, the title, the id and a checkbox for the returned status. Tapping the checkbox changes
   the status. Tapping the row opens Item details. A "+" button opens New item.
2. **New item** (`NewItemActivity`): fields for title, id, phone and location, and a "Returned" checkbox.
   Save adds the item and closes the screen. Back closes without saving.
3. **Item details** (`ItemDetailsActivity`): shows every field of the item. "Edit" opens Edit item.
4. **Edit item** (`EditItemActivity`): the same form, filled in. Every field can be changed, including the id.
   "Save" updates the item, "Delete" removes it. Both go back to the list.

## Data

- `Model` is a singleton `object` in memory, the app's "database", as in class. The data is gone when the app
  closes. It starts with four sample items.
- Its list is a `mutableStateListOf`, so every screen that reads it shows changes when you come back to it.
- Edit gets the **original id** in the Intent and updates by that id. Changing the id replaces the item in
  the same place; it never adds a second copy or loses the item.
- An id that another item already has is refused, with a message under the field.

## Look

- Material 3 theme in light and dark. English and Hebrew strings; in Hebrew the layout runs right to left.
- What the user typed is never translated.

## Acceptance

1. Add an item: it shows at the end of the list with the picture, title and id.
2. Tap a checkbox: the status changes, and Details shows the same status.
3. Edit an item and change its id and title, then Save: the list shows the new values, once.
4. Delete an item: it is gone from the list.
5. Save with an empty title, id, phone or location, or an id that is taken: an error shows and nothing is saved.
6. Rotate the phone while typing in New item or Edit item: the text stays.

## Out of scope

No real database, no camera or gallery.
