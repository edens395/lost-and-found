package dev.eden.lostfound.model

import androidx.compose.runtime.mutableStateListOf

/**
 * The app's "database": one list of items in memory, shared by every screen. The data is gone when the app closes.
 *
 * The list is a mutableStateListOf, so any screen that shows it is redrawn when it changes, including the list
 * screen when we come back to it from Edit.
 */
object Model {
    val items = mutableStateListOf(
        Item("1001", "Black wallet", "050-1234567", "Library, 2nd floor"),
        Item("1002", "Car keys", "052-7654321", "Parking lot B"),
        Item("1003", "Blue umbrella", "054-1112233", "Cafeteria", isReturned = true),
    )

    fun getItem(id: String): Item? = items.find { it.id == id }

    /** True if [id] is free. [exceptId] is the item being edited: it may keep its own id. */
    fun isIdFree(id: String, exceptId: String? = null): Boolean =
        id == exceptId || items.none { it.id == id }

    fun addItem(item: Item) {
        items.add(item)
    }

    /**
     * Replaces the item whose id was [originalId] with [newItem]. We look it up by the ORIGINAL id, because the
     * user may have changed the id in the form. The item keeps its place in the list.
     */
    fun updateItem(originalId: String, newItem: Item) {
        val index = items.indexOfFirst { it.id == originalId }
        if (index != -1) {
            items[index] = newItem
        }
    }

    fun deleteItem(id: String) {
        items.removeAll { it.id == id }
    }

    fun setReturned(id: String, isReturned: Boolean) {
        val item = getItem(id) ?: return
        updateItem(id, item.copy(isReturned = isReturned))
    }
}
